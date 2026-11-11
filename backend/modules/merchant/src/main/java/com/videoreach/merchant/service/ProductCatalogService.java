package com.videoreach.merchant.service;

import com.videoreach.merchant.dto.CreateProductDTO;
import com.videoreach.merchant.dto.CreateServiceDTO;
import com.videoreach.merchant.dto.ProductVO;
import com.videoreach.merchant.dto.ServiceVO;
import com.videoreach.merchant.dto.StorePriceOverrideDTO;
import java.util.List;

public interface ProductCatalogService {

    List<ProductVO> listProducts(Long merchantId, Long brandId, Long storeId);

    ProductVO createProduct(CreateProductDTO dto);

    ProductVO updateProduct(Long id, CreateProductDTO dto);

    List<ServiceVO> listServices(Long merchantId, Long brandId, Long storeId);

    ServiceVO createService(CreateServiceDTO dto);

    ServiceVO updateService(Long id, CreateServiceDTO dto);

    void setStoreProductPrice(StorePriceOverrideDTO dto);

    void setStoreServicePrice(StorePriceOverrideDTO dto);
}
