-- =========================================================================
-- 09_media_asset_schema.sql
-- 05. 素材管理子系统 (Media Asset Management) 表结构演进与向量化索引
-- 支持 MinIO 多租户对象存储、FFmpeg 视频元数据与抽帧切片、版权合规档案、语义匹配召回
-- =========================================================================

-- 1. 扩充 md_media_asset 素材主表
ALTER TABLE md_media_asset ADD COLUMN IF NOT EXISTS merchant_id BIGINT DEFAULT 1;
ALTER TABLE md_media_asset ADD COLUMN IF NOT EXISTS store_id BIGINT DEFAULT 1;
ALTER TABLE md_media_asset ADD COLUMN IF NOT EXISTS storage_path VARCHAR(512);
ALTER TABLE md_media_asset ADD COLUMN IF NOT EXISTS width INT DEFAULT 1080;
ALTER TABLE md_media_asset ADD COLUMN IF NOT EXISTS height INT DEFAULT 1920;
ALTER TABLE md_media_asset ADD COLUMN IF NOT EXISTS fps NUMERIC(5,2) DEFAULT 30.00;
ALTER TABLE md_media_asset ADD COLUMN IF NOT EXISTS codec VARCHAR(32) DEFAULT 'h264';
ALTER TABLE md_media_asset ADD COLUMN IF NOT EXISTS bitrate BIGINT DEFAULT 8500000;
ALTER TABLE md_media_asset ADD COLUMN IF NOT EXISTS aspect_ratio VARCHAR(16) DEFAULT '9:16';
ALTER TABLE md_media_asset ADD COLUMN IF NOT EXISTS thumbnail_url VARCHAR(512);
ALTER TABLE md_media_asset ADD COLUMN IF NOT EXISTS primary_category VARCHAR(64) DEFAULT '招牌产品特写';
ALTER TABLE md_media_asset ADD COLUMN IF NOT EXISTS copyright_status VARCHAR(32) DEFAULT 'COMMERCIAL_AUTHORIZED';
ALTER TABLE md_media_asset ADD COLUMN IF NOT EXISTS license_expire_date DATE DEFAULT '2028-12-31';
ALTER TABLE md_media_asset ADD COLUMN IF NOT EXISTS portrait_authorized BOOLEAN DEFAULT TRUE;
ALTER TABLE md_media_asset ADD COLUMN IF NOT EXISTS music_commercial_licensed BOOLEAN DEFAULT TRUE;
ALTER TABLE md_media_asset ADD COLUMN IF NOT EXISTS embedding vector(768);
ALTER TABLE md_media_asset ADD COLUMN IF NOT EXISTS updated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP;

