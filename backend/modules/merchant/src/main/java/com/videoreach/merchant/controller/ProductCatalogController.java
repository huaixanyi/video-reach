package com.videoreach.merchant.controller;

import com.videoreach.common.core.result.Result;
import com.videoreach.merchant.dto.CreateProductDTO;
import com.videoreach.merchant.dto.CreateServiceDTO;
import com.videoreach.merchant.dto.ProductVO;
import com.videoreach.merchant.dto.ServiceVO;
import com.videoreach.merchant.dto.StorePriceOverrideDTO;
import com.videoreach.merchant.service.ProductCatalogService;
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
@RequestMapping("/api/v1")
public class ProductCatalogController {

    private final ProductCatalogService catalogService;

    public ProductCatalogController(ProductCatalogService catalogService) {
        this.catalogService = catalogService;
    }

    // ==========================================
    // 1. 标准产品管理 (Products)
    // ==========================================

    @GetMapping("/products")
    public Result<List<ProductVO>> listProducts(
            @RequestParam(value = "merchantId", required = false) Long merchantId,
            @RequestParam(value = "brandId", required = false) Long brandId,
            @RequestParam(value = "storeId", required = false) Long storeId) {
        return Result.success(catalogService.listProducts(merchantId, brandId, storeId));
    }

    @PostMapping("/products")
    public Result<ProductVO> createProduct(@RequestBody CreateProductDTO dto) {
        return Result.success(catalogService.createProduct(dto));
    }

    @PutMapping("/products/{id}")
    public Result<ProductVO> updateProduct(
            @PathVariable("id") Long id,
            @RequestBody CreateProductDTO dto) {
        return Result.success(catalogService.updateProduct(id, dto));
    }

    // ==========================================
    // 2. 标准服务管理 (Services)
    // ==========================================

    @GetMapping("/services")
    public Result<List<ServiceVO>> listServices(
            @RequestParam(value = "merchantId", required = false) Long merchantId,
            @RequestParam(value = "brandId", required = false) Long brandId,
            @RequestParam(value = "storeId", required = false) Long storeId) {
        return Result.success(catalogService.listServices(merchantId, brandId, storeId));
    }

    @PostMapping("/services")
    public Result<ServiceVO> createService(@RequestBody CreateServiceDTO dto) {
        return Result.success(catalogService.createService(dto));
    }

    @PutMapping("/services/{id}")
    public Result<ServiceVO> updateService(
            @PathVariable("id") Long id,
            @RequestBody CreateServiceDTO dto) {
        return Result.success(catalogService.updateService(id, dto));
    }

    // ==========================================
    // 3. 门店个性化定价与版本化覆盖 (Store Price Overrides)
    // ==========================================

    @PostMapping("/stores/{storeId}/products/price")
    public Result<Void> setStoreProductPrice(
            @PathVariable("storeId") Long storeId,
            @RequestBody StorePriceOverrideDTO dto) {
        dto.setStoreId(storeId);
        catalogService.setStoreProductPrice(dto);
        return Result.success();
    }

    @PostMapping("/stores/{storeId}/services/price")
    public Result<Void> setStoreServicePrice(
            @PathVariable("storeId") Long storeId,
            @RequestBody StorePriceOverrideDTO dto) {
        dto.setStoreId(storeId);
        catalogService.setStoreServicePrice(dto);
        return Result.success();
    }
}
