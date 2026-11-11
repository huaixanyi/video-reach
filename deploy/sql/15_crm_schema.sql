-- =============================================================================
-- VideoReach AI · 11. 客户线索管理子系统（CRM）Schema
-- =============================================================================

-- 1. 客户意向线索表
CREATE TABLE IF NOT EXISTS crm_lead (
    id BIGSERIAL PRIMARY KEY,
    merchant_id BIGINT NOT NULL,
    store_id BIGINT,
    store_name VARCHAR(128),
    customer_name VARCHAR(64) NOT NULL,
    customer_avatar VARCHAR(255),
    customer_phone VARCHAR(32) NOT NULL,
    channel VARCHAR(32) NOT NULL DEFAULT 'DOUYIN',
    source_type VARCHAR(32) NOT NULL DEFAULT 'COMMENT',
    source_content TEXT NOT NULL,
    associated_video_id BIGINT,
    associated_video_title VARCHAR(255),
    intent_level VARCHAR(32) NOT NULL DEFAULT 'HIGH',
    intent_score INT NOT NULL DEFAULT 85,
    intent_tags TEXT,
    budget VARCHAR(64),
    status VARCHAR(32) NOT NULL DEFAULT 'NEW',
    assigned_staff VARCHAR(64),
    reserved_time TIMESTAMP WITHOUT TIME ZONE,
    last_follow_up_time TIMESTAMP WITHOUT TIME ZONE,
    created_at TIMESTAMP WITHOUT TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITHOUT TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX IF NOT EXISTS idx_crm_lead_merchant ON crm_lead(merchant_id);
CREATE INDEX IF NOT EXISTS idx_crm_lead_status ON crm_lead(status);
CREATE INDEX IF NOT EXISTS idx_crm_lead_intent ON crm_lead(intent_level);
CREATE INDEX IF NOT EXISTS idx_crm_lead_store ON crm_lead(store_id);

-- 2. 线索跟进轨迹审计表
CREATE TABLE IF NOT EXISTS crm_follow_up_record (
    id BIGSERIAL PRIMARY KEY,
    lead_id BIGINT NOT NULL,
    operator_name VARCHAR(64) NOT NULL,
    follow_type VARCHAR(32) NOT NULL DEFAULT 'CALL',
    content TEXT NOT NULL,
    prev_status VARCHAR(32),
    next_status VARCHAR(32) NOT NULL,
    created_at TIMESTAMP WITHOUT TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX IF NOT EXISTS idx_crm_follow_lead ON crm_follow_up_record(lead_id);

-- 3. 多渠道线索意向识别与清洗规则库
CREATE TABLE IF NOT EXISTS crm_capture_rule (
    id BIGSERIAL PRIMARY KEY,
    merchant_id BIGINT NOT NULL,
    rule_name VARCHAR(128) NOT NULL,
    channel VARCHAR(32) NOT NULL DEFAULT 'ALL',
    keywords TEXT NOT NULL,
    intent_level VARCHAR(32) NOT NULL DEFAULT 'HIGH',
    auto_tag VARCHAR(64) NOT NULL,
    enabled BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP WITHOUT TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX IF NOT EXISTS idx_crm_rule_merchant ON crm_capture_rule(merchant_id);

-- =============================================================================
-- 初始化基准线索、跟进与捕获规则数据 (Merchant ID = 1)
-- =============================================================================

INSERT INTO crm_capture_rule (merchant_id, rule_name, channel, keywords, intent_level, auto_tag, enabled)
VALUES
(1, '包间与聚餐预约识别', 'ALL', '订位, 预约, 包厢, 包间, 几点有位, 能订吗, 几个人', 'HIGH', '包间预约', TRUE),
(1, '价格与团购特惠咨询', 'ALL', '多少钱, 怎么卖, 团购, 满减, 优惠券, 套餐, 人均', 'HIGH', '价格敏感/团购', TRUE),
(1, '公司团队聚餐大单', 'ALL', '团建, 公司聚餐, 20人, 30人, 菜单定制, 能开发票吗', 'HIGH', '团队大单', TRUE),
(1, '门店位置与停车交通', 'ALL', '在哪, 位置, 怎么走, 万达几楼, 能停车吗, 停车费', 'MEDIUM', '位置与停车', TRUE),
(1, '食材工艺与口味咨询', 'ALL', '辣不辣, 新鲜吗, 是原切吗, 有宝宝椅吗, 解腻', 'MEDIUM', '菜品口味', TRUE);

INSERT INTO crm_lead (merchant_id, store_id, store_name, customer_name, customer_avatar, customer_phone, channel, source_type, source_content, associated_video_id, associated_video_title, intent_level, intent_score, intent_tags, budget, status, assigned_staff, reserved_time, last_follow_up_time, created_at, updated_at)
VALUES
(1, 1, '鹿鸣炭火烤肉 (高新万达旗舰店)', '王女士', 'https://images.unsplash.com/photo-1544005313-94ddf0286df2?w=100&h=100&fit=crop&crop=face', '139****7120', 'DOUYIN', 'COMMENT', '想预订本周六晚上6点 4人包厢，双人套餐能升级吗？', 101, '【炭火五花肉微距爆汁】人均40+吃到撑的宝藏私房烤肉！', 'HIGH', 92, '4人聚餐, 周六晚市, 套餐升级, 询问包厢', '人均 ¥150~¥200', 'NEW', '高新万达-张店长', NULL, NULL, CURRENT_TIMESTAMP - INTERVAL '15 minutes', CURRENT_TIMESTAMP - INTERVAL '15 minutes'),

(1, 1, '鹿鸣炭火烤肉 (高新万达旗舰店)', '李经理 (团建)', 'https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?w=100&h=100&fit=crop&crop=face', '186****9031', 'CHANNELS', 'DM', '公司下周五20人部门聚餐团购，能开发票和定制菜单吗？', 103, '【家庭聚餐首选】纯炭火无烟独立大包厢，带长辈孩子绝不踩雷', 'HIGH', 95, '团队大单, 20人聚餐, 发票需求, 商务宴请', '¥3,000 ~ ¥5,000', 'RESERVED', '高新万达-李主管', CURRENT_TIMESTAMP + INTERVAL '2 days', CURRENT_TIMESTAMP - INTERVAL '2 hours', CURRENT_TIMESTAMP - INTERVAL '3 hours', CURRENT_TIMESTAMP - INTERVAL '2 hours'),

(1, 1, '鹿鸣炭火烤肉 (高新万达旗舰店)', '陈先生', 'https://images.unsplash.com/photo-1500648767791-00dcc994a43e?w=100&h=100&fit=crop&crop=face', '137****5521', 'DOUYIN', 'COMMENT', '两个人周日中午去万达店，满200减40券店里能直接扫码抵扣吗？', 101, '【炭火五花肉微距爆汁】人均40+吃到撑的宝藏私房烤肉！', 'HIGH', 88, '双人约会, 优惠券核销, 周日午市, 询问折扣', '人均 ¥120', 'CONTACTED', '高新万达-张店长', NULL, CURRENT_TIMESTAMP - INTERVAL '40 minutes', CURRENT_TIMESTAMP - INTERVAL '1 hour', CURRENT_TIMESTAMP - INTERVAL '40 minutes'),

(1, 1, '鹿鸣炭火烤肉 (高新万达旗舰店)', '周先生', 'https://images.unsplash.com/photo-1492562080023-ab3db95bfbce?w=100&h=100&fit=crop&crop=face', '158****3391', 'XIAOHONGSHU', 'COMMENT', '请问你们店附近停车怎么收费？商场地下能直接直梯上楼吗？', 102, '【万达隐藏吃法】烤肉店里居然能自制爆浆芝士牛五花饭？', 'MEDIUM', 76, '自驾探店, 停车收费, 直梯指引', '人均 ¥100~¥150', 'CONTACTED', '高新万达-前台客服', NULL, CURRENT_TIMESTAMP - INTERVAL '1 hour', CURRENT_TIMESTAMP - INTERVAL '2 hours', CURRENT_TIMESTAMP - INTERVAL '1 hour'),

(1, 1, '鹿鸣炭火烤肉 (高新万达旗舰店)', '赵小姐', 'https://images.unsplash.com/photo-1534528741775-53994a69daeb?w=100&h=100&fit=crop&crop=face', '180****6642', 'XIAOHONGSHU', 'DM', '在小红书刷到你们家的爆浆芝士五花肉，下午3点非餐点营业吗？不用排队吧？', 102, '【万达隐藏吃法】烤肉店里居然能自制爆浆芝士牛五花饭？', 'MEDIUM', 72, '小红书种草, 下午营业, 免排队', '人均 ¥90', 'NEW', '高新万达-前台客服', NULL, NULL, CURRENT_TIMESTAMP - INTERVAL '4 hours', CURRENT_TIMESTAMP - INTERVAL '4 hours'),

(1, 1, '鹿鸣炭火烤肉 (高新万达旗舰店)', '张总 (老客户)', 'https://images.unsplash.com/photo-1472099645785-5658abf4ff4e?w=100&h=100&fit=crop&crop=face', '138****0019', 'CHANNELS', 'DM', '之前带客户吃过战斧牛排，口感很惊艳。今天中午直接帮我留昨天的8号包厢，老规矩。', 103, '【家庭聚餐首选】纯炭火无烟独立大包厢，带长辈孩子绝不踩雷', 'HIGH', 98, '高端复购, 商务宴请, 专属包厢, 战斧牛排', '¥800 ~ ¥1,200', 'WON', '高新万达-张店长', CURRENT_TIMESTAMP - INTERVAL '1 day', CURRENT_TIMESTAMP - INTERVAL '1 day', CURRENT_TIMESTAMP - INTERVAL '2 days', CURRENT_TIMESTAMP - INTERVAL '1 day');

INSERT INTO crm_follow_up_record (lead_id, operator_name, follow_type, content, prev_status, next_status, created_at)
VALUES
(2, '李主管', 'WECHAT', '通过微信联系李经理，确认下周五20人团建就餐需求，已发送2,888元10人定制菜单两套，预留了2楼大连通包厢。', 'NEW', 'CONTACTED', CURRENT_TIMESTAMP - INTERVAL '2 hours 30 minutes'),
(2, '李主管', 'CALL', '电话确认定金已支付200元，已锁定下周五晚18:30聚餐席位，开票信息已预留。', 'CONTACTED', 'RESERVED', CURRENT_TIMESTAMP - INTERVAL '2 hours'),
(3, '张店长', 'CALL', '电话告知陈先生，视频下方的满200减40优惠券到店直接在美团/抖音APP核销即可，已为其预留靠窗两人景观位。', 'NEW', 'CONTACTED', CURRENT_TIMESTAMP - INTERVAL '40 minutes'),
(4, '前台客服', 'DM_REPLY', '私信告知周先生，高新万达地下B2停车消费满100元可凭小票在前台扫码免费停车2小时，直梯直达4楼408铺。', 'NEW', 'CONTACTED', CURRENT_TIMESTAMP - INTERVAL '1 hour'),
(6, '张店长', 'STORE_VISIT', '张总携4位VIP客户到店就餐，已安排8号VIP炭火包间，赠送自制鲜酿酸梅汁一壶，消费1,068元并开具增值税专用发票。', 'VISITED', 'WON', CURRENT_TIMESTAMP - INTERVAL '1 day');
