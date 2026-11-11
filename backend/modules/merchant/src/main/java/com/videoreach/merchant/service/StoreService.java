package com.videoreach.merchant.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.videoreach.merchant.dto.CreateStoreDTO;
import com.videoreach.merchant.dto.StoreQueryDTO;
import com.videoreach.merchant.dto.StoreVO;
import com.videoreach.merchant.dto.UpdateStoreDTO;

import java.util.List;

public interface StoreService {

    StoreVO createStore(CreateStoreDTO dto);

    StoreVO updateStore(Long id, UpdateStoreDTO dto);

    StoreVO changeStatus(Long id, String status);

    StoreVO getStoreById(Long id);

    Page<StoreVO> pageStores(StoreQueryDTO query);

    List<StoreVO> listStoresByMerchant(Long merchantId);

    void deleteStore(Long id);
}
