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
@Order(4)
public class S2EcomDemo extends S2BaseDemo {

    public static final String AGENT_NAME = "订单分析助手";

    @Autowired
    private DataSourceProperties dataSourceProperties;

    public void doRun() {
        try {
            log.info("Starting ecommerce demo initialization...");

            // 1. Create domain
            DomainResp domain = addDomain();

            // 2. Create physical tables & insert data via JDBC
            executeSqlResource("db/ecom-schema.sql");
            executeSqlResource("db/ecom-data.sql");

            // 3. Create models
            ModelResp customerModel = addCustomerModel(domain, demoDatabase);
            ModelResp productModel = addProductModel(domain, demoDatabase);
            ModelResp orderModel = addOrderModel(domain, demoDatabase);
            ModelResp orderItemModel = addOrderItemModel(domain, demoDatabase);

            // 4. Add model relations
            addModelRela(domain, orderModel, customerModel, "customer_id");
            addModelRela(domain, orderItemModel, orderModel, "order_id");
            addModelRela(domain, orderItemModel, productModel, "product_id");

            // 5. Create dataset
            DataSetResp dataset =
                    addDataSet(domain, orderModel, customerModel, productModel, orderItemModel);
            Long dataSetId = dataset.getId();

            // 6. Create agent
            addAgent(dataSetId);

            log.info("Ecommerce demo initialized successfully. DataSet: {}", dataSetId);
        } catch (Exception e) {
            log.error("Failed to initialize ecommerce demo", e);
        }
    }

    @Override
    protected boolean checkNeedToRun() {
        List<DomainResp> domainList = domainService.getDomainList();
        for (DomainResp domainResp : domainList) {
            if (domainResp.getBizName().equalsIgnoreCase("ecommerce")) {
                log.info("Already exist domain:ecommerce, no need to run demo");
                return false;
            }
        }
        return true;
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
        domainReq.setName("电商数据域");
        domainReq.setBizName("ecommerce");
        domainReq.setParentId(0L);
        domainReq.setStatus(com.tencent.supersonic.common.pojo.enums.StatusEnum.ONLINE.getCode());
        domainReq.setViewers(Arrays.asList("admin", "tom"));
        domainReq.setAdmins(Arrays.asList("admin", "jack"));
        domainReq.setIsOpen(1);
        return domainService.createDomain(domainReq, defaultUser);
    }

    // ---- Models ----

    private ModelResp addCustomerModel(DomainResp domain, DatabaseResp database) throws Exception {
        ModelReq modelReq = new ModelReq();
        modelReq.setName("客户");
        modelReq.setBizName("mall_customers");
        modelReq.setDescription("客户信息表");
        modelReq.setDatabaseId(database.getId());
        modelReq.setDomainId(domain.getId());
        modelReq.setViewers(Arrays.asList("admin", "tom", "jack"));
        modelReq.setViewOrgs(Collections.singletonList("1"));
        modelReq.setAdmins(Collections.singletonList("admin"));
        modelReq.setAdminOrgs(Collections.emptyList());

        ModelDetail modelDetail = new ModelDetail();

        List<Identify> identifiers = new ArrayList<>();
        identifiers.add(new Identify("客户ID", IdentifyType.primary.name(), "customer_id"));
        modelDetail.setIdentifiers(identifiers);

        List<Dimension> dimensions = new ArrayList<>();
        dimensions.add(new Dimension("客户姓名", "customer_name", DimensionType.categorical, 1));
        dimensions.add(new Dimension("性别", "gender", DimensionType.categorical, 1));
        dimensions.add(new Dimension("城市", "city", DimensionType.categorical, 1));
        dimensions.add(new Dimension("会员等级", "level", DimensionType.categorical, 1));
        dimensions.add(new Dimension("注册日期", "register_date", DimensionType.time, 1));
        modelDetail.setDimensions(dimensions);

        modelDetail.setMeasures(new ArrayList<>());
        modelDetail.setQueryType("sql_query");
        modelDetail.setSqlQuery("select * from mall_customers");
        modelReq.setModelDetail(modelDetail);
        return modelService.createModel(modelReq, defaultUser);
    }

    private ModelResp addProductModel(DomainResp domain, DatabaseResp database) throws Exception {
        ModelReq modelReq = new ModelReq();
        modelReq.setName("商品");
        modelReq.setBizName("mall_products");
        modelReq.setDescription("商品信息表");
        modelReq.setDatabaseId(database.getId());
        modelReq.setDomainId(domain.getId());
        modelReq.setViewers(Arrays.asList("admin", "tom", "jack"));
        modelReq.setViewOrgs(Collections.singletonList("1"));
        modelReq.setAdmins(Collections.singletonList("admin"));
        modelReq.setAdminOrgs(Collections.emptyList());

        ModelDetail modelDetail = new ModelDetail();

        List<Identify> identifiers = new ArrayList<>();
        identifiers.add(new Identify("商品ID", IdentifyType.primary.name(), "product_id"));
        modelDetail.setIdentifiers(identifiers);

        List<Dimension> dimensions = new ArrayList<>();
        dimensions.add(new Dimension("商品名称", "product_name", DimensionType.categorical, 1));
        dimensions.add(new Dimension("品类", "category", DimensionType.categorical, 1));
        dimensions.add(new Dimension("品牌", "brand", DimensionType.categorical, 1));
        modelDetail.setDimensions(dimensions);

        List<Measure> measures = new ArrayList<>();
        measures.add(new Measure("单价", "unit_price", AggOperatorEnum.AVG.name(), 1));
        modelDetail.setMeasures(measures);

        modelDetail.setQueryType("sql_query");
        modelDetail.setSqlQuery("select * from mall_products");
        modelReq.setModelDetail(modelDetail);
        return modelService.createModel(modelReq, defaultUser);
    }

