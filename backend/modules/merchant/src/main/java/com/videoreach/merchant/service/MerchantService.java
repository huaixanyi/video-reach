package com.videoreach.merchant.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.videoreach.merchant.domain.MerchantAuditLog;
import com.videoreach.merchant.dto.ChangeMerchantStatusDTO;
import com.videoreach.merchant.dto.CreateMerchantDTO;
import com.videoreach.merchant.dto.MerchantCompletenessVO;
import com.videoreach.merchant.dto.MerchantDetailVO;
import com.videoreach.merchant.dto.MerchantQueryDTO;
import com.videoreach.merchant.dto.UpdateMerchantDTO;

import java.util.List;

public interface MerchantService {

    /**
     * 创建商家主档
     */
    MerchantDetailVO createMerchant(CreateMerchantDTO dto);

    /**
     * 更新商家主档
     */
    MerchantDetailVO updateMerchant(Long id, UpdateMerchantDTO dto);

    /**
     * 变更商家生命周期状态
     */
    MerchantDetailVO changeStatus(Long id, ChangeMerchantStatusDTO dto);

    /**
     * 获取商家详情与资料完整度
     */
    MerchantDetailVO getMerchantById(Long id);

    /**
     * 分页多条件查询当前租户下的商家
     */
    Page<MerchantDetailVO> pageMerchants(MerchantQueryDTO query);

    /**
     * 获取资料完整度评估与改进建议
     */
    MerchantCompletenessVO getCompleteness(Long id);

    /**
     * 获取商家的变更审计日志
     */
    List<MerchantAuditLog> listAuditLogs(Long id);
}
