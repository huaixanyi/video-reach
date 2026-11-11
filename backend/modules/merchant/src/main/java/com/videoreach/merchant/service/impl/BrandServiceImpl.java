package com.videoreach.merchant.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.videoreach.common.core.exception.BusinessException;
import com.videoreach.common.web.context.TenantContext;
import com.videoreach.merchant.domain.Brand;
import com.videoreach.merchant.dto.BrandVO;
import com.videoreach.merchant.dto.CreateBrandDTO;
import com.videoreach.merchant.dto.UpdateBrandDTO;
import com.videoreach.merchant.repository.BrandMapper;
import com.videoreach.merchant.service.BrandService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class BrandServiceImpl implements BrandService {

    private final BrandMapper brandMapper;
    private final ObjectMapper objectMapper;

    public BrandServiceImpl(BrandMapper brandMapper, ObjectMapper objectMapper) {
        this.brandMapper = brandMapper;
        this.objectMapper = objectMapper;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public BrandVO createBrand(CreateBrandDTO dto) {
        String tenantId = TenantContext.getTenantId();

        Brand brand = new Brand();
        brand.setTenantId(tenantId);
        brand.setMerchantId(dto.getMerchantId());
        brand.setBrandCode("BRD-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        brand.setName(dto.getName());
        brand.setSlogan(dto.getSlogan());
        brand.setPositioning(dto.getPositioning());
        brand.setBrandStory(dto.getBrandStory());
        brand.setToneVoice(StringUtils.hasText(dto.getToneVoice()) ? dto.getToneVoice() : "PROFESSIONAL");
        brand.setPrimaryColor(StringUtils.hasText(dto.getPrimaryColor()) ? dto.getPrimaryColor() : "#7C3AED");
        brand.setSecondaryColor(StringUtils.hasText(dto.getSecondaryColor()) ? dto.getSecondaryColor() : "#4F46E5");
        brand.setLogoLightUrl(dto.getLogoLightUrl());
        brand.setLogoDarkUrl(dto.getLogoDarkUrl());
        brand.setWatermarkRule(StringUtils.hasText(dto.getWatermarkRule()) ? dto.getWatermarkRule() : "TOP_RIGHT");
        brand.setRecommendedWords(toJson(dto.getRecommendedWords()));
        brand.setForbiddenWords(toJson(dto.getForbiddenWords()));
        brand.setStatus("ACTIVE");
        brand.setIsDeleted(0);
        brand.setCreatedAt(OffsetDateTime.now());
        brand.setUpdatedAt(OffsetDateTime.now());

        brandMapper.insert(brand);
        return toVO(brand);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public BrandVO updateBrand(Long id, UpdateBrandDTO dto) {
        Brand brand = getBrandEntity(id);

        if (dto.getName() != null) brand.setName(dto.getName());
        if (dto.getSlogan() != null) brand.setSlogan(dto.getSlogan());
        if (dto.getPositioning() != null) brand.setPositioning(dto.getPositioning());
        if (dto.getBrandStory() != null) brand.setBrandStory(dto.getBrandStory());
        if (dto.getToneVoice() != null) brand.setToneVoice(dto.getToneVoice());
        if (dto.getPrimaryColor() != null) brand.setPrimaryColor(dto.getPrimaryColor());
        if (dto.getSecondaryColor() != null) brand.setSecondaryColor(dto.getSecondaryColor());
        if (dto.getLogoLightUrl() != null) brand.setLogoLightUrl(dto.getLogoLightUrl());
        if (dto.getLogoDarkUrl() != null) brand.setLogoDarkUrl(dto.getLogoDarkUrl());
        if (dto.getWatermarkRule() != null) brand.setWatermarkRule(dto.getWatermarkRule());
        if (dto.getRecommendedWords() != null) brand.setRecommendedWords(toJson(dto.getRecommendedWords()));
        if (dto.getForbiddenWords() != null) brand.setForbiddenWords(toJson(dto.getForbiddenWords()));
        if (dto.getStatus() != null) brand.setStatus(dto.getStatus());

        brand.setUpdatedAt(OffsetDateTime.now());
        brandMapper.updateById(brand);
        return toVO(brand);
    }

    @Override
    public BrandVO getBrandById(Long id) {
        return toVO(getBrandEntity(id));
    }

    @Override
    public List<BrandVO> listBrandsByMerchant(Long merchantId) {
        String tenantId = TenantContext.getTenantId();
        LambdaQueryWrapper<Brand> wrapper = new LambdaQueryWrapper<Brand>()
                .eq(Brand::getTenantId, tenantId)
                .eq(Brand::getIsDeleted, 0);

        if (merchantId != null && merchantId > 0) {
            wrapper.eq(Brand::getMerchantId, merchantId);
        }
        wrapper.orderByDesc(Brand::getCreatedAt);

        return brandMapper.selectList(wrapper).stream()
                .map(this::toVO)
                .toList();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteBrand(Long id) {
        Brand brand = getBrandEntity(id);
        brand.setIsDeleted(1);
        brand.setUpdatedAt(OffsetDateTime.now());
        brandMapper.updateById(brand);
    }

    private Brand getBrandEntity(Long id) {
        String tenantId = TenantContext.getTenantId();
        Brand brand = brandMapper.selectOne(new LambdaQueryWrapper<Brand>()
                .eq(Brand::getId, id)
                .eq(Brand::getTenantId, tenantId)
                .eq(Brand::getIsDeleted, 0));
        if (brand == null) {
            throw new BusinessException(404, "品牌不存在或已删除");
        }
        return brand;
    }

    private BrandVO toVO(Brand b) {
        BrandVO vo = new BrandVO();
        vo.setId(b.getId());
        vo.setTenantId(b.getTenantId());
        vo.setMerchantId(b.getMerchantId());
        vo.setBrandCode(b.getBrandCode());
        vo.setName(b.getName());
        vo.setSlogan(b.getSlogan());
        vo.setPositioning(b.getPositioning());
        vo.setBrandStory(b.getBrandStory());
        vo.setToneVoice(b.getToneVoice());
        vo.setPrimaryColor(b.getPrimaryColor());
        vo.setSecondaryColor(b.getSecondaryColor());
        vo.setLogoLightUrl(b.getLogoLightUrl());
        vo.setLogoDarkUrl(b.getLogoDarkUrl());
        vo.setWatermarkRule(b.getWatermarkRule());
        vo.setRecommendedWords(fromJson(b.getRecommendedWords()));
        vo.setForbiddenWords(fromJson(b.getForbiddenWords()));
        vo.setStatus(b.getStatus());
        vo.setCreatedAt(b.getCreatedAt());
        vo.setUpdatedAt(b.getUpdatedAt());
        return vo;
    }

    private String toJson(List<String> list) {
        if (list == null) return "[]";
        try {
            return objectMapper.writeValueAsString(list);
        } catch (Exception e) {
            return "[]";
        }
    }

    private List<String> fromJson(String json) {
        if (!StringUtils.hasText(json)) return new ArrayList<>();
        try {
            return objectMapper.readValue(json, new TypeReference<List<String>>() {});
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }
}
