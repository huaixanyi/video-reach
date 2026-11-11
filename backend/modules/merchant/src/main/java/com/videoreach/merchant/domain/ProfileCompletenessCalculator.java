package com.videoreach.merchant.domain;

import org.springframework.util.StringUtils;
import java.util.ArrayList;
import java.util.List;

/**
 * 商家资料完整度评估计算器
 * 按照《商家管理子系统完整实现方案》规则：
 * 动态评估缺少品牌、缺少门店、缺少价格等并输出缺失项列表与改进指引
 */
public final class ProfileCompletenessCalculator {

    public record CalculationResult(int score, List<String> missingItems, String statusLevel) {}

    private ProfileCompletenessCalculator() {}

    public static CalculationResult calculate(Merchant merchant) {
        if (merchant == null) {
            return new CalculationResult(0, List.of("商家信息为空"), "POOR");
        }

        int score = 0;
        List<String> missing = new ArrayList<>();

        // 1. 品牌/经营名称 (15分)
        if (StringUtils.hasText(merchant.getBrandName())) {
            score += 15;
        } else {
            missing.add("缺少品牌名称（营销内容核心标识）");
        }

        // 2. 所属行业与细分分类 (15分)
        if (StringUtils.hasText(merchant.getIndustryCategory())) {
            score += 10;
            if (StringUtils.hasText(merchant.getIndustrySubCategory())) {
                score += 5;
            } else {
                missing.add("缺少行业细分定位（影响AI受众精准度）");
            }
        } else {
            missing.add("缺少主营行业分类");
        }

        // 3. 联系人与联系电话 (15分)
        if (StringUtils.hasText(merchant.getContactName()) && StringUtils.hasText(merchant.getContactPhone())) {
            score += 15;
        } else {
            missing.add("缺少有效联系人或联系电话");
        }

        // 4. 经营城市与地址 (15分)
        if (StringUtils.hasText(merchant.getCity()) && StringUtils.hasText(merchant.getAddress())) {
            score += 15;
        } else {
            missing.add("缺少经营所在城市或详细地址（影响本地生活门店定位）");
        }

        // 5. 商家经营简介 (15分)
        if (StringUtils.hasText(merchant.getDescription()) && merchant.getDescription().length() >= 20) {
            score += 15;
        } else {
            missing.add("缺少详细商家简介（建议20字以上，用于AI提取核心卖点）");
        }

        // 6. 品牌Logo (15分)
        if (StringUtils.hasText(merchant.getLogoUrl())) {
            score += 15;
        } else {
            missing.add("缺少高清品牌Logo（视频水印与片尾必备）");
        }

        // 7. 营业执照/统一信用代码 (10分)
        if (StringUtils.hasText(merchant.getBusinessLicenseNo())) {
            score += 10;
        } else {
            missing.add("缺少统一社会信用代码/营业执照认证");
        }

        String level = "EXCELLENT";
        if (score < 60) {
            level = "POOR";
        } else if (score < 85) {
            level = "GOOD";
        }

        return new CalculationResult(score, missing, level);
    }
}
