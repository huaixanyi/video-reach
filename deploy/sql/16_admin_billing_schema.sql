-- =============================================================================
-- VideoReach AI · 12. 平台运营管理子系统（Admin & Billing）Schema
-- =============================================================================

-- 1. SaaS 租户订阅套餐配置表
CREATE TABLE IF NOT EXISTS bil_subscription_plan (
    id BIGSERIAL PRIMARY KEY,
    plan_code VARCHAR(64) UNIQUE NOT NULL,
    plan_name VARCHAR(128) NOT NULL,
    monthly_price NUMERIC(10, 2) NOT NULL,
    annual_price NUMERIC(10, 2) NOT NULL,
    render_quota_monthly INT NOT NULL DEFAULT 20,
    compute_points_monthly INT NOT NULL DEFAULT 1000,
    matrix_account_limit INT NOT NULL DEFAULT 2,
    features TEXT NOT NULL,
    is_recommended BOOLEAN NOT NULL DEFAULT FALSE,
    status VARCHAR(32) NOT NULL DEFAULT 'ACTIVE',
    created_at TIMESTAMP WITHOUT TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- 2. 商户当前订阅主档表
CREATE TABLE IF NOT EXISTS bil_tenant_subscription (
    id BIGSERIAL PRIMARY KEY,
    tenant_id VARCHAR(64) NOT NULL,
    merchant_id BIGINT NOT NULL,
    plan_code VARCHAR(64) NOT NULL,
    plan_name VARCHAR(128) NOT NULL,
    billing_cycle VARCHAR(32) NOT NULL DEFAULT 'MONTHLY',
    start_date DATE NOT NULL,
    expire_date DATE NOT NULL,
    remaining_compute_points INT NOT NULL DEFAULT 940,
    total_compute_points INT NOT NULL DEFAULT 1000,
    monthly_rendered_count INT NOT NULL DEFAULT 14,
    monthly_render_quota INT NOT NULL DEFAULT 60,
    auto_renew BOOLEAN NOT NULL DEFAULT TRUE,
    status VARCHAR(32) NOT NULL DEFAULT 'ACTIVE',
    created_at TIMESTAMP WITHOUT TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITHOUT TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX IF NOT EXISTS idx_bil_sub_tenant ON bil_tenant_subscription(tenant_id, merchant_id);

-- 3. 算力消耗与成本分摊核算流水账本表
CREATE TABLE IF NOT EXISTS bil_compute_ledger (
    id BIGSERIAL PRIMARY KEY,
    merchant_id BIGINT NOT NULL,
    task_type VARCHAR(64) NOT NULL,
    description VARCHAR(255) NOT NULL,
    resource_usage VARCHAR(128) NOT NULL,
    points_deducted INT NOT NULL DEFAULT 1,
    estimated_cost NUMERIC(10, 4) NOT NULL DEFAULT 0.0000,
    merchant_profit_margin NUMERIC(5, 2) NOT NULL DEFAULT 80.00,
    created_at TIMESTAMP WITHOUT TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX IF NOT EXISTS idx_bil_ledger_merchant ON bil_compute_ledger(merchant_id);
CREATE INDEX IF NOT EXISTS idx_bil_ledger_type ON bil_compute_ledger(task_type);

-- 4. 算力充值与套餐订购流水表
CREATE TABLE IF NOT EXISTS bil_recharge_order (
    id BIGSERIAL PRIMARY KEY,
    order_no VARCHAR(64) UNIQUE NOT NULL,
    merchant_id BIGINT NOT NULL,
    order_type VARCHAR(32) NOT NULL,
    title VARCHAR(255) NOT NULL,
    amount NUMERIC(10, 2) NOT NULL,
    points_added INT NOT NULL DEFAULT 0,
    pay_channel VARCHAR(32) NOT NULL DEFAULT 'WECHAT_PAY',
    pay_status VARCHAR(32) NOT NULL DEFAULT 'PAID',
    pay_time TIMESTAMP WITHOUT TIME ZONE,
    created_at TIMESTAMP WITHOUT TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX IF NOT EXISTS idx_bil_order_merchant ON bil_recharge_order(merchant_id);
CREATE INDEX IF NOT EXISTS idx_bil_order_no ON bil_recharge_order(order_no);

-- =============================================================================
-- 初始化基准套餐、商户订阅与核算账本数据 (Merchant ID = 1)
-- =============================================================================

INSERT INTO bil_subscription_plan (plan_code, plan_name, monthly_price, annual_price, render_quota_monthly, compute_points_monthly, matrix_account_limit, features, is_recommended, status)
VALUES
('BASIC', '基础体验版 (小微门店起步)', 299.00, 2990.00, 20, 1000, 2, '每月20条高清成片渲染, 基础行业知识库检索, 支持2个官方矩阵账号授权, 基础数据漏斗统计, 社区工单技术支持', FALSE, 'ACTIVE'),
('PROFESSIONAL', '专业运营版 (同城矩阵爆单)', 899.00, 8990.00, 60, 5000, 8, '每月60条1080P/60FPS视频压制, 专属RAG行业深度检索, 支持8个主流多平台账号授权, 双轨错峰自动排期推流, 5秒留存跳出归因与AI改写, 多渠道意向CRM自动捕获, 1对1微信专属客服', TRUE, 'ACTIVE'),
('ENTERPRISE', '旗舰连锁版 (大型连锁品牌定制)', 2999.00, 29990.00, 9999, 30000, 50, '无限次视频生产与快速优先渲染队列, 专属私有化向量数据库隔离, 支持50+跨门店矩阵账号群控, 完整到店ROI与跨门店获客效率排行榜, Agent周报月报全自动导出, 专属方案架构师驻场调优, SLA 99.9% 算力保障', FALSE, 'ACTIVE');

INSERT INTO bil_tenant_subscription (tenant_id, merchant_id, plan_code, plan_name, billing_cycle, start_date, expire_date, remaining_compute_points, total_compute_points, monthly_rendered_count, monthly_render_quota, auto_renew, status)
VALUES
('tenant_default', 1, 'PROFESSIONAL', '专业运营版 (同城矩阵爆单)', 'MONTHLY', CURRENT_DATE - INTERVAL '15 days', CURRENT_DATE + INTERVAL '15 days', 940, 1000, 14, 60, TRUE, 'ACTIVE');

INSERT INTO bil_compute_ledger (merchant_id, task_type, description, resource_usage, points_deducted, estimated_cost, merchant_profit_margin, created_at)
VALUES
(1, 'FFMPEG_RENDER', '【成片渲染】炭火五花肉微距爆汁特惠A版 (1080x1920 60FPS)', 'FFmpeg GPU 6.8s', 20, 0.0450, 88.50, CURRENT_TIMESTAMP - INTERVAL '2 hours'),
(1, 'TTS_AUDIO', '【TTS配音合成】Yunxi探店男声口播 1.15x语速 (368字符)', 'Edge-TTS 368 Chars', 5, 0.0080, 92.00, CURRENT_TIMESTAMP - INTERVAL '2 hours 5 minutes'),
(1, 'LLM_SCRIPT', '【分镜脚本生成】基于真实门店事实库生成3分镜无幻觉台本', 'DeepSeek-V3 1,850 Tokens', 10, 0.0120, 85.00, CURRENT_TIMESTAMP - INTERVAL '3 hours'),
(1, 'RAG_EMBEDDING', '【知识切片检索】同城餐饮爆款黄金3秒吸睛Hook余弦向量召回', 'pgvector 768-Dim Search', 5, 0.0050, 95.00, CURRENT_TIMESTAMP - INTERVAL '4 hours'),
(1, 'CRM_INTENT', '【意向识别清洗】公域评论区意向关键词NLP深度匹配与打标', 'NLP Rule Engine 1 Req', 2, 0.0020, 98.00, CURRENT_TIMESTAMP - INTERVAL '5 hours'),
(1, 'FFMPEG_RENDER', '【成片渲染】秘制牛排锅10年老方探店成片 (1080x1920 60FPS)', 'FFmpeg GPU 7.2s', 20, 0.0480, 87.50, CURRENT_TIMESTAMP - INTERVAL '1 day');

INSERT INTO bil_recharge_order (order_no, merchant_id, order_type, title, amount, points_added, pay_channel, pay_status, pay_time, created_at)
VALUES
('ORD202611010018', 1, 'PLAN_UPGRADE', '订购【专业运营版】月度订阅服务', 899.00, 5000, 'WECHAT_PAY', 'PAID', CURRENT_TIMESTAMP - INTERVAL '15 days', CURRENT_TIMESTAMP - INTERVAL '15 days'),
('ORD202611030042', 1, 'COMPUTE_RECHARGE', '算力加油包【超值 1,000 点】', 99.00, 1000, 'ALIPAY', 'PAID', CURRENT_TIMESTAMP - INTERVAL '3 days', CURRENT_TIMESTAMP - INTERVAL '3 days');
