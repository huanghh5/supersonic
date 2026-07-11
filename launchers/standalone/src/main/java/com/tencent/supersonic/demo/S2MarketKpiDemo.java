package com.tencent.supersonic.demo;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.tencent.supersonic.chat.server.agent.Agent;
import com.tencent.supersonic.chat.server.agent.AgentToolType;
import com.tencent.supersonic.chat.server.agent.DatasetTool;
import com.tencent.supersonic.chat.server.agent.ToolConfig;
import com.tencent.supersonic.common.pojo.ChatApp;
import com.tencent.supersonic.common.pojo.enums.*;
import com.tencent.supersonic.common.util.ChatAppManager;
import com.tencent.supersonic.headless.api.pojo.*;
import com.tencent.supersonic.headless.api.pojo.DimValueMap;
import com.tencent.supersonic.headless.api.pojo.enums.DimensionType;
import com.tencent.supersonic.headless.api.pojo.enums.IdentifyType;
import com.tencent.supersonic.headless.api.pojo.request.DataSetReq;
import com.tencent.supersonic.headless.api.pojo.request.DimensionReq;
import com.tencent.supersonic.headless.api.pojo.request.DomainReq;
import com.tencent.supersonic.headless.api.pojo.request.MetricReq;
import com.tencent.supersonic.headless.api.pojo.request.ModelReq;
import com.tencent.supersonic.headless.api.pojo.request.TermReq;
import com.tencent.supersonic.headless.api.pojo.response.DataSetResp;
import com.tencent.supersonic.headless.api.pojo.response.DatabaseResp;
import com.tencent.supersonic.headless.api.pojo.response.DimensionResp;
import com.tencent.supersonic.headless.api.pojo.response.DomainResp;
import com.tencent.supersonic.headless.api.pojo.response.MetricResp;
import com.tencent.supersonic.headless.api.pojo.response.ModelResp;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.jdbc.DataSourceProperties;
import org.springframework.core.annotation.Order;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;
import org.springframework.util.StreamUtils;

import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;

@Component
@Slf4j
@Order(6)
public class S2MarketKpiDemo extends S2BaseDemo {

    public static final String AGENT_NAME = "市场指标分析助手";

    @Autowired
    private DataSourceProperties dataSourceProperties;

    private final List<String> percentMeasureBizNames = new ArrayList<>();

    @Override
    public void doRun() {
        try {
            log.info("Starting market kpi demo initialization...");

            // 1. Create domain
            log.info("MarketKpi step 1: creating domain...");
            DomainResp domain = addDomain();
            log.info("MarketKpi step 1 done: domainId={}", domain.getId());

            // 2. Create physical tables via JDBC (容错：表已通过 psql 手动创建时跳过)
            try {
                log.info("MarketKpi step 2: executing SQL resources...");
                executeSqlResource("db/market-kpi-schema.sql");
                log.info("MarketKpi step 2 done");
            } catch (Exception e) {
                log.warn("MarketKpi step 2 failed (tables may already exist), continuing... {}",
                        e.getMessage());
            }

            // 2.5 Load demo data (广东, 2026年1-7月)
            try {
                log.info("MarketKpi step 2.5: loading demo data...");
                executeSqlResource("db/market-kpi-data.sql");
                log.info("MarketKpi step 2.5 done");
            } catch (Exception e) {
                log.warn("MarketKpi step 2.5 failed (data may already exist), continuing... {}",
                        e.getMessage());
            }

            // 3. Create model
            log.info("MarketKpi step 3: creating model...");
            ModelResp model = addModel(domain, demoDatabase);
            log.info("MarketKpi step 3 done: modelId={}", model.getId());

            // 3.5 Configure level_code DimValueMap (地市→1, 县→2, 网格→3)
            log.info("MarketKpi step 3.5: configuring level_code dim value maps...");
            configureLevelTypeDimValueMaps(model);
            log.info("MarketKpi step 3.5 done");

            // 4. Create dataset
            log.info("MarketKpi step 4: creating dataset...");
            DataSetResp dataset = addDataSet(domain);
            Long dataSetId = dataset.getId();
            log.info("MarketKpi step 4 done: dataSetId={}", dataSetId);

            // 5. Create terms
            log.info("MarketKpi step 5: creating terms...");
            addTerms(domain);
            log.info("MarketKpi step 5 done");

            // 6. Create agent
            log.info("MarketKpi step 6: creating agent...");
            addAgent(dataSetId);

            log.info("MarketKpi demo initialized successfully. DataSet: {}", dataSetId);
        } catch (Exception e) {
            log.error("Failed to initialize market kpi demo", e);
        }
    }

