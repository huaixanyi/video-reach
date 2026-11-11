package com.videoreach.merchant.service;

import com.videoreach.merchant.dto.AudienceProfileVO;
import com.videoreach.merchant.dto.CampaignVO;
import com.videoreach.merchant.dto.CreateAudienceProfileDTO;
import com.videoreach.merchant.dto.CreateCampaignDTO;
import java.util.List;

public interface MarketingStrategyService {

    List<AudienceProfileVO> listAudienceProfiles(Long merchantId, Long brandId);

    AudienceProfileVO createAudienceProfile(CreateAudienceProfileDTO dto);

    AudienceProfileVO updateAudienceProfile(Long id, CreateAudienceProfileDTO dto);

    void deleteAudienceProfile(Long id);

    List<CampaignVO> listCampaigns(Long merchantId, Long brandId, Long storeId, Boolean onlyActive);

    CampaignVO createCampaign(CreateCampaignDTO dto);

    void updateCampaignStatus(Long id, String status);
}
