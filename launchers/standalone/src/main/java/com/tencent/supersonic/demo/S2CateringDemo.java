package com.tencent.supersonic.demo;

import com.alibaba.fastjson.JSONObject;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.tencent.supersonic.chat.server.agent.Agent;
import com.tencent.supersonic.chat.server.agent.AgentToolType;
import com.tencent.supersonic.chat.server.agent.DatasetTool;
import com.tencent.supersonic.chat.server.agent.ToolConfig;
import com.tencent.supersonic.common.pojo.ChatApp;
import com.tencent.supersonic.common.pojo.JoinCondition;
import com.tencent.supersonic.common.pojo.ModelRela;
import com.tencent.supersonic.common.pojo.enums.*;
import com.tencent.supersonic.common.util.ChatAppManager;
import com.tencent.supersonic.headless.api.pojo.*;
import com.tencent.supersonic.headless.api.pojo.enums.DimensionType;
import com.tencent.supersonic.headless.api.pojo.enums.IdentifyType;
import com.tencent.supersonic.headless.api.pojo.request.DataSetReq;
import com.tencent.supersonic.headless.api.pojo.request.DomainReq;
import com.tencent.supersonic.headless.api.pojo.request.ModelReq;
import com.tencent.supersonic.headless.api.pojo.response.DataSetResp;
import com.tencent.supersonic.headless.api.pojo.response.DatabaseResp;
import com.tencent.supersonic.headless.api.pojo.response.DomainResp;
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
@Order(5)
public class S2CateringDemo extends S2BaseDemo {

    public static final String AGENT_NAME = "餐饮分析助手";

    @Autowired
    private DataSourceProperties dataSourceProperties;

    public void doRun() {
        try {
            log.info("Starting catering demo initialization...");

            // 1. Create domain
            log.info("Catering step 1: creating domain...");
            DomainResp domain = addDomain();
            log.info("Catering step 1 done: domainId={}", domain.getId());

            // 2. Create physical tables & insert data via JDBC (容错：表已通过 psql 手动创建时跳过)
            try {
                log.info("Catering step 2: executing SQL resources...");
                executeSqlResource("db/catering-schema.sql");
                executeSqlResource("db/catering-data.sql");
                log.info("Catering step 2 done");
            } catch (Exception e) {
                log.warn("Catering step 2 failed (tables may already exist), continuing... {}",
                        e.getMessage());
            }

            // 3. Create models
            log.info("Catering step 3: creating models...");
            ModelResp tableModel = addTableModel(domain, demoDatabase);
            log.info("Catering step 3a done: tableModelId={}", tableModel.getId());
            ModelResp dishModel = addDishModel(domain, demoDatabase);
            log.info("Catering step 3b done: dishModelId={}", dishModel.getId());
            ModelResp orderModel = addOrderModel(domain, demoDatabase);
            log.info("Catering step 3c done: orderModelId={}", orderModel.getId());
            ModelResp orderItemModel = addOrderItemModel(domain, demoDatabase);
            log.info("Catering step 3d done: orderItemModelId={}", orderItemModel.getId());

            // 4. Add model relations
            log.info("Catering step 4: adding model relations...");
            addModelRela(domain, orderModel, tableModel, "table_id");
            addModelRela(domain, orderItemModel, orderModel, "order_id");
            addModelRela(domain, orderItemModel, dishModel, "dish_id");
            log.info("Catering step 4 done");

            // 5. Create dataset
            log.info("Catering step 5: creating dataset...");
            DataSetResp dataset =
                    addDataSet(domain, orderModel, tableModel, dishModel, orderItemModel);
            Long dataSetId = dataset.getId();
            log.info("Catering step 5 done: dataSetId={}", dataSetId);

            // 6. Create agent
            log.info("Catering step 6: creating agent...");
            addAgent(dataSetId);

            log.info("Catering demo initialized successfully. DataSet: {}", dataSetId);
        } catch (Exception e) {
            log.error("Failed to initialize catering demo", e);
        }
    }

