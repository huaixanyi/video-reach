package com.videoreach.billing.controller;

import com.videoreach.billing.application.BillingApplicationService;
import com.videoreach.billing.dto.AdminBillingOverviewVO;
import com.videoreach.billing.dto.ComputeLedgerVO;
import com.videoreach.billing.dto.MiddlewareHealthVO;
import com.videoreach.billing.dto.RechargeOrderVO;
import com.videoreach.billing.dto.RechargePointsDTO;
import com.videoreach.billing.dto.SubscriptionPlanVO;
import com.videoreach.billing.dto.TenantSubscriptionVO;
import com.videoreach.billing.dto.UpgradePlanDTO;
import com.videoreach.common.core.result.Result;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/billing")
public class BillingController {

    @Autowired
    private BillingApplicationService billingApplicationService;

    @GetMapping("/overview")
    public Result<AdminBillingOverviewVO> getOverview(@RequestParam(value = "merchantId", defaultValue = "1") Long merchantId) {
        return Result.success(billingApplicationService.getOverview(merchantId));
    }

    @GetMapping("/plans")
    public Result<List<SubscriptionPlanVO>> getPlans() {
        return Result.success(billingApplicationService.getPlans());
    }

    @GetMapping("/subscription")
    public Result<TenantSubscriptionVO> getSubscription(@RequestParam(value = "merchantId", defaultValue = "1") Long merchantId) {
        return Result.success(billingApplicationService.getCurrentSubscription(merchantId));
    }

    @GetMapping("/ledger")
    public Result<List<ComputeLedgerVO>> getLedger(
            @RequestParam(value = "merchantId", defaultValue = "1") Long merchantId,
            @RequestParam(value = "taskType", required = false) String taskType) {
        return Result.success(billingApplicationService.getLedgerList(merchantId, taskType));
    }

    @GetMapping("/orders")
    public Result<List<RechargeOrderVO>> getOrders(@RequestParam(value = "merchantId", defaultValue = "1") Long merchantId) {
        return Result.success(billingApplicationService.getOrderList(merchantId));
    }

    @PostMapping("/recharge")
    public Result<RechargeOrderVO> recharge(
            @RequestParam(value = "merchantId", defaultValue = "1") Long merchantId,
            @Valid @RequestBody RechargePointsDTO dto) {
        return Result.success(billingApplicationService.rechargePoints(merchantId, dto));
    }

    @PostMapping("/upgrade")
    public Result<TenantSubscriptionVO> upgrade(
            @RequestParam(value = "merchantId", defaultValue = "1") Long merchantId,
            @Valid @RequestBody UpgradePlanDTO dto) {
        return Result.success(billingApplicationService.upgradePlan(merchantId, dto));
    }

    @GetMapping("/system/health")
    public Result<List<MiddlewareHealthVO>> getSystemHealth() {
        return Result.success(billingApplicationService.getMiddlewareHealthList());
    }
}
