import paramiko

sql = """
CREATE TABLE IF NOT EXISTS brand (
    id BIGSERIAL PRIMARY KEY,
    tenant_id VARCHAR(64) NOT NULL REFERENCES sys_tenant(id),
    merchant_id BIGINT NOT NULL REFERENCES merchant(id),
    brand_code VARCHAR(64) UNIQUE NOT NULL,
    name VARCHAR(128) NOT NULL,
    slogan VARCHAR(255),
    positioning VARCHAR(255),
    brand_story TEXT,
    tone_voice VARCHAR(64) DEFAULT 'PROFESSIONAL',
    primary_color VARCHAR(32) DEFAULT '#7C3AED',
    secondary_color VARCHAR(32) DEFAULT '#4F46E5',
    logo_light_url VARCHAR(512),
    logo_dark_url VARCHAR(512),
    watermark_rule VARCHAR(128) DEFAULT 'TOP_RIGHT',
    recommended_words TEXT DEFAULT '[]',
    forbidden_words TEXT DEFAULT '[]',
    status VARCHAR(32) DEFAULT 'ACTIVE',
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    is_deleted INTEGER DEFAULT 0
);
CREATE INDEX IF NOT EXISTS idx_brand_tenant ON brand(tenant_id, merchant_id);

ALTER TABLE store
    ADD COLUMN IF NOT EXISTS brand_id BIGINT,
    ADD COLUMN IF NOT EXISTS store_code VARCHAR(64),
    ADD COLUMN IF NOT EXISTS store_type VARCHAR(32) DEFAULT 'DIRECT',
    ADD COLUMN IF NOT EXISTS country_code VARCHAR(8) DEFAULT 'CN',
    ADD COLUMN IF NOT EXISTS district VARCHAR(64),
    ADD COLUMN IF NOT EXISTS longitude NUMERIC(10, 6),
    ADD COLUMN IF NOT EXISTS latitude NUMERIC(10, 6),
    ADD COLUMN IF NOT EXISTS timezone VARCHAR(64) DEFAULT 'Asia/Shanghai',
    ADD COLUMN IF NOT EXISTS contact_manager VARCHAR(64),
    ADD COLUMN IF NOT EXISTS business_hours TEXT DEFAULT '{"openTime":"10:00","closeTime":"22:00","days":["1","2","3","4","5","6","7"]}',
    ADD COLUMN IF NOT EXISTS special_hours_note VARCHAR(255),
    ADD COLUMN IF NOT EXISTS status VARCHAR(32) DEFAULT 'OPENING',
    ADD COLUMN IF NOT EXISTS updated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    ADD COLUMN IF NOT EXISTS is_deleted INTEGER DEFAULT 0;

UPDATE store SET
    store_code = 'STR-001',
    store_type = 'DIRECT',
    district = '雁塔区',
    longitude = 108.887212,
    latitude = 34.221568,
    contact_manager = '张店长',
    status = 'OPENING'
WHERE id = 1;

INSERT INTO brand (id, tenant_id, merchant_id, brand_code, name, slogan, positioning, tone_voice, primary_color, secondary_color, recommended_words, forbidden_words, status)
VALUES (1, 'tenant_default', 1, 'BRD-001', '鹿鸣炭火烤肉', '炭火慢烤，鲜肉醇香', '年轻轻奢聚餐首选炭火肉料理', '热情亲切', '#E11D48', '#BE123C', '["现切鲜肉","秘制果酱","炭火慢烤","必吃榜"]', '["速冻肉","合成肉","最便宜","第一"]', 'ACTIVE')
ON CONFLICT (id) DO NOTHING;

SELECT setval('brand_id_seq', COALESCE((SELECT MAX(id) FROM brand), 1));
SELECT setval('store_id_seq', COALESCE((SELECT MAX(id) FROM store), 1));
"""

key = paramiko.RSAKey.from_private_key_file(".ssh/ssh-key-2026-07-17.key")
ssh = paramiko.SSHClient()
ssh.set_missing_host_key_policy(paramiko.AutoAddPolicy())
ssh.connect("158.101.153.188", 22, "ubuntu", pkey=key)

cmd = f"""docker exec -i videoreach-postgres psql -U postgres -d videoreach << 'EOF'
{sql}
EOF"""

stdin, stdout, stderr = ssh.exec_command(cmd)
print("STDOUT:", stdout.read().decode())
print("STDERR:", stderr.read().decode())
ssh.close()
