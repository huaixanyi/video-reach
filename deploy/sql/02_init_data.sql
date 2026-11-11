-- ============================================================
-- VideoReach AI - 基础初始种子数据
-- ============================================================

-- 默认租户
INSERT INTO sys_tenant (id, name, plan_tier, status)
VALUES ('tenant_default', '西贝爱尚餐饮连锁 (旗舰体验空间)', 'PRO', 'ACTIVE')
ON CONFLICT (id) DO NOTHING;

-- 默认商户与门店
INSERT INTO merchant (id, tenant_id, brand_name, industry_category)
VALUES (1, 'tenant_default', '鹿鸣炭火烤肉', '餐饮美食')
ON CONFLICT (id) DO NOTHING;

INSERT INTO store (id, tenant_id, merchant_id, store_name, city, address, contact_phone)
VALUES (1, 'tenant_default', 1, '鹿鸣炭火烤肉 (高新万达旗舰店)', '西安市', '高新万达广场4楼', '029-88889999')
ON CONFLICT (id) DO NOTHING;

-- 初始管理员
INSERT INTO sys_user (id, tenant_id, username, phone, role, status)
VALUES (1, 'tenant_default', '张店长', '13800000000', 'MERCHANT_ADMIN', 'ACTIVE')
ON CONFLICT (id) DO NOTHING;

-- 初始算力
INSERT INTO billing_subscription (id, tenant_id, plan_name, compute_credits_total, compute_credits_used, status)
VALUES (1, 'tenant_default', '专业获客版', 1000, 60, 'ACTIVE')
ON CONFLICT (id) DO NOTHING;
