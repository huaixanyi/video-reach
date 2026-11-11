-- =========================================================================
-- 07_topic_planning_schema.sql
-- 03. AI 选题策划子系统表结构演进
-- 支持 4 大营销策略分类、商家与单品关联、发布排期日历、以及 768 维语义向量去重
-- =========================================================================

-- 1. 为 ct_topic 补充结构化业务字段
ALTER TABLE ct_topic ADD COLUMN IF NOT EXISTS merchant_id BIGINT;
ALTER TABLE ct_topic ADD COLUMN IF NOT EXISTS store_id BIGINT;
ALTER TABLE ct_topic ADD COLUMN IF NOT EXISTS topic_type VARCHAR(32) DEFAULT 'PRODUCT_SHOWCASE';
ALTER TABLE ct_topic ADD COLUMN IF NOT EXISTS category_tag VARCHAR(64) DEFAULT '爆款种草';
ALTER TABLE ct_topic ADD COLUMN IF NOT EXISTS marketing_goal VARCHAR(128);
ALTER TABLE ct_topic ADD COLUMN IF NOT EXISTS target_platform VARCHAR(64) DEFAULT '抖音';
ALTER TABLE ct_topic ADD COLUMN IF NOT EXISTS associated_product_id BIGINT;
ALTER TABLE ct_topic ADD COLUMN IF NOT EXISTS associated_campaign_id BIGINT;
ALTER TABLE ct_topic ADD COLUMN IF NOT EXISTS scheduled_publish_time TIMESTAMP WITH TIME ZONE;
ALTER TABLE ct_topic ADD COLUMN IF NOT EXISTS script_id BIGINT;
ALTER TABLE ct_topic ADD COLUMN IF NOT EXISTS embedding vector(768);
ALTER TABLE ct_topic ADD COLUMN IF NOT EXISTS updated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP;

-- 2. 索引优化
CREATE INDEX IF NOT EXISTS idx_topic_tenant_mch ON ct_topic(tenant_id, merchant_id);
CREATE INDEX IF NOT EXISTS idx_topic_status ON ct_topic(status);
CREATE INDEX IF NOT EXISTS idx_topic_scheduled ON ct_topic(scheduled_publish_time);
CREATE INDEX IF NOT EXISTS idx_topic_type ON ct_topic(topic_type);

-- 3. HNSW 语义向量索引 (用于选题去重比对，避免生成同质化选题)
CREATE INDEX IF NOT EXISTS idx_topic_vector ON ct_topic 
USING hnsw (embedding vector_cosine_ops) WITH (m = 16, ef_construction = 64);

-- 4. 插入具有代表性的高质量已排期/已采纳选题初始数据 (针对鹿鸣烤肉与星辰教育)
INSERT INTO ct_topic (
    tenant_id, merchant_id, store_id, title, industry, target_audience,
    hook, score, status, topic_type, category_tag, marketing_goal,
    target_platform, associated_product_id, associated_campaign_id,
    scheduled_publish_time, created_at, updated_at
) VALUES 
(
    'tenant_default', 1, 1,
    '【反常识探店】为什么这家烤肉店从不推荐招牌肥牛？只因隐藏吃法更炸裂！',
    'FOOD_BEVERAGE', '同城年轻白领 / 闺蜜周末聚餐',
    '“90%第一次来这家炭火烤肉店的人都点错了！老饕才知道的隐藏神仙吃法是……”',
    96, 'APPROVED', 'PRODUCT_SHOWCASE', '反常识好奇',
    '招牌牛小排新品认知与高客单破冰', '抖音', 1, 1,
    CURRENT_TIMESTAMP + INTERVAL '1 day', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
),
(
    'tenant_default', 1, 1,
    '【穷鬼套餐挑战】万达人均39吃炭火现切烤肉？手把手教你薅老板羊毛！',
    'FOOD_BEVERAGE', '高新万达周边学生 / 年轻打工人',
    '“别再吃外卖快餐了！今天花一份快餐钱，在万达商圈吃顿现切炭火烤肉……”',
    93, 'SCHEDULED', 'CAMPAIGN_PROMO', '性价比诱惑',
    '周末满200减40时效活动引流到店', '小红书', 1, 1,
    CURRENT_TIMESTAMP + INTERVAL '2 day', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
),
(
    'tenant_default', 1, 1,
    '【主厨私房揭秘】每天现熬6小时的秘制蘸料，配方居然全部公开？',
    'FOOD_BEVERAGE', '注重食材品质与家庭聚餐人群',
    '“店长让我把这个视频删了，但我偏要把这个10年慢熬的核心配方告诉大家……”',
    91, 'SCHEDULED', 'STORE_IMMERSION', '主厨信任背书',
    '建立工艺壁垒与品牌长期信任度', '微信视频号', 1, NULL,
    CURRENT_TIMESTAMP + INTERVAL '3 day', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
),
(
    'tenant_default', 2, NULL,
    '【家长必看】孩子天天抱着手机打王者？用这个方法让他3天迷上自主开发！',
    'TEEN_EDUCATION', '7-12岁中小学家兼顾学业与专注力的家长',
    '“很多家长发愁孩子爱玩游戏，但聪明家长早就让孩子从玩游戏变成做游戏了……”',
    95, 'APPROVED', 'PAIN_SOLUTION', '痛点反转',
    '周末免费少儿编程体验课预约线索收集', '抖音', NULL, NULL,
    CURRENT_TIMESTAMP + INTERVAL '1 day', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
);
