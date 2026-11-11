-- ==============================================================================
-- 13_analytics_schema.sql
-- Subsystem 09: 视频数据分析子系统（Analytics Management）
-- 包含基础传播指标采集、获客全链路转化漏斗模型（CPL/ROI）、跨门店多矩阵对比与爆款/低效归因
-- ==============================================================================

-- 1. 视频多平台传播指标表
CREATE TABLE IF NOT EXISTS an_video_metric (
    id VARCHAR(64) PRIMARY KEY,
    tenant_id VARCHAR(64) NOT NULL DEFAULT 'tenant_default',
    merchant_id BIGINT NOT NULL DEFAULT 1,
    store_id BIGINT DEFAULT 1,
    publish_task_id VARCHAR(64),
    project_id VARCHAR(64),
    video_title VARCHAR(256) NOT NULL,
    platform VARCHAR(32) NOT NULL, -- DOUYIN, XIAOHONGSHU, CHANNELS, KUAISHOU
    cover_url VARCHAR(512),
    views_count BIGINT DEFAULT 0,
    likes_count BIGINT DEFAULT 0,
    comments_count BIGINT DEFAULT 0,
    favorites_count BIGINT DEFAULT 0,
    shares_count BIGINT DEFAULT 0,
    five_sec_rate NUMERIC(5, 2) DEFAULT 0.00,
    completion_rate NUMERIC(5, 2) DEFAULT 0.00,
    engagement_rate NUMERIC(5, 2) DEFAULT 0.00,
    retention_curve TEXT, -- JSON array of retention percentages e.g. [100, 88, 72, 65, 54, 46, 42]
    leads_count INT DEFAULT 0,
    attribution_tag VARCHAR(64), -- HIGH_CONVERSION, AVERAGE, LOW_RETENTION
    attribution_reason TEXT,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX IF NOT EXISTS idx_an_metric_tenant_merchant ON an_video_metric(tenant_id, merchant_id);
CREATE INDEX IF NOT EXISTS idx_an_metric_platform ON an_video_metric(platform);
CREATE INDEX IF NOT EXISTS idx_an_metric_views ON an_video_metric(views_count DESC);

-- 2. 获客转化全链路漏斗模型快照表
CREATE TABLE IF NOT EXISTS an_conversion_funnel (
    id VARCHAR(64) PRIMARY KEY,
    tenant_id VARCHAR(64) NOT NULL DEFAULT 'tenant_default',
    merchant_id BIGINT NOT NULL DEFAULT 1,
    stage_code VARCHAR(32) NOT NULL,
    stage_name VARCHAR(64) NOT NULL,
    stage_order INT NOT NULL,
    user_count BIGINT NOT NULL,
    conversion_rate_prev NUMERIC(5, 2) DEFAULT 0.00,
    description VARCHAR(256),
    stat_period VARCHAR(32) DEFAULT 'THIS_MONTH',
    created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX IF NOT EXISTS idx_an_funnel_tenant_order ON an_conversion_funnel(tenant_id, stage_order);

-- 3. 跨门店多矩阵获客效率对比表
CREATE TABLE IF NOT EXISTS an_store_performance (
    id VARCHAR(64) PRIMARY KEY,
    tenant_id VARCHAR(64) NOT NULL DEFAULT 'tenant_default',
    merchant_id BIGINT NOT NULL DEFAULT 1,
    store_id BIGINT NOT NULL,
    store_name VARCHAR(128) NOT NULL,
    views_count BIGINT DEFAULT 0,
    leads_count INT DEFAULT 0,
    store_visits_count INT DEFAULT 0,
    cpl NUMERIC(8, 2) DEFAULT 0.00,
    gmv NUMERIC(12, 2) DEFAULT 0.00,
    roi NUMERIC(6, 2) DEFAULT 0.00,
    rank_order INT DEFAULT 1,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX IF NOT EXISTS idx_an_store_tenant_rank ON an_store_performance(tenant_id, rank_order);

-- 4. 预置真实基准视频传播指标数据
INSERT INTO an_video_metric (
    id, tenant_id, merchant_id, store_id, publish_task_id, project_id, video_title, platform, cover_url,
    views_count, likes_count, comments_count, favorites_count, shares_count, five_sec_rate, completion_rate, engagement_rate,
    retention_curve, leads_count, attribution_tag, attribution_reason
) VALUES
('METRIC-001', 'tenant_default', 1, 1, 'PUB-20261105-001', 'PROJ-20261105-001',
 '【反常识探店】为什么这家炭火烤肉店从不推荐招牌肥牛？老饕吃法全公开',
 'DOUYIN', 'https://images.unsplash.com/photo-1544025162-d76694265947?w=800&auto=format&fit=crop&q=80',
 142800, 10240, 1890, 4320, 2150, 74.20, 48.60, 13.02,
 '[100, 92, 84, 76, 68, 58, 48]', 680, 'HIGH_CONVERSION', '黄金3秒反常识Hook激发极高好奇心，6小时秘制蘸料配方建立专业信任，左下角满减券引导明确，完播与留资极佳'),

('METRIC-002', 'tenant_default', 1, 1, 'PUB-20261105-002', 'PROJ-20261105-002',
 '【穷鬼套餐挑战】人均39在万达吃到撑？主厨亲传3步薅老板羊毛攻略',
 'XIAOHONGSHU', 'https://images.unsplash.com/photo-1555939594-58d7cb561ad1?w=800&auto=format&fit=crop&q=80',
 86400, 5820, 980, 2650, 1240, 68.50, 41.20, 12.37,
 '[100, 88, 78, 69, 59, 49, 41]', 420, 'HIGH_CONVERSION', '强烈的价格反差与穷鬼套餐痛点契合年轻白领心态，两人同行单人不到40极易产生小红书笔记收藏转发'),

('METRIC-003', 'tenant_default', 1, 1, 'PUB-20261105-003', 'PROJ-20261105-003',
 '【主厨私房揭秘】每天现熬6小时秘制蘸料配方全部公开，拌鞋底都香！',
 'CHANNELS', 'https://images.unsplash.com/photo-1504674900247-0877df9cc836?w=800&auto=format&fit=crop&q=80',
 42600, 2350, 460, 810, 680, 61.20, 36.40, 10.10,
 '[100, 81, 70, 60, 51, 42, 36]', 160, 'AVERAGE', '老食客私域信任度高，但后半段配方语速略平缓，缺少直接领取到店卡券的强呼吁Action，转化稍显平稳'),

('METRIC-004', 'tenant_default', 1, 1, NULL, 'PROJ-20261104-004',
 '【探店打卡】万达这家烤肉店环境挺好的，推荐大家来尝尝',
 'KUAISHOU', 'https://images.unsplash.com/photo-1544025162-d76694265947?w=800&auto=format&fit=crop&q=80',
 14600, 510, 90, 70, 50, 42.10, 18.50, 4.93,
 '[100, 62, 45, 34, 26, 21, 18]', 20, 'LOW_RETENTION', '前3秒镜头为无重点的环境平移，缺乏Hook诱饵，台词平淡如白开水，无具体特惠活动，流失率极高')
ON CONFLICT (id) DO UPDATE SET
    views_count = EXCLUDED.views_count,
    likes_count = EXCLUDED.likes_count,
    leads_count = EXCLUDED.leads_count;

-- 5. 预置获客全链路转化漏斗六阶段数据
INSERT INTO an_conversion_funnel (id, tenant_id, merchant_id, stage_code, stage_name, stage_order, user_count, conversion_rate_prev, description, stat_period)
VALUES
('FUNNEL-01', 'tenant_default', 1, 'EXPOSURE', '全矩阵短视频公域曝光', 1, 286400, 100.00, '抖音/小红书/视频号/快手总播放展示次数', 'THIS_MONTH'),
('FUNNEL-02', 'tenant_default', 1, 'PROFILE_VISIT', '商户主页与同城POI点击', 2, 48600, 16.97, '点击视频定位、进入商家主页查看菜单与详情', 'THIS_MONTH'),
('FUNNEL-03', 'tenant_default', 1, 'INQUIRY', '私信/评论/电话咨询线索', 3, 6820, 14.03, '通过私信、电话、评论留资预约咨询', 'THIS_MONTH'),
('FUNNEL-04', 'tenant_default', 1, 'COUPON_CLAIM', '特惠团购卡券在线领取', 4, 3240, 47.51, '领取满200减40特惠券及工作日双人专享券', 'THIS_MONTH'),
('FUNNEL-05', 'tenant_default', 1, 'STORE_VISIT', '线下核销到店就餐', 5, 1890, 58.33, '顾客持卡券到店就餐并完成核销', 'THIS_MONTH'),
('FUNNEL-06', 'tenant_default', 1, 'FINAL_TRANSACTION', '完成就餐成交与复购沉淀', 6, 1650, 87.30, '完成就餐结账消费，沉淀为门店私域会员', 'THIS_MONTH')
ON CONFLICT (id) DO UPDATE SET
    user_count = EXCLUDED.user_count,
    conversion_rate_prev = EXCLUDED.conversion_rate_prev;

-- 6. 预置跨门店获客效率对比数据
INSERT INTO an_store_performance (id, tenant_id, merchant_id, store_id, store_name, views_count, leads_count, store_visits_count, cpl, gmv, roi, rank_order)
VALUES
('STORE-PERF-01', 'tenant_default', 1, 1, '鹿鸣炭火烤肉 (高新万达旗舰店)', 142800, 820, 980, 16.50, 148500.00, 5.20, 1),
('STORE-PERF-02', 'tenant_default', 1, 2, '鹿鸣炭火烤肉 (大悦城店)', 98200, 510, 580, 18.80, 89400.00, 4.60, 2),
('STORE-PERF-03', 'tenant_default', 1, 3, '鹿鸣炭火烤肉 (经开印象城店)', 45400, 280, 330, 21.20, 50500.00, 4.10, 3)
ON CONFLICT (id) DO UPDATE SET
    views_count = EXCLUDED.views_count,
    leads_count = EXCLUDED.leads_count,
    gmv = EXCLUDED.gmv,
    roi = EXCLUDED.roi;