    @Override
    protected boolean checkNeedToRun() {
        try {
            List<DomainResp> domainList = domainService.getDomainList();
            for (DomainResp domainResp : domainList) {
                if (domainResp.getBizName().equalsIgnoreCase("catering")) {
                    log.info("Already exist domain:catering, no need to run demo");
                    return false;
                }
            }
            log.info("Catering checkNeedToRun: true (no existing catering domain)");
            return true;
        } catch (Exception e) {
            log.error("Catering checkNeedToRun error", e);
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
        domainReq.setName("餐饮数据域");
        domainReq.setBizName("catering");
        domainReq.setParentId(0L);
        domainReq.setStatus(com.tencent.supersonic.common.pojo.enums.StatusEnum.ONLINE.getCode());
        domainReq.setViewers(Arrays.asList("admin", "tom"));
        domainReq.setAdmins(Arrays.asList("admin", "jack"));
        domainReq.setIsOpen(1);
        return domainService.createDomain(domainReq, defaultUser);
    }

    // ---- Models ----

    private ModelResp addTableModel(DomainResp domain, DatabaseResp database) throws Exception {
        ModelReq modelReq = new ModelReq();
        modelReq.setName("餐桌");
        modelReq.setBizName("catering_tables");
        modelReq.setDescription("餐桌信息表");
        modelReq.setDatabaseId(database.getId());
        modelReq.setDomainId(domain.getId());
        modelReq.setViewers(Arrays.asList("admin", "tom", "jack"));
        modelReq.setViewOrgs(Collections.singletonList("1"));
        modelReq.setAdmins(Collections.singletonList("admin"));
        modelReq.setAdminOrgs(Collections.emptyList());

        ModelDetail modelDetail = new ModelDetail();

        List<Identify> identifiers = new ArrayList<>();
        identifiers.add(new Identify("餐桌ID", IdentifyType.primary.name(), "table_id"));
        modelDetail.setIdentifiers(identifiers);

        List<Dimension> dimensions = new ArrayList<>();
        dimensions.add(new Dimension("table_no(桌号)", "table_no", DimensionType.categorical, 1));
        dimensions.add(new Dimension("area(区域)", "area", DimensionType.categorical, 1));
        dimensions.add(new Dimension("capacity(容纳人数)", "capacity", DimensionType.categorical, 1));
        dimensions.add(new Dimension("status(状态)", "status", DimensionType.categorical, 1));
        modelDetail.setDimensions(dimensions);

        modelDetail.setMeasures(new ArrayList<>());
        modelDetail.setQueryType("sql_query");
        modelDetail.setSqlQuery("select * from catering_tables");
        modelReq.setModelDetail(modelDetail);
        return modelService.createModel(modelReq, defaultUser);
    }

    private ModelResp addDishModel(DomainResp domain, DatabaseResp database) throws Exception {
        ModelReq modelReq = new ModelReq();
        modelReq.setName("菜品");
        modelReq.setBizName("catering_dishes");
        modelReq.setDescription("菜品信息表");
        modelReq.setDatabaseId(database.getId());
        modelReq.setDomainId(domain.getId());
        modelReq.setViewers(Arrays.asList("admin", "tom", "jack"));
        modelReq.setViewOrgs(Collections.singletonList("1"));
        modelReq.setAdmins(Collections.singletonList("admin"));
        modelReq.setAdminOrgs(Collections.emptyList());

        ModelDetail modelDetail = new ModelDetail();

        List<Identify> identifiers = new ArrayList<>();
        identifiers.add(new Identify("菜品ID", IdentifyType.primary.name(), "dish_id"));
        modelDetail.setIdentifiers(identifiers);

        List<Dimension> dimensions = new ArrayList<>();
        dimensions.add(new Dimension("菜品名称", "dish_name", DimensionType.categorical, 1));
        dimensions.add(new Dimension("菜系", "category", DimensionType.categorical, 1));
        dimensions.add(new Dimension("分类", "sub_category", DimensionType.categorical, 1));
        dimensions.add(new Dimension("是否辣菜", "is_spicy", DimensionType.categorical, 1));
        Dimension signatureDim =
                new Dimension("是否招牌", "is_signature", DimensionType.categorical, 1);
        signatureDim.setDescription("true表示招牌菜，查询招牌菜时用此字段做筛选条件");
        dimensions.add(signatureDim);
        dimensions.add(new Dimension("状态", "status", DimensionType.categorical, 1));
        modelDetail.setDimensions(dimensions);

        List<Measure> measures = new ArrayList<>();
        measures.add(new Measure("售价", "price", AggOperatorEnum.AVG.name(), 1));
        measures.add(new Measure("成本", "cost", AggOperatorEnum.AVG.name(), 1));
        modelDetail.setMeasures(measures);

        modelDetail.setQueryType("sql_query");
        modelDetail.setSqlQuery("select * from catering_dishes");
        modelReq.setModelDetail(modelDetail);
        return modelService.createModel(modelReq, defaultUser);
    }

    private ModelResp addOrderModel(DomainResp domain, DatabaseResp database) throws Exception {
        ModelReq modelReq = new ModelReq();
        modelReq.setName("餐饮订单");
        modelReq.setBizName("catering_orders");
        modelReq.setDescription("餐饮订单表");
        modelReq.setDatabaseId(database.getId());
        modelReq.setDomainId(domain.getId());
        modelReq.setViewers(Arrays.asList("admin", "tom", "jack"));
        modelReq.setViewOrgs(Collections.singletonList("1"));
        modelReq.setAdmins(Collections.singletonList("admin"));
        modelReq.setAdminOrgs(Collections.emptyList());

        ModelDetail modelDetail = new ModelDetail();

        List<Identify> identifiers = new ArrayList<>();
        identifiers.add(new Identify("订单ID", IdentifyType.primary.name(), "order_id"));
        identifiers.add(new Identify("餐桌ID", IdentifyType.foreign.name(), "table_id"));
        modelDetail.setIdentifiers(identifiers);

        List<Dimension> dimensions = new ArrayList<>();
        dimensions.add(new Dimension("下单时间", "order_time", DimensionType.partition_time, 1));
        dimensions.add(new Dimension("就餐类型", "order_type", DimensionType.categorical, 1));
        dimensions.add(new Dimension("支付方式", "pay_type", DimensionType.categorical, 1));
        dimensions.add(new Dimension("订单状态", "status", DimensionType.categorical, 1));
        dimensions.add(new Dimension("服务员", "waiter_name", DimensionType.categorical, 1));
        modelDetail.setDimensions(dimensions);

        List<Measure> measures = new ArrayList<>();
        measures.add(new Measure("订单总额", "total_amount", AggOperatorEnum.SUM.name(), 1));
        measures.add(new Measure("优惠金额", "discount_amount", AggOperatorEnum.SUM.name(), 1));
        measures.add(new Measure("实付金额", "actual_amount", AggOperatorEnum.SUM.name(), 1));
        measures.add(new Measure("就餐人数", "customer_count", AggOperatorEnum.SUM.name(), 1));
        modelDetail.setMeasures(measures);

        modelDetail.setQueryType("sql_query");
        modelDetail.setSqlQuery("select * from catering_orders");
        modelReq.setModelDetail(modelDetail);
        return modelService.createModel(modelReq, defaultUser);
    }

    private ModelResp addOrderItemModel(DomainResp domain, DatabaseResp database) throws Exception {
        ModelReq modelReq = new ModelReq();
        modelReq.setName("餐饮订单明细");
        modelReq.setBizName("catering_order_items");
        modelReq.setDescription("餐饮订单明细表");
        modelReq.setDatabaseId(database.getId());
        modelReq.setDomainId(domain.getId());
        modelReq.setViewers(Arrays.asList("admin", "tom", "jack"));
        modelReq.setViewOrgs(Collections.singletonList("1"));
        modelReq.setAdmins(Collections.singletonList("admin"));
        modelReq.setAdminOrgs(Collections.emptyList());

        ModelDetail modelDetail = new ModelDetail();

        List<Identify> identifiers = new ArrayList<>();
        identifiers.add(new Identify("明细ID", IdentifyType.primary.name(), "item_id"));
        identifiers.add(new Identify("订单ID", IdentifyType.foreign.name(), "order_id"));
        identifiers.add(new Identify("菜品ID", IdentifyType.foreign.name(), "dish_id"));
        modelDetail.setIdentifiers(identifiers);

        modelDetail.setDimensions(
                Lists.newArrayList(new Dimension("菜品名称", "dish_name", DimensionType.categorical, 1),
                        new Dimension("菜系", "category", DimensionType.categorical, 1),
                        new Dimension("是否招牌", "is_signature", DimensionType.categorical, 1),
                        new Dimension("是否辣菜", "is_spicy", DimensionType.categorical, 1)));

        List<Measure> measures = new ArrayList<>();
        measures.add(new Measure("数量", "quantity", AggOperatorEnum.SUM.name(), 1));
        measures.add(new Measure("明细金额", "amount", AggOperatorEnum.SUM.name(), 1));
        modelDetail.setMeasures(measures);

        modelDetail.setQueryType("sql_query");
        modelDetail.setSqlQuery("select * from catering_order_items");
        modelReq.setModelDetail(modelDetail);
        return modelService.createModel(modelReq, defaultUser);
    }

    // ---- Model Relations ----

    private void addModelRela(DomainResp domain, ModelResp fromModel, ModelResp toModel,
            String joinField) {
        List<JoinCondition> joinConditions = Lists.newArrayList();
        joinConditions.add(new JoinCondition(joinField, joinField, FilterOperatorEnum.EQUALS));
        ModelRela modelRelaReq = new ModelRela();
        modelRelaReq.setDomainId(domain.getId());
        modelRelaReq.setFromModelId(fromModel.getId());
        modelRelaReq.setToModelId(toModel.getId());
        modelRelaReq.setJoinType("inner join");
        modelRelaReq.setJoinConditions(joinConditions);
        modelRelaService.save(modelRelaReq, defaultUser);
    }

    // ---- Dataset ----

    private DataSetResp addDataSet(DomainResp domain, ModelResp orderModel, ModelResp tableModel,
            ModelResp dishModel, ModelResp orderItemModel) {
        DataSetReq dataSetReq = new DataSetReq();
        dataSetReq.setName("餐饮订单数据集");
        dataSetReq.setBizName("CateringOrderData");
        dataSetReq.setDomainId(domain.getId());
        dataSetReq.setDescription("餐饮订单数据分析数据集");
        dataSetReq.setAdmins(Lists.newArrayList("admin"));

        List<DataSetModelConfig> dataSetModelConfigs = getDataSetModelConfigs(domain.getId());
        for (DataSetModelConfig config : dataSetModelConfigs) {
            config.setIncludesAll(true);
        }
        DataSetDetail dataSetDetail = new DataSetDetail();
        dataSetDetail.setDataSetModelConfigs(dataSetModelConfigs);
        dataSetReq.setDataSetDetail(dataSetDetail);
        dataSetReq.setTypeEnum(com.tencent.supersonic.common.pojo.enums.TypeEnums.DATASET);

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

    // ---- Agent ----

    private Agent addAgent(Long dataSetId) {
        Agent agent = new Agent();
        agent.setName(AGENT_NAME);
        agent.setDescription("帮您分析餐饮订单数据，包括消费金额、菜系销量、桌号使用、服务员业绩等多维度分析");
        agent.setStatus(1);
        agent.setEnableSearch(1);
        agent.setExamples(Lists.newArrayList("2026年6月各桌号消费金额是多少", "2026年6月堂食和外卖的订单比例",
                "2026年6月各服务员的订单数量", "2026年6月服务员业绩排行", "2026年6月各订单类型的订单数量"));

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
}
