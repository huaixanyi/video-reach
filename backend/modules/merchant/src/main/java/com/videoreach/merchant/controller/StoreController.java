package com.videoreach.merchant.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.videoreach.common.core.result.Result;
import com.videoreach.merchant.dto.CreateStoreDTO;
import com.videoreach.merchant.dto.StoreQueryDTO;
import com.videoreach.merchant.dto.StoreVO;
import com.videoreach.merchant.dto.UpdateStoreDTO;
import com.videoreach.merchant.service.StoreService;
import jakarta.validation.Valid;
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
@RequestMapping("/api/v1/stores")
public class StoreController {

    private final StoreService storeService;

    public StoreController(StoreService storeService) {
        this.storeService = storeService;
    }

    @PostMapping
    public Result<StoreVO> create(@Valid @RequestBody CreateStoreDTO dto) {
        return Result.success(storeService.createStore(dto));
    }

    @PutMapping("/{id}")
    public Result<StoreVO> update(@PathVariable("id") Long id, @RequestBody UpdateStoreDTO dto) {
        return Result.success(storeService.updateStore(id, dto));
    }

    @PutMapping("/{id}/status")
    public Result<StoreVO> changeStatus(@PathVariable("id") Long id, @RequestBody Map<String, String> body) {
        String status = body.getOrDefault("status", "OPENING");
        return Result.success(storeService.changeStatus(id, status));
    }

    @GetMapping("/{id}")
    public Result<StoreVO> getById(@PathVariable("id") Long id) {
        return Result.success(storeService.getStoreById(id));
    }

    @GetMapping
    public Result<Page<StoreVO>> page(StoreQueryDTO query) {
        return Result.success(storeService.pageStores(query));
    }

    @GetMapping("/list")
    public Result<List<StoreVO>> list(@RequestParam(value = "merchantId", required = false) Long merchantId) {
        return Result.success(storeService.listStoresByMerchant(merchantId));
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable("id") Long id) {
        storeService.deleteStore(id);
        return Result.success();
    }
}
