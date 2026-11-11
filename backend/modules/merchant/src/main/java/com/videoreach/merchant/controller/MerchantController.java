package com.videoreach.merchant.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.videoreach.common.core.result.Result;
import com.videoreach.merchant.domain.MerchantAuditLog;
import com.videoreach.merchant.dto.ChangeMerchantStatusDTO;
import com.videoreach.merchant.dto.CreateMerchantDTO;
import com.videoreach.merchant.dto.MerchantCompletenessVO;
import com.videoreach.merchant.dto.MerchantDetailVO;
import com.videoreach.merchant.dto.MerchantQueryDTO;
import com.videoreach.merchant.dto.UpdateMerchantDTO;
import com.videoreach.merchant.service.MerchantService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/merchants")
public class MerchantController {

    private final MerchantService merchantService;

    public MerchantController(MerchantService merchantService) {
        this.merchantService = merchantService;
    }

    @GetMapping("/health")
    public Result<Map<String, Object>> health() {
        return Result.success(Map.of(
            "module", "merchant",
            "version", "1.0.0",
            "status", "UP"
        ));
    }

    /**
     * 创建商家主档
     */
    @PostMapping
    public Result<MerchantDetailVO> create(@Valid @RequestBody CreateMerchantDTO dto) {
        return Result.success(merchantService.createMerchant(dto));
    }

    /**
     * 更新商家主档
     */
    @PutMapping("/{id}")
    public Result<MerchantDetailVO> update(@PathVariable("id") Long id, @RequestBody UpdateMerchantDTO dto) {
        return Result.success(merchantService.updateMerchant(id, dto));
    }

    /**
     * 变更商家状态
     */
    @PutMapping("/{id}/status")
    public Result<MerchantDetailVO> changeStatus(@PathVariable("id") Long id, @Valid @RequestBody ChangeMerchantStatusDTO dto) {
        return Result.success(merchantService.changeStatus(id, dto));
    }

    /**
     * 查询商家详情
     */
    @GetMapping("/{id}")
    public Result<MerchantDetailVO> getById(@PathVariable("id") Long id) {
        return Result.success(merchantService.getMerchantById(id));
    }

    /**
     * 分页多条件检索商家
     */
    @GetMapping
    public Result<Page<MerchantDetailVO>> page(MerchantQueryDTO query) {
        return Result.success(merchantService.pageMerchants(query));
    }

    /**
     * 获取资料完整度评估与改进建议
     */
    @GetMapping("/{id}/completeness")
    public Result<MerchantCompletenessVO> getCompleteness(@PathVariable("id") Long id) {
        return Result.success(merchantService.getCompleteness(id));
    }

    /**
     * 获取商家审计变更日志
     */
    @GetMapping("/{id}/logs")
    public Result<List<MerchantAuditLog>> listAuditLogs(@PathVariable("id") Long id) {
        return Result.success(merchantService.listAuditLogs(id));
    }
}
