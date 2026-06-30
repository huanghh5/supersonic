-- ============================================================
-- Market KPI demo schema for PostgreSQL
-- Purpose: 广西移动市场重点指标月报表宽表（7 维度 + 105 指标）
-- Source : doc/测试数据/400003812_市场重点指标发展监控体系指标月报表_jianziyan1_2026年04月_广西移动公司.xlsx
-- Note   : stat_period 为 DATE 类型（每月1号，如 2026-04-01）；
--          百分比类指标清洗后按小数存储（如 67.96% -> 0.6796）；
--          渠道份额/净增比/DOU/人均量等为数值而非百分比，按 default 展示。
-- ============================================================

CREATE TABLE IF NOT EXISTS market_kpi_monthly (
    -- 维度字段（8个，含 id）
    id                SERIAL PRIMARY KEY,
    stat_period       DATE NOT NULL,             -- 统计周期（每月1号）
    level_type        VARCHAR(20) NOT NULL,      -- 层级：市公司/县公司/网格
    level_code        INTEGER NOT NULL,          -- 层级编码：1/2/3
    region_code       VARCHAR(20) NOT NULL,      -- 局向编码
    city_name         VARCHAR(50) NOT NULL,      -- 市公司名称
    county_name       VARCHAR(50) DEFAULT '-',   -- 县公司名称
    grid_name         VARCHAR(100) DEFAULT '-',   -- 网格名称

    -- 整体客户指标（7个）
    billing_ge0_customers      BIGINT,           -- 出账≥0客户到达数
    ytd_billing_ge0_net_add    BIGINT,           -- 年累计出账≥0净增客户数
    billing_gt0_customers      BIGINT,           -- 出账>0客户到达数
    ytd_billing_gt0_net_add    BIGINT,           -- 年累计出账>0净增客户数
    telecom_customers          BIGINT,           -- 通信客户数
    ytd_telecom_net_add        BIGINT,           -- 年累计通信净增客户数
    ytd_valid_new_customers    BIGINT,           -- 年累计有效新增客户数

    -- 新增客户指标（8个）
    new_valid_fusion_rate      NUMERIC(10,4),     -- 年新入网有效融合客户渗透率
    ytd_new_retention_rate     NUMERIC(10,4),    -- 年累计新增客户留存率（通信口径）
    ytd_new_net_ratio          NUMERIC(10,4),    -- 年累计新增净增比（通信口径）
    monthly_new_customers      BIGINT,           -- 当月新增客户数（剔批）
    monthly_new_share          NUMERIC(10,4),     -- 当月新增客户份额（新模型）
    monthly_pure_new_customers BIGINT,           -- 当月纯新增客户
    monthly_new_card_ratio    NUMERIC(10,4),     -- 当月新入网套卡占比
    monthly_new_prepay_rate    NUMERIC(10,4),    -- 当月新入网预存率（预存≥30）

    -- 存量客户指标（8个）
    churn_customers           BIGINT,            -- 离网客户数
    monthly_churn_rate        NUMERIC(10,4),     -- 月均客户离网率
    global_retention_scale    NUMERIC(10,4),     -- 拍照全球通客户规模保有率
    global_retention_revenue  NUMERIC(10,4),     -- 拍照全球通客户收入保有率
    mid_high_customers        BIGINT,            -- 中高端客户到达数
    ytd_mid_high_net_add      BIGINT,            -- 年累计中高端净增客户数
    upgrade_count             BIGINT,            -- 折后月租升档量
    downgrade_count           BIGINT,            -- 折后月租降档量

    -- 5G和终端发展指标（9个）
    fusion_rate               NUMERIC(10,4),     -- 宽移融合率
    fiveg_a_tariff_customers  BIGINT,            -- 5GA资费客户到达数
    fiveg_a_tariff_rate       NUMERIC(10,4),     -- 5GA资费客户渗透率
    fiveg_terminal_customers  BIGINT,            -- 5G终端客户数
    fiveg_terminal_rate       NUMERIC(10,4),      -- 5G终端客户渗透率
    ytd_fiveg_terminal_net    BIGINT,            -- 年累计5G终端客户净增数
    channel_fiveg_phone_sales BIGINT,            -- 泛全5G手机直销量
    mobile_plus_members_new   BIGINT,            -- 移动优选会员新增量
    mobile_plus_revenue       NUMERIC(16,2),     -- 移动优选会员收入

    -- AI手机 + 流量指标（11个）
    ai_phone_sales                    BIGINT,        -- AI手机销量
    monthly_data_growth_raw           NUMERIC(10,4), -- 当月手机上网流量同比增幅（原始口径）
    ytd_data_growth_raw               NUMERIC(10,4), -- 年累计手机上网流量同比增幅（原始口径）
    monthly_data_growth_valid         NUMERIC(10,4), -- 当月手机上网流量同比增幅（有效口径）
    ytd_data_growth_valid             NUMERIC(10,4), -- 年累计手机上网流量同比增幅（有效口径）
    monthly_data_growth_competition   NUMERIC(10,4), -- 当月手机上网流量同比增幅（劳动竞赛口径）
    ytd_data_growth_competition       NUMERIC(10,4), -- 年累计手机上网流量同比增幅（劳动竞赛口径）
    monthly_dou_gb                    NUMERIC(10,2), -- 当月手机上网客户DOU（GB）
    monthly_dou_growth                NUMERIC(10,4), -- 当月手机上网客户DOU同比增幅
    traffic_package_count             NUMERIC(12,2), -- 有价流量包办理量（万笔）
    traffic_package_completion        NUMERIC(10,4), -- 有价流量包目标完成率

    -- 业务量指标（4个）
    monthly_billing_duration  NUMERIC(20,2),     -- 当月计费时长
    monthly_billing_growth    NUMERIC(10,4),     -- 当月同比增幅
    ytd_billing_duration      NUMERIC(20,2),     -- 年累计费时长
    ytd_billing_growth       NUMERIC(10,4),     -- 年累同比增幅

    -- 有线市场发展指标（10个）
    wired_broadband_customers BIGINT,            -- 有线宽带到达客户数
    ytd_wired_net_add         BIGINT,            -- 年累计有线宽带净增客户数
    home_broadband_customers  BIGINT,            -- 家庭宽带到达客户数
    ytd_home_net_add          BIGINT,            -- 年累计家庭宽带净增客户数
    gigabit_customers         BIGINT,            -- 千兆宽带客户数（到达）
    ytd_gigabit_net_add       BIGINT,            -- 年累计千兆宽带净增客户数
    ytd_wired_new_customers   BIGINT,            -- 年累计有线宽带新增客户数
    monthly_home_churn_rate   NUMERIC(10,4),     -- 月均家宽客户离网率
    ytd_highrisk_renewal_rate NUMERIC(10,4),     -- 年累计存量高危宽带续费率
    smart_home_rate           NUMERIC(10,4),     -- 智家产品渗透率

    -- 移动高清指标（5个）
    mobile_hd_billing_customers   BIGINT,        -- 移动高清计费客户数
    ytd_mobile_hd_net_add        BIGINT,         -- 年累计移动高清计费净增客户数
    mobile_hd_rate               NUMERIC(10,4),  -- 移动高清计费客户渗透率
    ytd_mobile_hd_install_rate   NUMERIC(10,4),  -- 年累计移动高清同装率
    ytd_mobile_hd_convert_rate   NUMERIC(10,4),  -- 年累计移动高清到期转收费率

    -- 智能组网指标（4个）
    smart_network_customers   BIGINT,            -- 智能组网客户到达数（不含FTTR）
    ytd_smart_network_net     BIGINT,            -- 年累计智能组网净增数
    smart_network_rate        NUMERIC(10,4),     -- 智能组网渗透率
    ytd_smart_network_install NUMERIC(10,4),     -- 年累计智能组网同装率

    -- FTTR + 移动看家 + 大屏 + 健康养老（12个）
    fttr_customers             BIGINT,           -- FTTR客户到达数
    ytd_fttr_net_add           BIGINT,           -- 年累计FTTR净增客户数
    mobile_security_customers  BIGINT,           -- 移动看家客户到达数
    ytd_mobile_security_net    BIGINT,           -- 年累计移动看家净增客户数
    mobile_security_rate       NUMERIC(10,4),    -- 移动看家渗透率
    ytd_mobile_security_install NUMERIC(10,4),   -- 年累计移动看家同装率
    bigscreen_customers        BIGINT,           -- 大屏点播客户到达数
    ytd_bigscreen_net         BIGINT,           -- 年累计大屏点播净增客户数
    bigscreen_rate             NUMERIC(10,4),    -- 大屏点播渗透率
    health_elderly_customers   BIGINT,           -- 健康养老客户到达数
    ytd_health_elderly_net     BIGINT,           -- 年累计健康养老净增客户数
    health_elderly_rate        NUMERIC(10,4),    -- 健康养老渗透率

    -- 宽带可装率（1个）
    ytd_broadband_installable NUMERIC(10,4),     -- 年累计宽带可装率

    -- 新业务发展指标（7个）
    video_crbt_rate            NUMERIC(10,4),    -- 视频彩铃订购客户渗透率
    cloud_disk_app_rate        NUMERIC(10,4),    -- 移动云盘手机APP活跃客户渗透率
    cloud_disk_paid_users      BIGINT,           -- 移动云盘付费活跃用户
    rights_high_value_customers BIGINT,         -- 权益高价值客户到达数
    ytd_rights_high_value_net  BIGINT,           -- 年累计权益高价值客户净增客户数
    rights_independent_customers BIGINT,         -- 权益独立计费客户到达数
    rights_independent_rate    NUMERIC(10,4),    -- 权益独立计费客户渗透率

    -- 权益渠道指标（4个）
    ytd_rights_independent_net    BIGINT,        -- 年累计权益独立计费客户净增客户数
    rights_channel_dev_count     BIGINT,         -- 权益泛渠道发展量
    rights_channel_effective_stores BIGINT,     -- 权益泛渠道有效能店铺数
    rights_channel_effective_rate NUMERIC(10,4), -- 权益泛渠道有效能店铺占比

    -- 渠道发展指标（15个）
    channel_share                NUMERIC(10,4),  -- 渠道份额
    channel_share_yoy            NUMERIC(10,4),  -- 渠道份额同比
    home_broadband_channel_rate  NUMERIC(10,4),  -- 有家庭宽带销售的渠道占比
    pan_channel_key_biz_rate     NUMERIC(10,4),  -- 泛渠道重点业务占比
    community_store_expansion   NUMERIC(10,4),   -- 社区店拓店完成率
    community_store_break0_rate NUMERIC(10,4),  -- 社区店重点产品破0率
    township_break0_rate        NUMERIC(10,4),   -- 乡镇尾部重点产品破0率
    fiveg_terminal_channel_rate  NUMERIC(10,4),  -- 有5G终端销售的渠道占比
    ytd_public_channel_push_rate NUMERIC(10,4), -- 年累计公开渠道移动首推率
    direct_sales_per_capita      NUMERIC(12,2),  -- 直销人均重点有价业务量
    monthly_app_new_network_rate  NUMERIC(10,4), -- 当月中国移动APP新入网同装率
    monthly_app_new_terminal_rate  NUMERIC(10,4), -- 当月中国移动APP新终端同装率
    monthly_app_new_broadband_rate NUMERIC(10,4), -- 当月中国移动APP新宽带同装率
    monthly_store_app_rate       NUMERIC(10,4),  -- 当月实体渠道面对面办理存量业务APP同装率
    monthly_store_wechat_rate   NUMERIC(10,4)   -- 当月实体渠道面对面办理业务企微同装率
);


