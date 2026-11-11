package com.videoreach.merchant.controller;

import com.videoreach.common.core.result.Result;
import com.videoreach.merchant.dto.AudienceProfileVO;
import com.videoreach.merchant.dto.CampaignVO;
import com.videoreach.merchant.dto.CreateAudienceProfileDTO;
import com.videoreach.merchant.dto.CreateCampaignDTO;
import com.videoreach.merchant.service.MarketingStrategyService;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1")
public class MarketingStrategyController {

    private final MarketingStrategyService strategyService;

    public MarketingStrategyController(MarketingStrategyService strategyService) {
        this.strategyService = strategyService;
    }

    // ==========================================
    // 1. 目标客群画像 (Audience Profiles)
    // ==========================================

    @GetMapping("/audience-profiles")
    public Result<List<AudienceProfileVO>> listAudienceProfiles(
            @RequestParam(value = "merchantId", required = false) Long merchantId,
            @RequestParam(value = "brandId", required = false) Long brandId) {
        return Result.success(strategyService.listAudienceProfiles(merchantId, brandId));
    }

    @PostMapping("/audience-profiles")
    public Result<AudienceProfileVO> createAudienceProfile(@RequestBody CreateAudienceProfileDTO dto) {
        return Result.success(strategyService.createAudienceProfile(dto));
    }

    @PutMapping("/audience-profiles/{id}")
    public Result<AudienceProfileVO> updateAudienceProfile(
            @PathVariable("id") Long id,
            @RequestBody CreateAudienceProfileDTO dto) {
        return Result.success(strategyService.updateAudienceProfile(id, dto));
    }

    @DeleteMapping("/audience-profiles/{id}")
    public Result<Void> deleteAudienceProfile(@PathVariable("id") Long id) {
        strategyService.deleteAudienceProfile(id);
        return Result.success();
    }

    // ==========================================
    // 2. 营销活动与时效守卫 (Campaigns & Validity Guard)
    // ==========================================

    @GetMapping("/campaigns")
    public Result<List<CampaignVO>> listCampaigns(
            @RequestParam(value = "merchantId", required = false) Long merchantId,
            @RequestParam(value = "brandId", required = false) Long brandId,
            @RequestParam(value = "storeId", required = false) Long storeId,
            @RequestParam(value = "onlyActive", required = false) Boolean onlyActive) {
        return Result.success(strategyService.listCampaigns(merchantId, brandId, storeId, onlyActive));
    }

    @PostMapping("/campaigns")
    public Result<CampaignVO> createCampaign(@RequestBody CreateCampaignDTO dto) {
        return Result.success(strategyService.createCampaign(dto));
    }

    @PutMapping("/campaigns/{id}/status")
    public Result<Void> updateCampaignStatus(
            @PathVariable("id") Long id,
            @RequestBody Map<String, String> body) {
        String status = body.getOrDefault("status", "ACTIVE");
        strategyService.updateCampaignStatus(id, status);
        return Result.success();
    }
}
