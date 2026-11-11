package com.videoreach.merchant.controller;

import com.videoreach.common.core.result.Result;
import com.videoreach.merchant.dto.BrandVO;
import com.videoreach.merchant.dto.CreateBrandDTO;
import com.videoreach.merchant.dto.UpdateBrandDTO;
import com.videoreach.merchant.service.BrandService;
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

@RestController
@RequestMapping("/api/v1/brands")
public class BrandController {

    private final BrandService brandService;

    public BrandController(BrandService brandService) {
        this.brandService = brandService;
    }

    @PostMapping
    public Result<BrandVO> create(@Valid @RequestBody CreateBrandDTO dto) {
        return Result.success(brandService.createBrand(dto));
    }

    @PutMapping("/{id}")
    public Result<BrandVO> update(@PathVariable("id") Long id, @RequestBody UpdateBrandDTO dto) {
        return Result.success(brandService.updateBrand(id, dto));
    }

    @GetMapping("/{id}")
    public Result<BrandVO> getById(@PathVariable("id") Long id) {
        return Result.success(brandService.getBrandById(id));
    }

    @GetMapping
    public Result<List<BrandVO>> list(@RequestParam(value = "merchantId", required = false) Long merchantId) {
        return Result.success(brandService.listBrandsByMerchant(merchantId));
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable("id") Long id) {
        brandService.deleteBrand(id);
        return Result.success();
    }
}
