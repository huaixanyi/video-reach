package com.videoreach.knowledge.dto;

import jakarta.validation.constraints.NotBlank;

public class CreateKnowledgeDocumentDTO {

    private Long merchantId; // 可选，为空为平台级通用行业知识

    @NotBlank(message = "行业代码不能为空")
    private String industryCode;

    @NotBlank(message = "知识文档标题不能为空")
    private String title;

    private String category; // INDUSTRY_STANDARD, MARKETING_PLAYBOOK, FAQ, PRODUCT_SPECS

    @NotBlank(message = "文档正文内容不能为空")
    private String content;

    public CreateKnowledgeDocumentDTO() {}

    public Long getMerchantId() { return merchantId; }
    public void setMerchantId(Long merchantId) { this.merchantId = merchantId; }
    public String getIndustryCode() { return industryCode; }
    public void setIndustryCode(String industryCode) { this.industryCode = industryCode; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
}