    @Override
    protected boolean checkNeedToRun() {
        try {
            List<DomainResp> domainList = domainService.getDomainList();
            for (DomainResp domainResp : domainList) {
                if (domainResp.getBizName().equalsIgnoreCase("market_kpi")) {
                    log.info("Already exist domain:market_kpi, no need to run demo");
                    return false;
                }
            }
            log.info("MarketKpi checkNeedToRun: true (no existing market_kpi domain)");
            return true;
        } catch (Exception e) {
            log.error("MarketKpi checkNeedToRun error", e);
            return false;
        }
    }

    private void executeSqlResource(String path) {
        try {
            Resource resource = new ClassPathResource(path);
            String sql =
                    StreamUtils.copyToString(resource.getInputStream(), StandardCharsets.UTF_8);
            try (Connection conn = DriverManager.getConnection(dataSourceProperties.getUrl(),
                    dataSourceProperties.getUsername(), dataSourceProperties.getPassword());
                    Statement stmt = conn.createStatement()) {
                // 过滤 psql 元命令（以 \ 开头的行），按分号分割后逐条执行
                String cleaned = sql.lines().filter(line -> !line.trim().startsWith("\\"))
                        .collect(java.util.stream.Collectors.joining("\n"));
                for (String s : cleaned.split(";")) {
                    String trimmed = s.trim();
                    if (!trimmed.isEmpty() && !trimmed.startsWith("--")) {
                        stmt.execute(trimmed);
                    }
                }
                log.info("Executed SQL resource: {}", path);
            }
        } catch (Exception e) {
            log.error("Failed to execute SQL resource: {}", path, e);
        }
    }

    // ---- Domain ----

    private DomainResp addDomain() {
        DomainReq domainReq = new DomainReq();
        domainReq.setName("市场指标数据域");
        domainReq.setBizName("market_kpi");
        domainReq.setParentId(0L);
        domainReq.setStatus(StatusEnum.ONLINE.getCode());
        domainReq.setViewers(Arrays.asList("admin", "tom"));
        domainReq.setAdmins(Arrays.asList("admin", "jack"));
        domainReq.setIsOpen(1);
        return domainService.createDomain(domainReq, defaultUser);
    }

    // ---- Model ----

    private ModelResp addModel(DomainResp domain, DatabaseResp database) throws Exception {
        ModelReq modelReq = new ModelReq();
        modelReq.setName("市场重点指标月报");
        modelReq.setBizName("market_kpi_monthly");
        modelReq.setDescription("广东移动市场重点指标月报表（宽表，7维度+105指标）");
        modelReq.setDatabaseId(database.getId());
        modelReq.setDomainId(domain.getId());
        modelReq.setViewers(Arrays.asList("admin", "tom", "jack"));
        modelReq.setViewOrgs(Collections.singletonList("1"));
        modelReq.setAdmins(Collections.singletonList("admin"));
        modelReq.setAdminOrgs(Collections.emptyList());

        ModelDetail modelDetail = new ModelDetail();

        List<Identify> identifiers = new ArrayList<>();
        identifiers.add(new Identify("ID", IdentifyType.primary.name(), "id"));
        modelDetail.setIdentifiers(identifiers);

        List<Dimension> dimensions = new ArrayList<>();
        dimensions.add(new Dimension("统计周期", "stat_period", DimensionType.partition_time, 1));
        // level_type 不建模为可过滤维度，避免 LLM 生成 level_type='地市'（数据库实际值为'市公司'）
        // 层级过滤统一使用 level_code（整数枚举，配合 DimValueMap 支持中文别名匹配）
        Dimension levelCodeDim = new Dimension("层级", "level_code", DimensionType.categorical, 1);
        levelCodeDim.setDescription("行政层级编码（查询过滤必须使用此字段）：1=地市/市公司，2=县/县公司，3=网格");
        dimensions.add(levelCodeDim);
        dimensions.add(new Dimension("局向编码", "region_code", DimensionType.categorical, 1));
        dimensions.add(new Dimension("市公司", "city_name", DimensionType.categorical, 1));
        dimensions.add(new Dimension("县公司", "county_name", DimensionType.categorical, 1));
        dimensions.add(new Dimension("网格", "grid_name", DimensionType.categorical, 1));
        modelDetail.setDimensions(dimensions);

        // 105 个指标从 market-kpi-measures.json 循环构建
        // Measure 类无 dataFormatType 字段，百分比指标需在模型创建后于 Metric 层设置
        List<Measure> measures = buildMeasuresFromResource();
        modelDetail.setMeasures(measures);

        modelDetail.setQueryType("sql_query");
        modelDetail.setSqlQuery("select * from market_kpi_monthly");
        modelReq.setModelDetail(modelDetail);
        ModelResp model = modelService.createModel(modelReq, defaultUser);
        updatePercentMetricDataFormatType(model);
        return model;
    }

