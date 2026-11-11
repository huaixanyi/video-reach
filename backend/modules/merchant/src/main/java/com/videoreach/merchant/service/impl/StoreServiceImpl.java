package com.videoreach.merchant.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.videoreach.common.core.exception.BusinessException;
import com.videoreach.common.web.context.TenantContext;
import com.videoreach.merchant.domain.Brand;
import com.videoreach.merchant.domain.Store;
import com.videoreach.merchant.dto.CreateStoreDTO;
import com.videoreach.merchant.dto.StoreQueryDTO;
import com.videoreach.merchant.dto.StoreVO;
import com.videoreach.merchant.dto.UpdateStoreDTO;
import com.videoreach.merchant.repository.BrandMapper;
import com.videoreach.merchant.repository.StoreMapper;
import com.videoreach.merchant.service.StoreService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class StoreServiceImpl implements StoreService {

    private final StoreMapper storeMapper;
    private final BrandMapper brandMapper;

    public StoreServiceImpl(StoreMapper storeMapper, BrandMapper brandMapper) {
        this.storeMapper = storeMapper;
        this.brandMapper = brandMapper;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public StoreVO createStore(CreateStoreDTO dto) {
        String tenantId = TenantContext.getTenantId();

        Store store = new Store();
        store.setTenantId(tenantId);
        store.setMerchantId(dto.getMerchantId());
        store.setBrandId(dto.getBrandId());
        store.setStoreCode("STR-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        store.setStoreName(dto.getStoreName());
        store.setStoreType(StringUtils.hasText(dto.getStoreType()) ? dto.getStoreType() : "DIRECT");
        store.setCountryCode(StringUtils.hasText(dto.getCountryCode()) ? dto.getCountryCode() : "CN");
        store.setCity(dto.getCity());
        store.setDistrict(dto.getDistrict());
        store.setAddress(dto.getAddress());
        store.setLongitude(dto.getLongitude());
        store.setLatitude(dto.getLatitude());
        store.setTimezone(StringUtils.hasText(dto.getTimezone()) ? dto.getTimezone() : "Asia/Shanghai");
        store.setContactPhone(dto.getContactPhone());
        store.setContactManager(dto.getContactManager());
        store.setBusinessHours(StringUtils.hasText(dto.getBusinessHours()) ? dto.getBusinessHours() : "{\"openTime\":\"10:00\",\"closeTime\":\"22:00\",\"days\":[\"1\",\"2\",\"3\",\"4\",\"5\",\"6\",\"7\"]}");
        store.setSpecialHoursNote(dto.getSpecialHoursNote());
        store.setStatus("OPENING");
        store.setIsDeleted(0);
        store.setCreatedAt(OffsetDateTime.now());
        store.setUpdatedAt(OffsetDateTime.now());

        storeMapper.insert(store);
        return toVO(store);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public StoreVO updateStore(Long id, UpdateStoreDTO dto) {
        Store store = getStoreEntity(id);

        if (dto.getBrandId() != null) store.setBrandId(dto.getBrandId());
        if (dto.getStoreName() != null) store.setStoreName(dto.getStoreName());
        if (dto.getStoreType() != null) store.setStoreType(dto.getStoreType());
        if (dto.getCountryCode() != null) store.setCountryCode(dto.getCountryCode());
        if (dto.getCity() != null) store.setCity(dto.getCity());
        if (dto.getDistrict() != null) store.setDistrict(dto.getDistrict());
        if (dto.getAddress() != null) store.setAddress(dto.getAddress());
        if (dto.getLongitude() != null) store.setLongitude(dto.getLongitude());
        if (dto.getLatitude() != null) store.setLatitude(dto.getLatitude());
        if (dto.getTimezone() != null) store.setTimezone(dto.getTimezone());
        if (dto.getContactPhone() != null) store.setContactPhone(dto.getContactPhone());
        if (dto.getContactManager() != null) store.setContactManager(dto.getContactManager());
        if (dto.getBusinessHours() != null) store.setBusinessHours(dto.getBusinessHours());
        if (dto.getSpecialHoursNote() != null) store.setSpecialHoursNote(dto.getSpecialHoursNote());
        if (dto.getStatus() != null) store.setStatus(dto.getStatus());

        store.setUpdatedAt(OffsetDateTime.now());
        storeMapper.updateById(store);
        return toVO(store);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public StoreVO changeStatus(Long id, String status) {
        Store store = getStoreEntity(id);
        store.setStatus(status);
        store.setUpdatedAt(OffsetDateTime.now());
        storeMapper.updateById(store);
        return toVO(store);
    }

    @Override
    public StoreVO getStoreById(Long id) {
        return toVO(getStoreEntity(id));
    }

    @Override
    public Page<StoreVO> pageStores(StoreQueryDTO query) {
        String tenantId = TenantContext.getTenantId();
        Page<Store> page = new Page<>(query.getPage(), query.getSize());

        LambdaQueryWrapper<Store> wrapper = new LambdaQueryWrapper<Store>()
                .eq(Store::getTenantId, tenantId)
                .eq(Store::getIsDeleted, 0);

        if (query.getMerchantId() != null && query.getMerchantId() > 0) {
            wrapper.eq(Store::getMerchantId, query.getMerchantId());
        }

        if (query.getBrandId() != null && query.getBrandId() > 0) {
            wrapper.eq(Store::getBrandId, query.getBrandId());
        }

        if (StringUtils.hasText(query.getKeyword())) {
            wrapper.and(w -> w.like(Store::getStoreName, query.getKeyword())
                    .or().like(Store::getStoreCode, query.getKeyword())
                    .or().like(Store::getAddress, query.getKeyword()));
        }

        if (StringUtils.hasText(query.getCity())) {
            wrapper.eq(Store::getCity, query.getCity());
        }

        if (StringUtils.hasText(query.getStatus())) {
            wrapper.eq(Store::getStatus, query.getStatus());
        }

        wrapper.orderByDesc(Store::getCreatedAt);

        Page<Store> storePage = storeMapper.selectPage(page, wrapper);
        Page<StoreVO> voPage = new Page<>(storePage.getCurrent(), storePage.getSize(), storePage.getTotal());
        voPage.setRecords(storePage.getRecords().stream().map(this::toVO).toList());
        return voPage;
    }

    @Override
    public List<StoreVO> listStoresByMerchant(Long merchantId) {
        String tenantId = TenantContext.getTenantId();
        LambdaQueryWrapper<Store> wrapper = new LambdaQueryWrapper<Store>()
                .eq(Store::getTenantId, tenantId)
                .eq(Store::getIsDeleted, 0);

        if (merchantId != null && merchantId > 0) {
            wrapper.eq(Store::getMerchantId, merchantId);
        }
        wrapper.orderByDesc(Store::getCreatedAt);

        return storeMapper.selectList(wrapper).stream()
                .map(this::toVO)
                .toList();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteStore(Long id) {
        Store store = getStoreEntity(id);
        store.setIsDeleted(1);
        store.setUpdatedAt(OffsetDateTime.now());
        storeMapper.updateById(store);
    }

    private Store getStoreEntity(Long id) {
        String tenantId = TenantContext.getTenantId();
        Store store = storeMapper.selectOne(new LambdaQueryWrapper<Store>()
                .eq(Store::getId, id)
                .eq(Store::getTenantId, tenantId)
                .eq(Store::getIsDeleted, 0));
        if (store == null) {
            throw new BusinessException(404, "门店不存在或已注销");
        }
        return store;
    }

    private StoreVO toVO(Store s) {
        StoreVO vo = new StoreVO();
        vo.setId(s.getId());
        vo.setTenantId(s.getTenantId());
        vo.setMerchantId(s.getMerchantId());
        vo.setBrandId(s.getBrandId());
        vo.setStoreCode(s.getStoreCode());
        vo.setStoreName(s.getStoreName());
        vo.setStoreType(s.getStoreType());
        vo.setCountryCode(s.getCountryCode());
        vo.setCity(s.getCity());
        vo.setDistrict(s.getDistrict());
        vo.setAddress(s.getAddress());
        vo.setLongitude(s.getLongitude());
        vo.setLatitude(s.getLatitude());
        vo.setTimezone(s.getTimezone());
        vo.setContactPhone(s.getContactPhone());
        vo.setContactManager(s.getContactManager());
        vo.setBusinessHours(s.getBusinessHours());
        vo.setSpecialHoursNote(s.getSpecialHoursNote());
        vo.setStatus(s.getStatus());
        vo.setCreatedAt(s.getCreatedAt());
        vo.setUpdatedAt(s.getUpdatedAt());

        if (s.getBrandId() != null) {
            Brand brand = brandMapper.selectById(s.getBrandId());
            if (brand != null) {
                vo.setBrandName(brand.getName());
            }
        }

        return vo;
    }
}
