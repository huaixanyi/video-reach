package com.videoreach.merchant.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.videoreach.common.core.exception.BusinessException;
import com.videoreach.common.web.context.TenantContext;
import com.videoreach.merchant.domain.Brand;
import com.videoreach.merchant.domain.Product;
import com.videoreach.merchant.domain.ServiceEntity;
import com.videoreach.merchant.domain.StoreProduct;
import com.videoreach.merchant.domain.StoreService;
import com.videoreach.merchant.dto.CreateProductDTO;
import com.videoreach.merchant.dto.CreateServiceDTO;
import com.videoreach.merchant.dto.ProductVO;
import com.videoreach.merchant.dto.ServiceVO;
import com.videoreach.merchant.dto.StorePriceOverrideDTO;
import com.videoreach.merchant.repository.BrandMapper;
import com.videoreach.merchant.repository.ProductMapper;
import com.videoreach.merchant.repository.ServiceMapper;
import com.videoreach.merchant.repository.StoreProductMapper;
import com.videoreach.merchant.repository.StoreServiceMapper;
import com.videoreach.merchant.service.ProductCatalogService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class ProductCatalogServiceImpl implements ProductCatalogService {

    private final ProductMapper productMapper;
    private final ServiceMapper serviceMapper;
    private final StoreProductMapper storeProductMapper;
    private final StoreServiceMapper storeServiceMapper;
    private final BrandMapper brandMapper;
    private final ObjectMapper objectMapper;

    public ProductCatalogServiceImpl(
            ProductMapper productMapper,
            ServiceMapper serviceMapper,
            StoreProductMapper storeProductMapper,
            StoreServiceMapper storeServiceMapper,
            BrandMapper brandMapper,
            ObjectMapper objectMapper) {
        this.productMapper = productMapper;
        this.serviceMapper = serviceMapper;
        this.storeProductMapper = storeProductMapper;
        this.storeServiceMapper = storeServiceMapper;
        this.brandMapper = brandMapper;
        this.objectMapper = objectMapper;
    }

    @Override
    public List<ProductVO> listProducts(Long merchantId, Long brandId, Long storeId) {
        String tenantId = TenantContext.getTenantId();
        LambdaQueryWrapper<Product> query = new LambdaQueryWrapper<Product>()
                .eq(Product::getTenantId, tenantId)
                .eq(merchantId != null, Product::getMerchantId, merchantId)
                .eq(brandId != null, Product::getBrandId, brandId)
                .orderByDesc(Product::getId);

        List<Product> products = productMapper.selectList(query);
        if (products.isEmpty()) {
            return new ArrayList<>();
        }

        // 品牌名称映射缓存
        Map<Long, String> brandNames = getBrandNameMap(tenantId, merchantId);

        // 如果指定了门店，查询门店的个性化价格覆盖
        Map<Long, StoreProduct> storeProductMap = null;
        if (storeId != null) {
            List<StoreProduct> spList = storeProductMapper.selectList(
                    new LambdaQueryWrapper<StoreProduct>()
                            .eq(StoreProduct::getTenantId, tenantId)
                            .eq(StoreProduct::getStoreId, storeId));
            storeProductMap = spList.stream()
                    .collect(Collectors.toMap(StoreProduct::getProductId, sp -> sp, (k1, k2) -> k1));
        }

        List<ProductVO> result = new ArrayList<>();
        for (Product p : products) {
            ProductVO vo = toProductVO(p, brandNames.get(p.getBrandId()));
            if (storeProductMap != null && storeProductMap.containsKey(p.getId())) {
                StoreProduct sp = storeProductMap.get(p.getId());
                vo.setStorePrice(sp.getPrice());
                vo.setOriginalPrice(sp.getOriginalPrice());
                vo.setStockStatus(sp.getStockStatus());
                vo.setStoreSaleStatus(sp.getStatus());
                vo.setValidFrom(sp.getValidFrom());
                vo.setValidTo(sp.getValidTo());
            }
            result.add(vo);
        }
        return result;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public ProductVO createProduct(CreateProductDTO dto) {
        String tenantId = TenantContext.getTenantId();

        Product p = new Product();
        p.setTenantId(tenantId);
        p.setMerchantId(dto.getMerchantId());
        p.setBrandId(dto.getBrandId());
        p.setProductCode("PRD-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        p.setName(dto.getName());
        p.setCategory(StringUtils.hasText(dto.getCategory()) ? dto.getCategory() : "经典招牌");
        p.setDescription(dto.getDescription());
        p.setSellingPoints(toJson(dto.getSellingPoints()));
        p.setStandardPrice(dto.getStandardPrice());
        p.setUnit(StringUtils.hasText(dto.getUnit()) ? dto.getUnit() : "份");
        p.setImageUrl(dto.getImageUrl());
        p.setStatus("ACTIVE");
        p.setCreatedAt(OffsetDateTime.now());
        p.setUpdatedAt(OffsetDateTime.now());

        productMapper.insert(p);

        String brandName = getBrandName(tenantId, p.getBrandId());
        return toProductVO(p, brandName);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public ProductVO updateProduct(Long id, CreateProductDTO dto) {
        String tenantId = TenantContext.getTenantId();
        Product p = productMapper.selectOne(
                new LambdaQueryWrapper<Product>()
                        .eq(Product::getTenantId, tenantId)
                        .eq(Product::getId, id));
        if (p == null) {
            throw new BusinessException(404, "商品不存在");
        }

        if (dto.getBrandId() != null) p.setBrandId(dto.getBrandId());
        if (StringUtils.hasText(dto.getName())) p.setName(dto.getName());
        if (StringUtils.hasText(dto.getCategory())) p.setCategory(dto.getCategory());
        p.setDescription(dto.getDescription());
        if (dto.getSellingPoints() != null) p.setSellingPoints(toJson(dto.getSellingPoints()));
        if (dto.getStandardPrice() != null) p.setStandardPrice(dto.getStandardPrice());
        if (StringUtils.hasText(dto.getUnit())) p.setUnit(dto.getUnit());
        p.setImageUrl(dto.getImageUrl());
        p.setUpdatedAt(OffsetDateTime.now());

        productMapper.updateById(p);

        String brandName = getBrandName(tenantId, p.getBrandId());
        return toProductVO(p, brandName);
    }

    @Override
    public List<ServiceVO> listServices(Long merchantId, Long brandId, Long storeId) {
        String tenantId = TenantContext.getTenantId();
        LambdaQueryWrapper<ServiceEntity> query = new LambdaQueryWrapper<ServiceEntity>()
                .eq(ServiceEntity::getTenantId, tenantId)
                .eq(merchantId != null, ServiceEntity::getMerchantId, merchantId)
                .eq(brandId != null, ServiceEntity::getBrandId, brandId)
                .orderByDesc(ServiceEntity::getId);

        List<ServiceEntity> services = serviceMapper.selectList(query);
        if (services.isEmpty()) {
            return new ArrayList<>();
        }

        Map<Long, String> brandNames = getBrandNameMap(tenantId, merchantId);

        Map<Long, StoreService> storeServiceMap = null;
        if (storeId != null) {
            List<StoreService> ssList = storeServiceMapper.selectList(
                    new LambdaQueryWrapper<StoreService>()
                            .eq(StoreService::getTenantId, tenantId)
                            .eq(StoreService::getStoreId, storeId));
            storeServiceMap = ssList.stream()
                    .collect(Collectors.toMap(StoreService::getServiceId, ss -> ss, (k1, k2) -> k1));
        }

        List<ServiceVO> result = new ArrayList<>();
        for (ServiceEntity s : services) {
            ServiceVO vo = toServiceVO(s, brandNames.get(s.getBrandId()));
            if (storeServiceMap != null && storeServiceMap.containsKey(s.getId())) {
                StoreService ss = storeServiceMap.get(s.getId());
                vo.setStorePrice(ss.getPrice());
                vo.setOriginalPrice(ss.getOriginalPrice());
                vo.setBookingRule(ss.getBookingRule());
                vo.setStoreSaleStatus(ss.getStatus());
                vo.setValidFrom(ss.getValidFrom());
                vo.setValidTo(ss.getValidTo());
            }
            result.add(vo);
        }
        return result;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public ServiceVO createService(CreateServiceDTO dto) {
        String tenantId = TenantContext.getTenantId();

        ServiceEntity s = new ServiceEntity();
        s.setTenantId(tenantId);
        s.setMerchantId(dto.getMerchantId());
        s.setBrandId(dto.getBrandId());
        s.setServiceCode("SVC-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        s.setName(dto.getName());
        s.setCategory(StringUtils.hasText(dto.getCategory()) ? dto.getCategory() : "体验课/服务");
        s.setDuration(dto.getDuration() != null ? dto.getDuration() : 60);
        s.setDescription(dto.getDescription());
        s.setSellingPoints(toJson(dto.getSellingPoints()));
        s.setStandardPrice(dto.getStandardPrice());
        s.setBookingNotice(dto.getBookingNotice());
        s.setImageUrl(dto.getImageUrl());
        s.setStatus("ACTIVE");
        s.setCreatedAt(OffsetDateTime.now());
        s.setUpdatedAt(OffsetDateTime.now());

        serviceMapper.insert(s);

        String brandName = getBrandName(tenantId, s.getBrandId());
        return toServiceVO(s, brandName);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public ServiceVO updateService(Long id, CreateServiceDTO dto) {
        String tenantId = TenantContext.getTenantId();
        ServiceEntity s = serviceMapper.selectOne(
                new LambdaQueryWrapper<ServiceEntity>()
                        .eq(ServiceEntity::getTenantId, tenantId)
                        .eq(ServiceEntity::getId, id));
        if (s == null) {
            throw new BusinessException(404, "服务项目不存在");
        }

        if (dto.getBrandId() != null) s.setBrandId(dto.getBrandId());
        if (StringUtils.hasText(dto.getName())) s.setName(dto.getName());
        if (StringUtils.hasText(dto.getCategory())) s.setCategory(dto.getCategory());
        if (dto.getDuration() != null) s.setDuration(dto.getDuration());
        s.setDescription(dto.getDescription());
        if (dto.getSellingPoints() != null) s.setSellingPoints(toJson(dto.getSellingPoints()));
        if (dto.getStandardPrice() != null) s.setStandardPrice(dto.getStandardPrice());
        s.setBookingNotice(dto.getBookingNotice());
        s.setImageUrl(dto.getImageUrl());
        s.setUpdatedAt(OffsetDateTime.now());

        serviceMapper.updateById(s);

        String brandName = getBrandName(tenantId, s.getBrandId());
        return toServiceVO(s, brandName);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void setStoreProductPrice(StorePriceOverrideDTO dto) {
        String tenantId = TenantContext.getTenantId();
        StoreProduct sp = storeProductMapper.selectOne(
                new LambdaQueryWrapper<StoreProduct>()
                        .eq(StoreProduct::getTenantId, tenantId)
                        .eq(StoreProduct::getStoreId, dto.getStoreId())
                        .eq(StoreProduct::getProductId, dto.getItemId()));

        if (sp == null) {
            sp = new StoreProduct();
            sp.setTenantId(tenantId);
            sp.setStoreId(dto.getStoreId());
            sp.setProductId(dto.getItemId());
            sp.setPrice(dto.getPrice());
            sp.setOriginalPrice(dto.getOriginalPrice());
            sp.setStockStatus(StringUtils.hasText(dto.getStockStatus()) ? dto.getStockStatus() : "IN_STOCK");
            sp.setStatus(StringUtils.hasText(dto.getStatus()) ? dto.getStatus() : "ON_SALE");
            sp.setValidFrom(dto.getValidFrom());
            sp.setValidTo(dto.getValidTo());
            sp.setCreatedAt(OffsetDateTime.now());
            sp.setUpdatedAt(OffsetDateTime.now());
            storeProductMapper.insert(sp);
        } else {
            sp.setPrice(dto.getPrice());
            if (dto.getOriginalPrice() != null) sp.setOriginalPrice(dto.getOriginalPrice());
            if (StringUtils.hasText(dto.getStockStatus())) sp.setStockStatus(dto.getStockStatus());
            if (StringUtils.hasText(dto.getStatus())) sp.setStatus(dto.getStatus());
            sp.setValidFrom(dto.getValidFrom());
            sp.setValidTo(dto.getValidTo());
            sp.setUpdatedAt(OffsetDateTime.now());
            storeProductMapper.updateById(sp);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void setStoreServicePrice(StorePriceOverrideDTO dto) {
        String tenantId = TenantContext.getTenantId();
        StoreService ss = storeServiceMapper.selectOne(
                new LambdaQueryWrapper<StoreService>()
                        .eq(StoreService::getTenantId, tenantId)
                        .eq(StoreService::getStoreId, dto.getStoreId())
                        .eq(StoreService::getServiceId, dto.getItemId()));

        if (ss == null) {
            ss = new StoreService();
            ss.setTenantId(tenantId);
            ss.setStoreId(dto.getStoreId());
            ss.setServiceId(dto.getItemId());
            ss.setPrice(dto.getPrice());
            ss.setOriginalPrice(dto.getOriginalPrice());
            ss.setBookingRule(dto.getBookingRule());
            ss.setStatus(StringUtils.hasText(dto.getStatus()) ? dto.getStatus() : "ON_SALE");
            ss.setValidFrom(dto.getValidFrom());
            ss.setValidTo(dto.getValidTo());
            ss.setCreatedAt(OffsetDateTime.now());
            ss.setUpdatedAt(OffsetDateTime.now());
            storeServiceMapper.insert(ss);
        } else {
            ss.setPrice(dto.getPrice());
            if (dto.getOriginalPrice() != null) ss.setOriginalPrice(dto.getOriginalPrice());
            if (dto.getBookingRule() != null) ss.setBookingRule(dto.getBookingRule());
            if (StringUtils.hasText(dto.getStatus())) ss.setStatus(dto.getStatus());
            ss.setValidFrom(dto.getValidFrom());
            ss.setValidTo(dto.getValidTo());
            ss.setUpdatedAt(OffsetDateTime.now());
            storeServiceMapper.updateById(ss);
        }
    }

    private ProductVO toProductVO(Product p, String brandName) {
        ProductVO vo = new ProductVO();
        vo.setId(p.getId());
        vo.setTenantId(p.getTenantId());
        vo.setMerchantId(p.getMerchantId());
        vo.setBrandId(p.getBrandId());
        vo.setBrandName(brandName);
        vo.setProductCode(p.getProductCode());
        vo.setName(p.getName());
        vo.setCategory(p.getCategory());
        vo.setDescription(p.getDescription());
        vo.setSellingPoints(fromJsonList(p.getSellingPoints()));
        vo.setStandardPrice(p.getStandardPrice());
        vo.setUnit(p.getUnit());
        vo.setImageUrl(p.getImageUrl());
        vo.setStatus(p.getStatus());
        vo.setCreatedAt(p.getCreatedAt());
        vo.setUpdatedAt(p.getUpdatedAt());
        return vo;
    }

    private ServiceVO toServiceVO(ServiceEntity s, String brandName) {
        ServiceVO vo = new ServiceVO();
        vo.setId(s.getId());
        vo.setTenantId(s.getTenantId());
        vo.setMerchantId(s.getMerchantId());
        vo.setBrandId(s.getBrandId());
        vo.setBrandName(brandName);
        vo.setServiceCode(s.getServiceCode());
        vo.setName(s.getName());
        vo.setCategory(s.getCategory());
        vo.setDuration(s.getDuration());
        vo.setDescription(s.getDescription());
        vo.setSellingPoints(fromJsonList(s.getSellingPoints()));
        vo.setStandardPrice(s.getStandardPrice());
        vo.setBookingNotice(s.getBookingNotice());
        vo.setImageUrl(s.getImageUrl());
        vo.setStatus(s.getStatus());
        vo.setCreatedAt(s.getCreatedAt());
        vo.setUpdatedAt(s.getUpdatedAt());
        return vo;
    }

    private Map<Long, String> getBrandNameMap(String tenantId, Long merchantId) {
        LambdaQueryWrapper<Brand> qw = new LambdaQueryWrapper<Brand>()
                .eq(Brand::getTenantId, tenantId)
                .eq(merchantId != null, Brand::getMerchantId, merchantId);
        List<Brand> brands = brandMapper.selectList(qw);
        return brands.stream().collect(Collectors.toMap(Brand::getId, Brand::getName, (k1, k2) -> k1));
    }

    private String getBrandName(String tenantId, Long brandId) {
        if (brandId == null) return null;
        Brand b = brandMapper.selectOne(
                new LambdaQueryWrapper<Brand>()
                        .eq(Brand::getTenantId, tenantId)
                        .eq(Brand::getId, brandId));
        return b != null ? b.getName() : null;
    }

    private String toJson(Object obj) {
        if (obj == null) return null;
        try {
            return objectMapper.writeValueAsString(obj);
        } catch (Exception e) {
            return "[]";
        }
    }

    private List<String> fromJsonList(String json) {
        if (!StringUtils.hasText(json)) return new ArrayList<>();
        try {
            return objectMapper.readValue(json, new TypeReference<List<String>>() {});
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }
}