    // Measure 类无 dataFormatType 字段，模型创建时自动生成的 Metric 需在此补充百分比格式化类型
    private void updatePercentMetricDataFormatType(ModelResp model) {
        int updated = 0;
        for (String bizName : percentMeasureBizNames) {
            try {
                MetricResp metricResp = metricService.getMetric(model.getId(), bizName);
                if (metricResp == null) {
                    log.warn("Metric not found for bizName={}, skip dataFormatType update",
                            bizName);
                    continue;
                }
                MetricReq metricReq = new MetricReq();
                metricReq.setId(metricResp.getId());
                metricReq.setModelId(metricResp.getModelId());
                // 不设置 name，绕过 NameCheckUtils 对名称中全角括号等特殊字符的校验。
                // MetricCheckUtils.checkParam 中 name 为 null 时跳过禁字检测，
                // BeanMapper.mapper 跳过 null 属性，不会覆盖数据库中已有名称。
                metricReq.setBizName(metricResp.getBizName());
                metricReq.setMetricDefineType(metricResp.getMetricDefineType());
                metricReq.setMetricDefineByMeasureParams(
                        metricResp.getMetricDefineByMeasureParams());
                metricReq.setDataFormatType(DataFormatTypeEnum.PERCENT.getName());
                metricService.updateMetric(metricReq, defaultUser);
                updated++;
            } catch (Exception e) {
                log.warn("Failed to update dataFormatType for measure {}: {}", bizName,
                        e.getMessage());
            }
        }
        log.info("Updated dataFormatType=percent for {}/{} measures", updated,
                percentMeasureBizNames.size());
    }

    private List<Measure> buildMeasuresFromResource() throws Exception {
        List<Measure> measures = new ArrayList<>();
        percentMeasureBizNames.clear();
        Resource resource = new ClassPathResource("db/market-kpi-measures.json");
        String json = StreamUtils.copyToString(resource.getInputStream(), StandardCharsets.UTF_8);
        JSONArray array = JSONArray.parseArray(json);
        for (int i = 0; i < array.size(); i++) {
            JSONObject obj = array.getJSONObject(i);
            String name = obj.getString("name");
            String bizName = obj.getString("bizName");
            String aggType = obj.getString("aggType");
            String dataFormatType = obj.getString("dataFormatType");
            // Measure 类无 dataFormatType 字段，记录 percent 类型留待 Metric 层处理
            if ("percent".equalsIgnoreCase(dataFormatType)) {
                percentMeasureBizNames.add(bizName);
            }
            measures.add(new Measure(name, bizName, aggType, 1));
        }
        log.info("Built {} measures from market-kpi-measures.json ({} percent-type)",
                measures.size(), percentMeasureBizNames.size());
        return measures;
    }

    // ---- Dataset ----

    private DataSetResp addDataSet(DomainResp domain) {
        DataSetReq dataSetReq = new DataSetReq();
        dataSetReq.setName("市场指标数据集");
        dataSetReq.setBizName("MarketKpiData");
        dataSetReq.setDomainId(domain.getId());
        dataSetReq.setDescription("广东移动市场重点指标分析数据集");
        dataSetReq.setAdmins(Lists.newArrayList("admin"));

        List<DataSetModelConfig> dataSetModelConfigs = getDataSetModelConfigs(domain.getId());
        for (DataSetModelConfig config : dataSetModelConfigs) {
            config.setIncludesAll(true);
        }
        DataSetDetail dataSetDetail = new DataSetDetail();
        dataSetDetail.setDataSetModelConfigs(dataSetModelConfigs);
        dataSetReq.setDataSetDetail(dataSetDetail);
        dataSetReq.setTypeEnum(TypeEnums.DATASET);

        QueryConfig queryConfig = new QueryConfig();
        AggregateTypeDefaultConfig aggregateTypeDefaultConfig = new AggregateTypeDefaultConfig();
        TimeDefaultConfig timeDefaultConfig = new TimeDefaultConfig();
        timeDefaultConfig.setTimeMode(TimeMode.LAST);
        timeDefaultConfig.setUnit(1);
        aggregateTypeDefaultConfig.setTimeDefaultConfig(timeDefaultConfig);
        queryConfig.setAggregateTypeDefaultConfig(aggregateTypeDefaultConfig);
        dataSetReq.setQueryConfig(queryConfig);

        return dataSetService.save(dataSetReq, defaultUser);
    }

    // ---- Terms ----

