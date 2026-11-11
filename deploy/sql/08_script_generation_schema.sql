-- =========================================================================
-- 08_script_generation_schema.sql
-- 04. AI 脚本生成子系统表结构演进
-- 支持商业级短视频 3 镜头结构规范、A/B 多版本管理、防价格幻觉与违规词护栏
-- =========================================================================

-- 1. 扩充 ct_script 脚本主表
ALTER TABLE ct_script ADD COLUMN IF NOT EXISTS merchant_id BIGINT;
ALTER TABLE ct_script ADD COLUMN IF NOT EXISTS store_id BIGINT;
ALTER TABLE ct_script ADD COLUMN IF NOT EXISTS version VARCHAR(32) DEFAULT 'A';
ALTER TABLE ct_script ADD COLUMN IF NOT EXISTS version_name VARCHAR(64) DEFAULT 'A版 · 痛点好奇转化';
ALTER TABLE ct_script ADD COLUMN IF NOT EXISTS target_platform VARCHAR(64) DEFAULT '抖音';
ALTER TABLE ct_script ADD COLUMN IF NOT EXISTS hook_text TEXT;
ALTER TABLE ct_script ADD COLUMN IF NOT EXISTS body_text TEXT;
ALTER TABLE ct_script ADD COLUMN IF NOT EXISTS cta_text TEXT;
ALTER TABLE ct_script ADD COLUMN IF NOT EXISTS bgm_suggestion VARCHAR(128) DEFAULT '轻快同城探店节奏感卡点音乐';
ALTER TABLE ct_script ADD COLUMN IF NOT EXISTS aspect_ratio VARCHAR(16) DEFAULT '9:16';
ALTER TABLE ct_script ADD COLUMN IF NOT EXISTS status VARCHAR(32) DEFAULT 'DRAFT';
ALTER TABLE ct_script ADD COLUMN IF NOT EXISTS fact_checked BOOLEAN DEFAULT TRUE;
ALTER TABLE ct_script ADD COLUMN IF NOT EXISTS violating_words TEXT;
ALTER TABLE ct_script ADD COLUMN IF NOT EXISTS updated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP;

-- 2. 扩充 ct_script_scene 分镜头表
ALTER TABLE ct_script_scene ADD COLUMN IF NOT EXISTS scene_title VARCHAR(64);
ALTER TABLE ct_script_scene ADD COLUMN IF NOT EXISTS camera_movement VARCHAR(64) DEFAULT '快速推镜';
ALTER TABLE ct_script_scene ADD COLUMN IF NOT EXISTS transition VARCHAR(64) DEFAULT '硬切';

-- 3. 索引优化
CREATE INDEX IF NOT EXISTS idx_script_tenant_mch ON ct_script(tenant_id, merchant_id);
CREATE INDEX IF NOT EXISTS idx_script_topic ON ct_script(topic_id);
CREATE INDEX IF NOT EXISTS idx_script_status ON ct_script(status);
CREATE INDEX IF NOT EXISTS idx_scene_script_idx ON ct_script_scene(script_id, scene_index);

-- 4. 插入鹿鸣炭火烤肉的经典 A/B 双版本结构化分镜基准数据 (Topic ID = 1)
-- 插入 A 版脚本
INSERT INTO ct_script (
    id, tenant_id, topic_id, merchant_id, store_id, title, duration, version, version_name,
    target_platform, hook_text, body_text, cta_text, bgm_suggestion, aspect_ratio,
    status, fact_checked, violating_words, created_at, updated_at
) VALUES (
    1, 'tenant_default', 1, 1, 1,
    '【反常识探店】为什么这家烤肉店从不推荐招牌肥牛？只因隐藏吃法更炸裂！',
    28, 'A', 'A版 · 痛点好奇探店转化 (28秒 3镜头)',
    '抖音',
    '90%第一次来鹿鸣炭火烤肉的人都点错了！老饕才知道的爆款神仙吃法是……',
    '招牌现切雪花牛小排直接炭火大火快烤8秒，蘸上大厨每天现熬6小时的秘制果香蘸料，肉香四溢！',
    '现在高新万达旗舰店专享特惠只要¥49.90，更有满200减40限时代金券，点击左下角一键预约包厢！',
    '动感同城探店BGM卡点快节奏', '9:16', 'APPROVED', TRUE, '[]',
    CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
) ON CONFLICT (id) DO UPDATE SET
    title = EXCLUDED.title,
    version_name = EXCLUDED.version_name,
    hook_text = EXCLUDED.hook_text,
    status = EXCLUDED.status;

