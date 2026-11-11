-- ====================================================================
-- Milestone M4: Target Audience Persona & Campaign Promotion Offers
-- ====================================================================

CREATE TABLE IF NOT EXISTS audience_profile (
    id BIGSERIAL PRIMARY KEY,
    tenant_id VARCHAR(64) NOT NULL DEFAULT 'tenant_default',
    merchant_id BIGINT NOT NULL,
    brand_id BIGINT,
    name VARCHAR(128) NOT NULL,
    demographics VARCHAR(256),
    pain_points TEXT,
    buying_motivation TEXT,
    hesitations TEXT,
    suggested_cta TEXT,
    status VARCHAR(32) NOT NULL DEFAULT 'ACTIVE',
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX IF NOT EXISTS idx_audience_tenant_merchant ON audience_profile (tenant_id, merchant_id, brand_id);

CREATE TABLE IF NOT EXISTS campaign (
    id BIGSERIAL PRIMARY KEY,
    tenant_id VARCHAR(64) NOT NULL DEFAULT 'tenant_default',
    merchant_id BIGINT NOT NULL,
    brand_id BIGINT,
    store_id BIGINT,
    campaign_code VARCHAR(64) NOT NULL,
    title VARCHAR(128) NOT NULL,
    campaign_type VARCHAR(64) NOT NULL DEFAULT 'DISCOUNT',
    offer_details TEXT,
    banner_url VARCHAR(512),
    start_at TIMESTAMPTZ NOT NULL,
    end_at TIMESTAMPTZ NOT NULL,
    quota_limit INT DEFAULT 100,
    quota_remaining INT DEFAULT 100,
    status VARCHAR(32) NOT NULL DEFAULT 'ACTIVE',
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE UNIQUE INDEX IF NOT EXISTS uk_campaign_tenant_code ON campaign (tenant_id, campaign_code);
CREATE INDEX IF NOT EXISTS idx_campaign_time_guard ON campaign (tenant_id, merchant_id, status, start_at, end_at);

-- Seed Sample Audience Profiles
INSERT INTO audience_profile (id, tenant_id, merchant_id, brand_id, name, demographics, pain_points, buying_motivation, hesitations, suggested_cta, status)
VALUES
(1, 'tenant_default', 1, 1, '同城年轻情侣与闺蜜品质聚餐', '22-35岁高新园区都市白领，注重食材品质与探店拍照出片', 
 '["外卖吃腻了想吃顿好的又怕踩雷","担心烤肉店使用合成冻肉油脂发腻","排队动辄1小时极度消耗耐心"]', 
 '["现切安格斯鲜肉品质看得见","露台观景位拍照出片率高","秘制鲜熬果酱清爽解腻"]', 
 '["周末高峰期万达车位紧张","包厢是否设有最低消费门槛"]', 
 '“点击左下角一键预约高新万达店观景包厢，到店送招牌无菌蛋拌牛肉一份！”', 'ACTIVE'),
(2, 'tenant_default', 2, 2, '7-14岁青少儿科技启蒙与培优家长', '30-45岁注重孩子综合逻辑素养与AI未来竞争力的家庭', 
 '["孩子沉迷手机游戏无法自拔","市面编程课以纯玩积木为主缺乏算法教研","担心学不会半途而废浪费资金"]', 
 '["清北名师双师授课体系过硬","能亲手开发可交互的AI小游戏激发成就感","教育部白名单全国竞赛辅导经验"]', 
 '["零基础孩子能否跟得上节奏","校区交通与课后辅导答疑机制"]', 
 '“立即预约中关村校区1对1名师AI试听课，免费领取《青少儿人工智能成长路线白皮书》！”', 'ACTIVE')
ON CONFLICT (id) DO NOTHING;

-- Seed Sample Campaigns
INSERT INTO campaign (id, tenant_id, merchant_id, brand_id, store_id, campaign_code, title, campaign_type, offer_details, start_at, end_at, quota_limit, quota_remaining, status)
VALUES
(1, 'tenant_default', 1, 1, 1, 'CMP-202611-01', '炭火慢烤鲜肉季 · 周末双人欢聚立减40', 'DISCOUNT', 
 '到店消费满200元立减40元，附赠主厨手熬鲜果柠檬茶2杯，仅限高新万达旗舰店堂食使用。', 
 CURRENT_TIMESTAMP - INTERVAL '1 day', CURRENT_TIMESTAMP + INTERVAL '30 day', 200, 142, 'ACTIVE'),
(2, 'tenant_default', 2, 2, 2, 'CMP-202611-02', '人工智能冬令营体验周 · 9.9元名师启蒙特惠', 'TRIAL', 
 '原价299元Python & AI趣味体验课，限时秒杀仅需9.9元，包含90分钟上机实战+逻辑评估报告。', 
 CURRENT_TIMESTAMP - INTERVAL '2 day', CURRENT_TIMESTAMP + INTERVAL '15 day', 50, 18, 'ACTIVE')
ON CONFLICT (id) DO NOTHING;

SELECT setval('audience_profile_id_seq', (SELECT COALESCE(MAX(id), 1) FROM audience_profile));
SELECT setval('campaign_id_seq', (SELECT COALESCE(MAX(id), 1) FROM campaign));