    private void addTerms(DomainResp domain) {
        addTerm(domain, "5G终端客户数", "5G终端客户到达数", "5g终端客户数", "5g终端", "fiveg_terminal_customers");
        addTerm(domain, "5G终端客户渗透率", "5G终端客户渗透率", "5g终端渗透率", "5g渗透率");
        addTerm(domain, "5GA资费客户到达数", "5GA资费客户到达数", "5ga资费", "5ga客户");
        addTerm(domain, "年累计通信净增客户数", "年累计通信净增客户数", "通信净增", "年累计通信", "年净增");
        addTerm(domain, "年累计新增客户留存率", "年累计新增客户留存率（通信口径）", "新增留存率", "留存率", "年累计留存");
        addTerm(domain, "通信客户数", "通信客户数", "通信用户", "通信客户");
        addTerm(domain, "离网客户数", "离网客户数", "离网用户", "离网数");
        log.info("MarketKpi terms created for domainId={}", domain.getId());
    }

    private void addTerm(DomainResp domain, String name, String description, String... aliasArr) {
        TermReq termReq = new TermReq();
        termReq.setName(name);
        termReq.setDescription(description);
        termReq.setAlias(Lists.newArrayList(aliasArr));
        termReq.setDomainId(domain.getId());
        termService.saveOrUpdate(termReq, defaultUser);
    }

    // ---- Agent ----

    private Agent addAgent(Long dataSetId) {
        Agent agent = new Agent();
        agent.setName(AGENT_NAME);
        agent.setDescription("帮您分析广东移动市场重点指标，包括通信客户、5G终端、宽带、流量等多维度分析。2026年1-7月数据为演示数据。");
        agent.setStatus(1);
        agent.setEnableSearch(1);
        agent.setExamples(Lists.newArrayList("2026年6月广东各地市通信客户数", "广州通信客户数同比", "2026年6月各地市存量客户数",
                "2026年6月通信客户数最多的地市", "2026年6月各地市通信客户数占比", "2026年6月各地市离网客户数排名", "完成率后三的地市",
                "2026年6月各地市有线宽带到达客户数"));

        ToolConfig toolConfig = new ToolConfig();
        DatasetTool datasetTool = new DatasetTool();
        datasetTool.setId("1");
        datasetTool.setType(AgentToolType.DATASET);
        datasetTool.setDataSetIds(Lists.newArrayList(dataSetId));
        toolConfig.getTools().add(datasetTool);
        agent.setToolConfig(JSONObject.toJSONString(toolConfig));

        Map<String, ChatApp> chatAppConfig =
                Maps.newHashMap(ChatAppManager.getAllApps(AppModule.CHAT));
        chatAppConfig.values().forEach(app -> app.setChatModelId(demoChatModel.getId()));
        agent.setChatAppConfig(chatAppConfig);
        agent.setAdmins(Lists.newArrayList("alice"));
        agent.setViewers(Lists.newArrayList("tom", "jack"));
        return agentService.createAgent(agent, defaultUser);
    }

    private void configureLevelTypeDimValueMaps(ModelResp model) {
        try {
            DimensionResp levelCodeDim = dimensionService.getDimension("level_code", model.getId());
            if (levelCodeDim == null) {
                log.warn("level_code dimension not found for model {}", model.getId());
                return;
            }

            // 省 -> 0
            DimValueMap provLevel = new DimValueMap();
            provLevel.setTechName("0");
            provLevel.setBizName("省");
            provLevel.setAlias(Arrays.asList("省", "省级", "省公司", "全省", "广东"));

            // 地市 -> 1
            DimValueMap cityLevel = new DimValueMap();
            cityLevel.setTechName("1");
            cityLevel.setBizName("地市");
            cityLevel.setAlias(Arrays.asList("地市", "市级", "地市级", "地市公司", "市公司"));

            // 县 → 2
            DimValueMap countyLevel = new DimValueMap();
            countyLevel.setTechName("2");
            countyLevel.setBizName("县");
            countyLevel.setAlias(Arrays.asList("县", "县级", "县公司", "县市级"));

            // 网格 → 3
            DimValueMap gridLevel = new DimValueMap();
            gridLevel.setTechName("3");
            gridLevel.setBizName("网格");
            gridLevel.setAlias(Arrays.asList("网格", "网格级", "网格层"));

            DimensionReq dimensionReq = new DimensionReq();
            dimensionReq.setId(levelCodeDim.getId());
            dimensionReq.setModelId(model.getId());
            dimensionReq.setName(levelCodeDim.getName());
            dimensionReq.setBizName(levelCodeDim.getBizName());
            dimensionReq.setType(levelCodeDim.getType().name());
            dimensionReq.setExpr(levelCodeDim.getBizName());
            dimensionReq.setDescription(levelCodeDim.getDescription());
            dimensionReq
                    .setDimValueMaps(Arrays.asList(provLevel, cityLevel, countyLevel, gridLevel));
            dimensionService.updateDimension(dimensionReq, defaultUser);
            log.info("level_code DimValueMap configured: 省->0, 地市->1, 县->2, 网格->3");
        } catch (Exception e) {
            log.error("Failed to configure level_code dim value maps", e);
        }
    }
}