-- 2. 创建 md_media_slice 视频智能抽帧场景切片表 (Scene Detection)
CREATE TABLE IF NOT EXISTS md_media_slice (
    id BIGSERIAL PRIMARY KEY,
    media_id VARCHAR(64) NOT NULL REFERENCES md_media_asset(id) ON DELETE CASCADE,
    slice_index INT NOT NULL,
    start_time NUMERIC(6,2) NOT NULL,
    end_time NUMERIC(6,2) NOT NULL,
    duration NUMERIC(6,2) NOT NULL,
    keyframe_url VARCHAR(512),
    scene_label VARCHAR(64),
    shot_type VARCHAR(64),
    description TEXT,
    embedding vector(768),
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- 3. 创建索引与 pgvector 向量索引
CREATE INDEX IF NOT EXISTS idx_media_tenant_mch ON md_media_asset(tenant_id, merchant_id);
CREATE INDEX IF NOT EXISTS idx_media_type ON md_media_asset(file_type);
CREATE INDEX IF NOT EXISTS idx_media_category ON md_media_asset(primary_category);
CREATE INDEX IF NOT EXISTS idx_media_embedding ON md_media_asset USING hnsw (embedding vector_cosine_ops);

CREATE INDEX IF NOT EXISTS idx_slice_media ON md_media_slice(media_id, slice_index);
CREATE INDEX IF NOT EXISTS idx_slice_embedding ON md_media_slice USING hnsw (embedding vector_cosine_ops);

-- 4. 插入 10 套基准商业级短视频实拍素材（鹿鸣炭火烤肉 · 高新万达旗舰店）
DELETE FROM md_media_slice;
DELETE FROM md_media_asset;

INSERT INTO md_media_asset (
    id, tenant_id, merchant_id, store_id, file_name, file_url, storage_path,
    file_type, file_size, duration, width, height, fps, codec, bitrate, aspect_ratio,
    thumbnail_url, primary_category, tags, copyright_status, license_expire_date,
    portrait_authorized, music_commercial_licensed, embedding, created_at, updated_at
) VALUES
(
    'MEDIA-001', 'tenant_default', 1, 1,
    '招牌现切雪花牛小排·炭火大火炙烤油花滋滋爆汁特写.mp4',
    'http://localhost:9000/videoreach/tenant_default/merchant/1/media/MEDIA-001.mp4',
    'tenant/tenant_default/merchant/1/media/202611/MEDIA-001.mp4',
    'VIDEO', 24500000, 12, 1080, 1920, 60.00, 'h264', 8500000, '9:16',
    'https://images.unsplash.com/photo-1544025162-d76694265947?w=800&auto=format&fit=crop&q=80',
    '招牌产品特写',
    '["炭火炙烤", "牛小排", "微距", "爆汁", "大理石雪花", "老饕招牌"]'::jsonb,
    'COMMERCIAL_AUTHORIZED', '2028-12-31', TRUE, TRUE,
    ('[' || array_to_string(array(SELECT (sin(i * 0.11)::numeric(6,4)) FROM generate_series(1, 768) i), ',') || ']')::vector,
    CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
),
(
    'MEDIA-002', 'tenant_default', 1, 1,
    '现切安格斯牛五花·大火快烤8秒微焦黄锁汁翻面实拍.mp4',
    'http://localhost:9000/videoreach/tenant_default/merchant/1/media/MEDIA-002.mp4',
    'tenant/tenant_default/merchant/1/media/202611/MEDIA-002.mp4',
    'VIDEO', 31200000, 15, 1080, 1920, 60.00, 'h264', 8600000, '9:16',
    'https://images.unsplash.com/photo-1555939594-58d7cb561ad1?w=800&auto=format&fit=crop&q=80',
    '招牌产品特写',
    '["现切牛五花", "烤8秒", "肉汁翻面", "原切品质", "万达专享价49.90"]'::jsonb,
    'ORIGINAL_OWNED', '2028-12-31', TRUE, TRUE,
    ('[' || array_to_string(array(SELECT (cos(i * 0.12)::numeric(6,4)) FROM generate_series(1, 768) i), ',') || ']')::vector,
    CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
),
(
    'MEDIA-003', 'tenant_default', 1, 1,
    '主厨独家秘制果香蘸料·大锅文火现熬6小时热气腾腾实拍.mp4',
    'http://localhost:9000/videoreach/tenant_default/merchant/1/media/MEDIA-003.mp4',
    'tenant/tenant_default/merchant/1/media/202611/MEDIA-003.mp4',
    'VIDEO', 38000000, 18, 1080, 1920, 60.00, 'h264', 8400000, '9:16',
    'https://images.unsplash.com/photo-1504674900247-0877df9cc836?w=800&auto=format&fit=crop&q=80',
    '后厨手工制作',
    '["主厨秘方", "果香蘸料", "手工现熬", "慢熬6小时", "无科技添加"]'::jsonb,
    'COMMERCIAL_AUTHORIZED', '2028-12-31', TRUE, TRUE,
    ('[' || array_to_string(array(SELECT (sin(i * 0.13 + 0.2)::numeric(6,4)) FROM generate_series(1, 768) i), ',') || ']')::vector,
    CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
),
(
    'MEDIA-004', 'tenant_default', 1, 1,
    '精选排酸冷鲜纯牛肉·主厨刀工手起刀落原切展示.mp4',
    'http://localhost:9000/videoreach/tenant_default/merchant/1/media/MEDIA-004.mp4',
    'tenant/tenant_default/merchant/1/media/202611/MEDIA-004.mp4',
    'VIDEO', 28500000, 14, 1080, 1920, 60.00, 'h264', 8500000, '9:16',
    'https://images.unsplash.com/photo-1558030006-450675393462?w=800&auto=format&fit=crop&q=80',
    '后厨手工制作',
    '["原切非拼接", "排酸鲜肉", "主厨刀工", "纯牛肉", "食材溯源"]'::jsonb,
    'ORIGINAL_OWNED', '2028-12-31', TRUE, TRUE,
    ('[' || array_to_string(array(SELECT (cos(i * 0.14 + 0.1)::numeric(6,4)) FROM generate_series(1, 768) i), ',') || ']')::vector,
    CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
),
(
    'MEDIA-005', 'tenant_default', 1, 1,
    '高新万达广场4楼402铺位·明亮门头炭火香气四溢全景.mp4',
    'http://localhost:9000/videoreach/tenant_default/merchant/1/media/MEDIA-005.mp4',
    'tenant/tenant_default/merchant/1/media/202611/MEDIA-005.mp4',
    'VIDEO', 21000000, 10, 1080, 1920, 60.00, 'h264', 8500000, '9:16',
    'https://images.unsplash.com/photo-1517248135467-4c7edcad34c4?w=800&auto=format&fit=crop&q=80',
    '门店门头商圈',
    '["高新万达", "4楼402", "门头全景", "商圈打卡", "一键导航"]'::jsonb,
    'COMMERCIAL_AUTHORIZED', '2028-12-31', TRUE, TRUE,
    ('[' || array_to_string(array(SELECT (sin(i * 0.15 + 0.5)::numeric(6,4)) FROM generate_series(1, 768) i), ',') || ']')::vector,
    CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
),
(
    'MEDIA-006', 'tenant_default', 1, 1,
    '店内温馨日式炭火工业风卡座·沉浸式吸烟无烟环境全景.mp4',
    'http://localhost:9000/videoreach/tenant_default/merchant/1/media/MEDIA-006.mp4',
    'tenant/tenant_default/merchant/1/media/202611/MEDIA-006.mp4',
    'VIDEO', 32000000, 16, 1080, 1920, 60.00, 'h264', 8500000, '9:16',
    'https://images.unsplash.com/photo-1550966871-3ed3cdb5ed0c?w=800&auto=format&fit=crop&q=80',
    '就餐环境氛围',
    '["工业风", "温馨卡座", "无烟吸烟筒", "沉浸环境", "情侣约会"]'::jsonb,
    'COMMERCIAL_AUTHORIZED', '2028-12-31', TRUE, TRUE,
    ('[' || array_to_string(array(SELECT (cos(i * 0.16 + 0.3)::numeric(6,4)) FROM generate_series(1, 768) i), ',') || ']')::vector,
    CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
),
(
    'MEDIA-007', 'tenant_default', 1, 1,
    '私密静音大包厢·闺蜜朋友聚餐开怀举杯欢声笑语.mp4',
    'http://localhost:9000/videoreach/tenant_default/merchant/1/media/MEDIA-007.mp4',
    'tenant/tenant_default/merchant/1/media/202611/MEDIA-007.mp4',
    'VIDEO', 40000000, 20, 1080, 1920, 60.00, 'h264', 8500000, '9:16',
    'https://images.unsplash.com/photo-1530103862676-de8c9debad1d?w=800&auto=format&fit=crop&q=80',
    '人物顾客互动',
    '["包厢聚餐", "闺蜜开怀", "举杯聚会", "免排队预约", "肖像已授权"]'::jsonb,
    'PORTRAIT_RELEASED', '2028-12-31', TRUE, TRUE,
    ('[' || array_to_string(array(SELECT (sin(i * 0.17 + 0.4)::numeric(6,4)) FROM generate_series(1, 768) i), ',') || ']')::vector,
    CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
),
(
    'MEDIA-008', 'tenant_default', 1, 1,
    '商圈地下停车场直通直梯·用餐免费停车2小时便捷指引.mp4',
    'http://localhost:9000/videoreach/tenant_default/merchant/1/media/MEDIA-008.mp4',
    'tenant/tenant_default/merchant/1/media/202611/MEDIA-008.mp4',
    'VIDEO', 16500000, 8, 1080, 1920, 60.00, 'h264', 8500000, '9:16',
    'https://images.unsplash.com/photo-1506521781263-d8422e82f27a?w=800&auto=format&fit=crop&q=80',
    '服务接待过程',
    '["免费停车", "地下车库", "直梯4楼", "自驾无忧", "到店指引"]'::jsonb,
    'COMMERCIAL_AUTHORIZED', '2028-12-31', TRUE, TRUE,
    ('[' || array_to_string(array(SELECT (cos(i * 0.18 + 0.6)::numeric(6,4)) FROM generate_series(1, 768) i), ',') || ']')::vector,
    CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
),
(
    'MEDIA-009', 'tenant_default', 1, 1,
    '纯苹果果木炭火盆·红通通火苗无烟环保高温慢炙特写.mp4',
    'http://localhost:9000/videoreach/tenant_default/merchant/1/media/MEDIA-009.mp4',
    'tenant/tenant_default/merchant/1/media/202611/MEDIA-009.mp4',
    'VIDEO', 25000000, 12, 1080, 1920, 60.00, 'h264', 8500000, '9:16',
    'https://images.unsplash.com/photo-1527477321055-436158a2b0a5?w=800&auto=format&fit=crop&q=80',
    '后厨手工制作',
    '["苹果果木炭", "纯炭火", "红炭火光", "无烟环保", "高温锁汁"]'::jsonb,
    'ORIGINAL_OWNED', '2028-12-31', TRUE, TRUE,
    ('[' || array_to_string(array(SELECT (sin(i * 0.19 + 0.1)::numeric(6,4)) FROM generate_series(1, 768) i), ',') || ']')::vector,
    CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
),
(
    'MEDIA-010', 'tenant_default', 1, 1,
    '手熬鲜果柠檬红茶·大块冰爽暴打柠檬解腻佐餐特写.mp4',
    'http://localhost:9000/videoreach/tenant_default/merchant/1/media/MEDIA-010.mp4',
    'tenant/tenant_default/merchant/1/media/202611/MEDIA-010.mp4',
    'VIDEO', 21500000, 10, 1080, 1920, 60.00, 'h264', 8500000, '9:16',
    'https://images.unsplash.com/photo-1513558161293-cdaf765ed2fd?w=800&auto=format&fit=crop&q=80',
    '招牌产品特写',
    '["手熬鲜果茶", "暴打柠檬", "解腻饮品", "满200赠2杯", "清爽特调"]'::jsonb,
    'COMMERCIAL_AUTHORIZED', '2028-12-31', TRUE, TRUE,
    ('[' || array_to_string(array(SELECT (cos(i * 0.20 + 0.2)::numeric(6,4)) FROM generate_series(1, 768) i), ',') || ']')::vector,
    CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
);

-- 5. 插入智能场景抽帧与镜头切片数据 (md_media_slice)
INSERT INTO md_media_slice (
    media_id, slice_index, start_time, end_time, duration, keyframe_url,
    scene_label, shot_type, description, embedding
) VALUES
(
    'MEDIA-001', 1, 0.00, 3.50, 3.50,
    'https://images.unsplash.com/photo-1544025162-d76694265947?w=600&auto=format&fit=crop&q=80',
    '炭火红光与牛小排悬停', '微距特写 (Extreme Close-Up)',
    '炭火红光映照，夹起厚切大理石纹路雪花牛小排悬停在烤网正上方，油花滴落炭火激起滋滋火光与白烟。',
    ('[' || array_to_string(array(SELECT (sin(i * 0.11 + 0.05)::numeric(6,4)) FROM generate_series(1, 768) i), ',') || ']')::vector
),
(
    'MEDIA-001', 2, 3.50, 12.00, 8.50,
    'https://images.unsplash.com/photo-1555939594-58d7cb561ad1?w=600&auto=format&fit=crop&q=80',
    '牛小排贴网烤熟爆油', '特写镜头 (Close-Up)',
    '肉片贴网滋滋作响8秒迅速翻面，肉汁封锁微焦黄，大厨现切厚片，随后饱蘸金黄油润秘制蘸料。',
    ('[' || array_to_string(array(SELECT (cos(i * 0.11 + 0.08)::numeric(6,4)) FROM generate_series(1, 768) i), ',') || ']')::vector
),
(
    'MEDIA-002', 1, 0.00, 4.00, 4.00,
    'https://images.unsplash.com/photo-1555939594-58d7cb561ad1?w=600&auto=format&fit=crop&q=80',
    '安格斯牛五花下网滋滋声', '中景运镜 (Medium Shot)',
    '整齐排列的现切安格斯牛五花滑入高温铁网，肉香升腾，油脂瞬间被炭火逼出。',
    ('[' || array_to_string(array(SELECT (sin(i * 0.12 + 0.03)::numeric(6,4)) FROM generate_series(1, 768) i), ',') || ']')::vector
),
(
    'MEDIA-002', 2, 4.00, 15.00, 11.00,
    'https://images.unsplash.com/photo-1504674900247-0877df9cc836?w=600&auto=format&fit=crop&q=80',
    '特写金黄油润蘸料裹满', '微距特写 (Extreme Close-Up)',
    '用生菜夹起烤熟牛肉，大厨特写展示裹上现熬秘制蘸料，一口咬下满嘴汁水。',
    ('[' || array_to_string(array(SELECT (cos(i * 0.12 + 0.07)::numeric(6,4)) FROM generate_series(1, 768) i), ',') || ']')::vector
),
(
    'MEDIA-003', 1, 0.00, 6.00, 6.00,
    'https://images.unsplash.com/photo-1504674900247-0877df9cc836?w=600&auto=format&fit=crop&q=80',
    '大铁锅文火熬制起泡', '大厨第一视角 (POV)',
    '大厨手持长勺搅拌慢熬6小时的深色骨汤底料，苹果梨块等新鲜水果在锅中翻滚。',
    ('[' || array_to_string(array(SELECT (sin(i * 0.13 + 0.04)::numeric(6,4)) FROM generate_series(1, 768) i), ',') || ']')::vector
),
(
    'MEDIA-004', 1, 0.00, 5.00, 5.00,
    'https://images.unsplash.com/photo-1558030006-450675393462?w=600&auto=format&fit=crop&q=80',
    '排酸牛肉原切刀工', '特写镜头 (Close-Up)',
    '主厨手起刀落切分大块排酸鲜牛肉，肉质天然大理石纹路细腻清晰，非合成肉。',
    ('[' || array_to_string(array(SELECT (cos(i * 0.14 + 0.06)::numeric(6,4)) FROM generate_series(1, 768) i), ',') || ']')::vector
),
(
    'MEDIA-005', 1, 0.00, 5.00, 5.00,
    'https://images.unsplash.com/photo-1517248135467-4c7edcad34c4?w=600&auto=format&fit=crop&q=80',
    '高新万达4楼商圈门头', '第一视角探店 (POV)',
    '镜头切至高新万达广场4楼402铺位明亮门头，服务员热情迎宾，店内宾客满座炭火气十足。',
    ('[' || array_to_string(array(SELECT (sin(i * 0.15 + 0.08)::numeric(6,4)) FROM generate_series(1, 768) i), ',') || ']')::vector
),
(
    'MEDIA-007', 1, 0.00, 6.00, 6.00,
    'https://images.unsplash.com/photo-1530103862676-de8c9debad1d?w=600&auto=format&fit=crop&q=80',
    '温馨包厢朋友聚餐举杯', '全景空间 (Wide Shot)',
    '宽敞私密的包厢中，年轻闺蜜朋友举杯碰杯，桌上炭火烤肉冒着香气，欢声笑语不断。',
    ('[' || array_to_string(array(SELECT (cos(i * 0.17 + 0.09)::numeric(6,4)) FROM generate_series(1, 768) i), ',') || ']')::vector
);
