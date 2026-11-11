package com.videoreach.merchant.service;

import com.videoreach.merchant.dto.BrandVO;
import com.videoreach.merchant.dto.CreateBrandDTO;
import com.videoreach.merchant.dto.UpdateBrandDTO;

import java.util.List;

public interface BrandService {

    BrandVO createBrand(CreateBrandDTO dto);

    BrandVO updateBrand(Long id, UpdateBrandDTO dto);

    BrandVO getBrandById(Long id);

    List<BrandVO> listBrandsByMerchant(Long merchantId);

    void deleteBrand(Long id);
}
