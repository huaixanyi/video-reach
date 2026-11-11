package com.videoreach.merchant.service;

import com.videoreach.merchant.dto.AIContextSourceVO;
import com.videoreach.merchant.dto.MerchantAIContextDTO;
import com.videoreach.merchant.dto.ScriptPreviewRequestDTO;
import com.videoreach.merchant.dto.ScriptPreviewVO;
import java.util.List;

public interface MerchantAIContextService {

    MerchantAIContextDTO getMerchantAIContext(String tenantId, Long merchantId, Long storeId);

    List<AIContextSourceVO> listFactSources(String tenantId, Long merchantId);

    int rebuildFactSources(String tenantId, Long merchantId);

    ScriptPreviewVO generateScriptPreview(String tenantId, Long merchantId, ScriptPreviewRequestDTO req);
}