    private ModelResp addOrderModel(DomainResp domain, DatabaseResp database) throws Exception {
        ModelReq modelReq = new ModelReq();
        modelReq.setName("订单");
        modelReq.setBizName("mall_orders");
        modelReq.setDescription("订单表");
        modelReq.setDatabaseId(database.getId());
        modelReq.setDomainId(domain.getId());
        modelReq.setViewers(Arrays.asList("admin", "tom", "jack"));
        modelReq.setViewOrgs(Collections.singletonList("1"));
        modelReq.setAdmins(Collections.singletonList("admin"));
        modelReq.setAdminOrgs(Collections.emptyList());

        ModelDetail modelDetail = new ModelDetail();

        List<Identify> identifiers = new ArrayList<>();
        identifiers.add(new Identify("订单ID", IdentifyType.primary.name(), "order_id"));
        identifiers.add(new Identify("客户ID", IdentifyType.foreign.name(), "customer_id"));
        modelDetail.setIdentifiers(identifiers);

        List<Dimension> dimensions = new ArrayList<>();
        dimensions.add(
                new Dimension("order_date(下单日期)", "order_date", DimensionType.partition_time, 1));
        dimensions.add(new Dimension("status(订单状态)", "status", DimensionType.categorical, 1));
        dimensions.add(new Dimension("pay_type(支付方式)", "pay_type", DimensionType.categorical, 1));
        dimensions.add(
                new Dimension("coupon_code(优惠券码)", "coupon_code", DimensionType.categorical, 1));
        dimensions.add(new Dimension("express_company(快递公司)", "express_company",
                DimensionType.categorical, 1));
        dimensions.add(
                new Dimension("customer_name(收货人)", "customer_name", DimensionType.categorical, 1));
        dimensions.add(new Dimension("customer_phone(收货电话)", "customer_phone",
                DimensionType.categorical, 1));
        dimensions.add(new Dimension("customer_address(收货地址)", "customer_address",
                DimensionType.categorical, 1));
        modelDetail.setDimensions(dimensions);

        List<Measure> measures = new ArrayList<>();
        measures.add(new Measure("原价金额", "total_amount", AggOperatorEnum.SUM.name(), 1));
        measures.add(new Measure("优惠金额", "discount_amount", AggOperatorEnum.SUM.name(), 1));
        measures.add(new Measure("销售额", "actual_amount", AggOperatorEnum.SUM.name(), 1));
        measures.add(new Measure("运费", "shipping_fee", AggOperatorEnum.SUM.name(), 1));
        modelDetail.setMeasures(measures);

        modelDetail.setQueryType("sql_query");
        modelDetail.setSqlQuery("select * from mall_orders");
        modelReq.setModelDetail(modelDetail);
        return modelService.createModel(modelReq, defaultUser);
    }

    private ModelResp addOrderItemModel(DomainResp domain, DatabaseResp database) throws Exception {
        ModelReq modelReq = new ModelReq();
        modelReq.setName("订单明细");
        modelReq.setBizName("mall_order_items");
        modelReq.setDescription("订单明细表");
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
        identifiers.add(new Identify("商品ID", IdentifyType.foreign.name(), "product_id"));
        modelDetail.setIdentifiers(identifiers);

        modelDetail.setDimensions(new ArrayList<>());

        List<Measure> measures = new ArrayList<>();
        measures.add(new Measure("数量", "quantity", AggOperatorEnum.SUM.name(), 1));
        measures.add(new Measure("明细金额", "amount", AggOperatorEnum.SUM.name(), 1));
        modelDetail.setMeasures(measures);

        modelDetail.setQueryType("sql_query");
        modelDetail.setSqlQuery("select * from mall_order_items");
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

    private DataSetResp addDataSet(DomainResp domain, ModelResp ordersModel,
            ModelResp customerModel, ModelResp productModel, ModelResp orderItemModel) {
        DataSetReq dataSetReq = new DataSetReq();
        dataSetReq.setName("订单数据集");
        dataSetReq.setBizName("OrderData");
        dataSetReq.setDomainId(domain.getId());
        dataSetReq.setDescription("电商订单数据分析数据集");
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
        agent.setDescription("帮忙您分析电商订单数据，包括销售额、订单状态、支付方式、城市分布等多维度分析");
        agent.setStatus(1);
        agent.setEnableSearch(1);
        agent.setExamples(Lists.newArrayList("2026年6月销售额是多少", "哪个城市订单最多", "2026年6月微信支付占比多少",
                "2026年6月退款订单有哪些", "优惠券使用率排名", "2026年6月发货排行"));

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
