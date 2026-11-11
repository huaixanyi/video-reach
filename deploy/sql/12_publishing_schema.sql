-- ==============================================================================
-- 12_publishing_schema.sql
-- Subsystem 08: 视频发布管理子系统（Publishing Management）
-- 支持矩阵社交账号授权管理、错峰智能排期、双轨发布（人工扫码辅助 + API自动推流）、状态跟踪与异常预警
-- ==============================================================================

-- 1. 矩阵社交平台账号授权与管理表
CREATE TABLE IF NOT EXISTS pub_publish_account (
    id VARCHAR(64) PRIMARY KEY,
    tenant_id VARCHAR(64) NOT NULL DEFAULT 'tenant_default',
    merchant_id BIGINT NOT NULL DEFAULT 1,
    platform VARCHAR(32) NOT NULL, -- DOUYIN, XIAOHONGSHU, CHANNELS, KUAISHOU, TIKTOK
    account_name VARCHAR(128) NOT NULL,
    account_uid VARCHAR(128),
    account_avatar VARCHAR(512),
    auth_status VARCHAR(32) NOT NULL DEFAULT 'AUTHORIZED', -- AUTHORIZED, EXPIRED, UNAUTHORIZED
    token_expire_at TIMESTAMP WITH TIME ZONE,
    fans_count BIGINT DEFAULT 0,
    total_publish_count INT DEFAULT 0,
    health_score INT DEFAULT 98,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX IF NOT EXISTS idx_pub_account_tenant_merchant ON pub_publish_account(tenant_id, merchant_id);
CREATE INDEX IF NOT EXISTS idx_pub_account_platform ON pub_publish_account(platform);

-- 2. 视频发布排期与任务调度表
CREATE TABLE IF NOT EXISTS pub_publish_task (
    id VARCHAR(64) PRIMARY KEY,
    tenant_id VARCHAR(64) NOT NULL DEFAULT 'tenant_default',
    merchant_id BIGINT NOT NULL DEFAULT 1,
    store_id BIGINT DEFAULT 1,
    project_id VARCHAR(64),
    review_order_id VARCHAR(64),
    video_title VARCHAR(256) NOT NULL,
    video_url VARCHAR(512) NOT NULL,
    cover_url VARCHAR(512),
    duration NUMERIC(6, 2) DEFAULT 0.00,
    copywriting TEXT,
    topics_tags TEXT, -- ["#同城探店", "#万达美食", "#炭火烤肉"]
    location_poi VARCHAR(128),
    platform VARCHAR(32) NOT NULL, -- DOUYIN, XIAOHONGSHU, CHANNELS, KUAISHOU, TIKTOK
    publish_account_id VARCHAR(64) REFERENCES pub_publish_account(id) ON DELETE SET NULL,
    publish_mode VARCHAR(32) NOT NULL DEFAULT 'MANUAL_ASSIST', -- MANUAL_ASSIST (扫码辅助), AUTO_API (接口自动化)
    scheduled_at TIMESTAMP WITH TIME ZONE NOT NULL,
    publish_status VARCHAR(32) NOT NULL DEFAULT 'SCHEDULED', -- SCHEDULED, PUBLISHING, PUBLISHED, PLATFORM_REVIEWING, FAILED
    platform_post_id VARCHAR(128),
    platform_post_url VARCHAR(512),
    published_at TIMESTAMP WITH TIME ZONE,
    fail_reason TEXT,
    retry_count INT DEFAULT 0,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX IF NOT EXISTS idx_pub_task_tenant_status ON pub_publish_task(tenant_id, publish_status);
CREATE INDEX IF NOT EXISTS idx_pub_task_scheduled_at ON pub_publish_task(scheduled_at);
CREATE INDEX IF NOT EXISTS idx_pub_task_platform ON pub_publish_task(platform);

-- 3. 视频发布流转与回执审计日志表
CREATE TABLE IF NOT EXISTS pub_publish_log (
    id BIGSERIAL PRIMARY KEY,
    publish_task_id VARCHAR(64) NOT NULL,
    operator_id VARCHAR(64),
    operator_name VARCHAR(128),
    action VARCHAR(64) NOT NULL, -- SCHEDULED, MANUAL_DISPATCH, API_DISPATCH, SUCCESS_CALLBACK, FAILED_CALLBACK, RETRY
    remark TEXT,
    payload TEXT,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX IF NOT EXISTS idx_pub_log_task_id ON pub_publish_log(publish_task_id);

-- 4. 预置基础矩阵社交账号（抖音、小红书、微信视频号、快手）
INSERT INTO pub_publish_account (id, tenant_id, merchant_id, platform, account_name, account_uid, account_avatar, auth_status, token_expire_at, fans_count, total_publish_count, health_score)
VALUES
('ACC-DOUYIN-01', 'tenant_default', 1, 'DOUYIN', '鹿鸣炭火烤肉·同城官方号', 'DY_LUMING_8891', 'https://images.unsplash.com/photo-1544025162-d76694265947?w=120', 'AUTHORIZED', CURRENT_TIMESTAMP + INTERVAL '90 day', 158200, 48, 99),
('ACC-XHS-01', 'tenant_default', 1, 'XIAOHONGSHU', '鹿鸣烤肉的日常 (探店主厨)', 'XHS_LUMING_CHEF', 'https://images.unsplash.com/photo-1555939594-58d7cb561ad1?w=120', 'AUTHORIZED', CURRENT_TIMESTAMP + INTERVAL '60 day', 64300, 32, 97),
('ACC-CHANNELS-01', 'tenant_default', 1, 'CHANNELS', '鹿鸣万达旗舰店视频号', 'WX_CHANNELS_LUMING', 'https://images.unsplash.com/photo-1504674900247-0877df9cc836?w=120', 'AUTHORIZED', CURRENT_TIMESTAMP + INTERVAL '120 day', 42100, 26, 98),
('ACC-KUAISHOU-01', 'tenant_default', 1, 'KUAISHOU', '鹿鸣炭火烤肉老铁福利号', 'KS_LUMING_BENEFIT', 'https://images.unsplash.com/photo-1544025162-d76694265947?w=120', 'AUTHORIZED', CURRENT_TIMESTAMP + INTERVAL '45 day', 31500, 19, 95)
ON CONFLICT (id) DO UPDATE SET
    account_name = EXCLUDED.account_name,
    fans_count = EXCLUDED.fans_count,
    auth_status = EXCLUDED.auth_status;

-- 5. 预置发布排期任务基准数据
INSERT INTO pub_publish_task (id, tenant_id, merchant_id, store_id, project_id, review_order_id, video_title, video_url, cover_url, duration, copywriting, topics_tags, location_poi, platform, publish_account_id, publish_mode, scheduled_at, publish_status, platform_post_id, platform_post_url, published_at)
VALUES
('PUB-20261105-001', 'tenant_default', 1, 1, 'PROJ-20261105-001', 'REV-20261105-001',
 '【反常识探店】为什么这家炭火烤肉店从不推荐招牌肥牛？老饕吃法全公开',
 'https://images.unsplash.com/photo-1544025162-d76694265947?w=1080',
 'https://images.unsplash.com/photo-1544025162-d76694265947?w=800&auto=format&fit=crop&q=80',
 28.5,
 '90%来万达炭火烤肉的人都点错了！老饕才知道的隐藏神仙吃法是蘸现熬6小时的秘制果香蘸料！点击左下角领满200减40优惠券，周末快带闺蜜来打卡！',
 '["#同城探店", "#万达美食", "#炭火烤肉", "#周末去哪儿吃"]'::jsonb,
 '鹿鸣炭火烤肉(高新万达旗舰店)',
 'DOUYIN', 'ACC-DOUYIN-01', 'AUTO_API',
 CURRENT_TIMESTAMP - INTERVAL '3 hour', 'PUBLISHED', 'DY_ITEM_7894120938', 'https://www.douyin.com/video/7894120938', CURRENT_TIMESTAMP - INTERVAL '3 hour'),

('PUB-20261105-002', 'tenant_default', 1, 1, 'PROJ-20261105-002', 'REV-20261105-002',
 '【穷鬼套餐挑战】人均39在万达吃到撑？主厨亲传3步薅老板羊毛攻略',
 'https://images.unsplash.com/photo-1555939594-58d7cb561ad1?w=1080',
 'https://images.unsplash.com/photo-1555939594-58d7cb561ad1?w=800&auto=format&fit=crop&q=80',
 24.0,
 '别再吃外卖了！今天花一份快餐钱，在万达吃顿现切炭火烤肉！两人同行单人不到40，主厨秘方教你薅老板羊毛！',
 '["#万达穷鬼套餐", "#炭火烤肉", "#打工人聚餐", "#高性价比美食"]'::jsonb,
 '鹿鸣炭火烤肉(高新万达旗舰店)',
 'XIAOHONGSHU', 'ACC-XHS-01', 'MANUAL_ASSIST',
 CURRENT_TIMESTAMP + INTERVAL '2 hour', 'SCHEDULED', NULL, NULL, NULL),

('PUB-20261105-003', 'tenant_default', 1, 1, 'PROJ-20261105-003', 'REV-20261105-003',
 '【主厨私房揭秘】每天现熬6小时秘制蘸料配方全部公开，拌鞋底都香！',
 'https://images.unsplash.com/photo-1504674900247-0877df9cc836?w=1080',
 'https://images.unsplash.com/photo-1504674900247-0877df9cc836?w=800&auto=format&fit=crop&q=80',
 31.2,
 '老板让我把这个视频删了，但我偏要把核心配方告诉大家！每天清晨六点文火现熬6小时，独家秘制果香蘸料，拌什么都好吃！',
 '["#主厨秘方", "#秘制烤肉蘸料", "#独家配方", "#美食教程"]'::jsonb,
 '鹿鸣炭火烤肉(高新万达旗舰店)',
 'CHANNELS', 'ACC-CHANNELS-01', 'AUTO_API',
 CURRENT_TIMESTAMP + INTERVAL '6 hour', 'SCHEDULED', NULL, NULL, NULL)
ON CONFLICT (id) DO UPDATE SET
    publish_status = EXCLUDED.publish_status,
    scheduled_at = EXCLUDED.scheduled_at;

-- 6. 预置发布流水日志
INSERT INTO pub_publish_log (publish_task_id, operator_id, operator_name, action, remark, payload)
VALUES
('PUB-20261105-001', 'SYS_SCHEDULER', '自动排期调度器', 'SCHEDULED', '根据同城餐饮活跃峰值，设定定时发布于午高峰 11:45', '{"trigger": "SMART_PEAK"}'::jsonb),
('PUB-20261105-001', 'SYS_PUBLISHER', '抖音官方接口推流引擎', 'API_DISPATCH', '通过抖音开放平台发布 API 推送视频成片及同城挂载 POI 成功', '{"platformItemId": "DY_ITEM_7894120938"}'::jsonb),
('PUB-20261105-001', 'SYS_CALLBACK', '平台回执监听器', 'SUCCESS_CALLBACK', '收到抖音服务端发布成功回执，视频已正常进入公域流量池', '{"status": "SUCCESS"}'::jsonb),
('PUB-20261105-002', 'USR-OPERATOR-01', '张运营主管', 'SCHEDULED', '创建小红书人工辅助扫码发布任务，预约下午 17:30 晚高峰发布', '{"mode": "MANUAL_ASSIST"}'::jsonb);
