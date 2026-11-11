package com.videoreach.crm.controller;

import com.videoreach.common.core.result.Result;
import com.videoreach.common.web.context.TenantContext;
import com.videoreach.crm.application.CrmApplicationService;
import com.videoreach.crm.dto.*;
import jakarta.validation.Valid;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/crm")
public class CrmController {

    private final CrmApplicationService crmService;
    private final JdbcTemplate jdbcTemplate;

    public CrmController(CrmApplicationService crmService, JdbcTemplate jdbcTemplate) {
        this.crmService = crmService;
        this.jdbcTemplate = jdbcTemplate;
    }

    private Long resolveMerchantId(Long requestedMerchantId) {
        String tenantId = TenantContext.getTenantId();
        if (StringUtils.hasText(tenantId) && !"tenant_default".equals(tenantId)) {
            try {
                List<Long> ids = jdbcTemplate.query(
                    "SELECT id FROM merchant WHERE tenant_id = ? ORDER BY id ASC LIMIT 1",
                    (rs, rowNum) -> rs.getLong("id"),
                    tenantId
                );
                if (!ids.isEmpty()) {
                    return ids.get(0);
                }
            } catch (Exception ignored) {}
        }
        return requestedMerchantId != null ? requestedMerchantId : 1L;
    }

    /**
     * 11.0 CRM 获客线索大盘总览
     */
    @GetMapping("/overview")
    public Result<CrmOverviewVO> getOverview(
            @RequestParam(name = "merchantId", required = false) Long merchantId) {
        return Result.success(crmService.getOverview(resolveMerchantId(merchantId)));
    }

    /**
     * 11.1 客户意向线索列表（支持状态、意向等级、渠道与关键词筛选）
     */
    @GetMapping("/leads")
    public Result<List<LeadVO>> listLeads(
            @RequestParam(name = "merchantId", required = false) Long merchantId,
            @RequestParam(name = "status", required = false, defaultValue = "ALL") String status,
            @RequestParam(name = "intentLevel", required = false, defaultValue = "ALL") String intentLevel,
            @RequestParam(name = "channel", required = false, defaultValue = "ALL") String channel,
            @RequestParam(name = "keyword", required = false) String keyword) {
        return Result.success(crmService.listLeads(resolveMerchantId(merchantId), status, intentLevel, channel, keyword));
    }

    /**
     * 11.1 客户线索详情
     */
    @GetMapping("/leads/{id}")
    public Result<LeadVO> getLeadById(@PathVariable("id") Long id) {
        return Result.success(crmService.getLeadById(id));
    }

    /**
     * 11.2 线索跟进历史轨迹
     */
    @GetMapping("/leads/{id}/records")
    public Result<List<FollowUpRecordVO>> getFollowUpRecords(@PathVariable("id") Long id) {
        return Result.success(crmService.getFollowUpRecords(id));
    }

    /**
     * 11.3 登记跟进记录并流转状态
     */
    @PostMapping("/leads/{id}/follow-up")
    public Result<LeadVO> addFollowUp(
            @PathVariable("id") Long id,
            @Valid @RequestBody CreateFollowUpDTO dto) {
        return Result.success(crmService.addFollowUp(id, dto));
    }

    /**
     * 11.3 指派线索至门店与专属顾问
     */
    @PostMapping("/leads/{id}/assign")
    public Result<LeadVO> assignLead(
            @PathVariable("id") Long id,
            @Valid @RequestBody AssignLeadDTO dto) {
        return Result.success(crmService.assignLead(id, dto));
    }

    /**
     * 11.2 多渠道意向捕获规则库
     */
    @GetMapping("/rules")
    public Result<List<CaptureRuleVO>> listCaptureRules(
            @RequestParam(name = "merchantId", required = false) Long merchantId) {
        return Result.success(crmService.listCaptureRules(resolveMerchantId(merchantId)));
    }

    /**
     * 11.1 模拟公域评论实时抓取与 AI 清洗
     */
    @PostMapping("/simulate-capture")
    public Result<LeadVO> simulateCapture(
            @RequestParam(name = "merchantId", required = false) Long merchantId,
            @Valid @RequestBody SimulateCaptureDTO dto) {
        return Result.success(crmService.simulateCapture(resolveMerchantId(merchantId), dto));
    }
}