-- 插入 A 版 3 个镜头
DELETE FROM ct_script_scene WHERE script_id = 1;
INSERT INTO ct_script_scene (
    script_id, scene_index, scene_title, duration, shot, visual, voiceover, subtitle, camera_movement, transition
) VALUES 
(
    1, 1, '镜头1 (0-3s): 黄金3秒痛点Hook', 3, '微距特写 (Extreme Close-Up)',
    '炭火红光映照，夹起厚切大理石纹路雪花牛小排悬停在烤网正上方，油花滴落炭火激起滋滋火光与白烟。',
    '“90%第一次来鹿鸣炭火烤肉的人都点错了！老饕才知道的隐藏神仙吃法是……”',
    '“90%来这家店的人都点错了！”', '快速向前推进', '硬切'
),
(
    1, 2, '镜头2 (4-18s): 核心招牌产品与价格证明', 15, '中景运镜 (Medium Shot)',
    '肉片贴网滋滋作响8秒迅速翻面，肉汁封锁微焦黄。主厨刀工现切厚片，随后肉片饱蘸金黄油润的独家熬制蘸料。特写镜头打出价格标签：原价¥68，万达门店专享价¥49.90。',
    '“千万别只点常规肥牛！一定要点这份主厨现切牛小排，炭火大火烤8秒，裹上每天现熬6小时的秘制蘸料，一口下去满嘴爆汁！原价68，现在万达店专享才49块9！”',
    '【现切鲜牛小排 · 门店专享价¥49.90 (立省27%)】', '环绕微距摇摄', '闪白转场'
),
(
    1, 3, '镜头3 (19-28s): 门店商圈指引与限时核销', 10, '第一视角探店 (POV)',
    '镜头切至高新万达广场4楼402铺位明亮门头，店内宾客满座炭火气十足。画面右下方动态浮现满200减40优惠券与一键导航到店指引。',
    '“就在高新万达4楼！本周末更有限时满200减40特惠代金券，带上朋友来大口吃肉吧，点击下方一键领券到店核销！”',
    '【高新万达4楼402 · 满200减40限时抢】', '向门头环视拉远', '淡出'
);

-- 插入 B 版脚本 (老饕私房品质工艺揭秘版)
INSERT INTO ct_script (
    id, tenant_id, topic_id, merchant_id, store_id, title, duration, version, version_name,
    target_platform, hook_text, body_text, cta_text, bgm_suggestion, aspect_ratio,
    status, fact_checked, violating_words, created_at, updated_at
) VALUES (
    2, 'tenant_default', 1, 1, 1,
    '【主厨私房揭秘】为什么这家烤肉店从不推荐招牌肥牛？只因隐藏吃法更炸裂！',
    30, 'B', 'B版 · 老饕私房品质揭秘 (30秒 3镜头)',
    '小红书',
    '店长让我把这个视频删了，但我偏要把这个10年慢熬的核心配方告诉大家！',
    '精选排酸鲜牛肉大理石雪花，绝非拼接合成肉！炭火纯果木炭烤制，外焦里嫩。',
    '高新万达旗舰店停车免费，周末聚餐免排队通道已开启，戳左下角即刻预约。',
    '沉浸式主厨手作国风轻音', '9:16', 'APPROVED', TRUE, '[]',
    CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
) ON CONFLICT (id) DO UPDATE SET
    title = EXCLUDED.title,
    version_name = EXCLUDED.version_name,
    hook_text = EXCLUDED.hook_text,
    status = EXCLUDED.status;

-- 插入 B 版 3 个镜头
DELETE FROM ct_script_scene WHERE script_id = 2;
INSERT INTO ct_script_scene (
    script_id, scene_index, scene_title, duration, shot, visual, voiceover, subtitle, camera_movement, transition
) VALUES 
(
    2, 1, '镜头1 (0-3s): 认知反差Hook', 3, '大特写 (Extreme Close-Up)',
    '主厨手持刀具现切鲜牛肉，镜头对准肉质天然肌理。主厨抬头对着镜头比出嘘的手势。',
    '“店长让我把这个视频删了，但我偏要把这家店藏了10年的核心秘密告诉大家……”',
    '“老饕私房吃法！店长看了都得急！”', '缓慢聚焦', '硬切'
),
(
    2, 2, '镜头2 (4-20s): 工艺品质与信任背书', 16, '主厨第一视角 (POV)',
    '大锅文火慢熬骨汤与果香底料6小时实拍气泡翻滚。炭火火盆选用纯苹果木炭红通通。肉片上烤架即刻卷曲爆香。展示食品安全与资质证明。',
    '“很多人以为烤肉都差不多，但真正的老饕认准两点：第一是纯苹果木炭，第二是每天必须现熬6小时的底料！无任何科技添加，原汁原味鲜肉现切，一口就能尝出差距！”',
    '【纯果木炭火 · 每天现熬6小时秘制底料】', '手持平移俯拍', '平滑推焦'
),
(
    2, 3, '镜头3 (21-30s): 聚餐免排队预订CTA', 11, '全景空间 (Wide Shot)',
    '餐厅温馨私密的卡座与包厢全景，服务员热情迎宾。屏幕浮现订座指引与专属停车礼遇。',
    '“包厢环境安静私密，特别适合朋友小聚或家庭聚餐。现在提前线上预约即可锁定包厢，点击左下角一键预约还能享专属特惠！”',
    '【包厢环境私密 · 提前预约免排队】', '后退拉远全景', '黑场淡出'
);

-- 5. 同步序列号防自增冲突
SELECT setval('ct_script_id_seq', (SELECT COALESCE(MAX(id), 1) FROM ct_script));
SELECT setval('ct_script_scene_id_seq', (SELECT COALESCE(MAX(id), 1) FROM ct_script_scene));

