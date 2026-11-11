-- ====================================================================
-- Milestone M3: Product & Service Master Data + Store Price Versioning
-- ====================================================================

CREATE TABLE IF NOT EXISTS product (
    id BIGSERIAL PRIMARY KEY,
    tenant_id VARCHAR(64) NOT NULL DEFAULT 'tenant_default',
    merchant_id BIGINT NOT NULL,
    brand_id BIGINT,
    product_code VARCHAR(64) NOT NULL,
    name VARCHAR(128) NOT NULL,
    category VARCHAR(64) DEFAULT '经典招牌',
    description TEXT,
    selling_points TEXT,
    standard_price NUMERIC(10,2) NOT NULL DEFAULT 0.00,
    unit VARCHAR(32) DEFAULT '份',
    image_url VARCHAR(512),
    status VARCHAR(32) NOT NULL DEFAULT 'ACTIVE',
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE UNIQUE INDEX IF NOT EXISTS uk_product_tenant_code ON product (tenant_id, product_code);
CREATE INDEX IF NOT EXISTS idx_product_merchant_brand ON product (tenant_id, merchant_id, brand_id);

CREATE TABLE IF NOT EXISTS service (
    id BIGSERIAL PRIMARY KEY,
    tenant_id VARCHAR(64) NOT NULL DEFAULT 'tenant_default',
    merchant_id BIGINT NOT NULL,
    brand_id BIGINT,
    service_code VARCHAR(64) NOT NULL,
    name VARCHAR(128) NOT NULL,
    category VARCHAR(64) DEFAULT '体验课/服务',
    duration INT DEFAULT 60,
    description TEXT,
    selling_points TEXT,
    standard_price NUMERIC(10,2) NOT NULL DEFAULT 0.00,
    booking_notice TEXT,
    image_url VARCHAR(512),
    status VARCHAR(32) NOT NULL DEFAULT 'ACTIVE',
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE UNIQUE INDEX IF NOT EXISTS uk_service_tenant_code ON service (tenant_id, service_code);
CREATE INDEX IF NOT EXISTS idx_service_merchant_brand ON service (tenant_id, merchant_id, brand_id);

CREATE TABLE IF NOT EXISTS store_product (
    id BIGSERIAL PRIMARY KEY,
    tenant_id VARCHAR(64) NOT NULL DEFAULT 'tenant_default',
    store_id BIGINT NOT NULL,
    product_id BIGINT NOT NULL,
    price NUMERIC(10,2) NOT NULL,
    original_price NUMERIC(10,2),
    stock_status VARCHAR(32) DEFAULT 'IN_STOCK',
    status VARCHAR(32) NOT NULL DEFAULT 'ON_SALE',
    valid_from TIMESTAMPTZ,
    valid_to TIMESTAMPTZ,
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE UNIQUE INDEX IF NOT EXISTS uk_store_product_unique ON store_product (tenant_id, store_id, product_id);

CREATE TABLE IF NOT EXISTS store_service (
    id BIGSERIAL PRIMARY KEY,
    tenant_id VARCHAR(64) NOT NULL DEFAULT 'tenant_default',
    store_id BIGINT NOT NULL,
    service_id BIGINT NOT NULL,
    price NUMERIC(10,2) NOT NULL,
    original_price NUMERIC(10,2),
    booking_rule TEXT,
    status VARCHAR(32) NOT NULL DEFAULT 'ON_SALE',
    valid_from TIMESTAMPTZ,
    valid_to TIMESTAMPTZ,
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE UNIQUE INDEX IF NOT EXISTS uk_store_service_unique ON store_service (tenant_id, store_id, service_id);

-- Seed Initial Data
INSERT INTO product (id, tenant_id, merchant_id, brand_id, product_code, name, category, description, selling_points, standard_price, unit, status)
VALUES
(1, 'tenant_default', 1, 1, 'PRD-BBQ-01', '招牌极佳级现切安格斯牛五花', '经典招牌', '谷饲150天安格斯原切牛五花，炭火快烤8秒即熟，油脂香气浓郁。', '["谷饲150天","原切拒绝合成","大理石般雪花纹理","炭火8秒即享"]', 68.00, '份', 'ACTIVE'),
(2, 'tenant_default', 1, 1, 'PRD-BBQ-02', '主厨秘制生拌牛肉配无菌鲜蛋', '主厨特选', '选用每日冷链直达黄牛肉后腿肉芯，搭配日本可生食认证兰皇蛋与手熬梨汁。', '["每日鲜送无冷冻","日本兰皇无菌蛋","清甜手榨雪梨汁调味"]', 58.00, '份', 'ACTIVE')
ON CONFLICT (id) DO NOTHING;

INSERT INTO service (id, tenant_id, merchant_id, brand_id, service_code, name, category, duration, description, selling_points, standard_price, booking_notice, status)
VALUES
(1, 'tenant_default', 2, 2, 'SVC-EDU-01', '青少儿 Python & AI 人工智能 1对1 线下试听体验课', '试听体验', 90, '包含90分钟名师启发式互动体验，现场亲手编写并运行第一个智能对话小助手。', '["清北名师双师授课","零基础亲手打造AI小游戏","赠送少儿逻辑思维专业评估报告"]', 299.00, '需提前至少24小时预约，每位学员限体验一次', 'ACTIVE')
ON CONFLICT (id) DO NOTHING;

INSERT INTO store_product (id, tenant_id, store_id, product_id, price, original_price, stock_status, status)
VALUES
(1, 'tenant_default', 1, 1, 49.90, 68.00, 'IN_STOCK', 'ON_SALE'),
(2, 'tenant_default', 1, 2, 52.00, 58.00, 'IN_STOCK', 'ON_SALE')
ON CONFLICT (id) DO NOTHING;

INSERT INTO store_service (id, tenant_id, store_id, service_id, price, original_price, booking_rule, status)
VALUES
(1, 'tenant_default', 2, 1, 9.90, 299.00, '周末及节假日需提前2天预约排期', 'ON_SALE')
ON CONFLICT (id) DO NOTHING;

SELECT setval('product_id_seq', (SELECT COALESCE(MAX(id), 1) FROM product));
SELECT setval('service_id_seq', (SELECT COALESCE(MAX(id), 1) FROM service));
SELECT setval('store_product_id_seq', (SELECT COALESCE(MAX(id), 1) FROM store_product));
SELECT setval('store_service_id_seq', (SELECT COALESCE(MAX(id), 1) FROM store_service));
