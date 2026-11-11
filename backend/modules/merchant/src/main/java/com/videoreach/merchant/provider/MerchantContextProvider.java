package com.videoreach.merchant.provider;

import com.videoreach.merchant.dto.MerchantAIContextDTO;

/**
 * 跨模块经营事实提供者接口 (契约接口)
 * 供 content 模块、AI 脚本与视频调度引擎直接安全调用，不跨模块直接访问 Mapper
 */
public interface MerchantContextProvider {

    /**
     * 获取商户可信经营事实全集
     *
     * @param tenantId   租户隔离键
     * @param merchantId 商家主体 ID
     * @param storeId    指定物理门店 ID (可选，若传则包含该门店专属定价)
     * @return 结构化事实与 Markdown Prompt 上下文
     */
    MerchantAIContextDTO getMerchantAIContext(String tenantId, Long merchantId, Long storeId);
}
