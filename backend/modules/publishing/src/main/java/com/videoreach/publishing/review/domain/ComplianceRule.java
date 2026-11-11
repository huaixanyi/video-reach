package com.videoreach.publishing.review.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

/**
 * 广告法与合规规则表实体 (rv_compliance_rule)
 */
@TableName("rv_compliance_rule")
public class ComplianceRule {

    @TableId(type = IdType.INPUT)
    private String id;

    private String ruleType; // AD_LAW_EXTREME, MEDICAL_CLAIM, PRICE_CONSISTENCY
    private String keyword;
    private String severity; // CRITICAL, WARNING, SUGGESTION
    private String replacementSuggestion;
    private String description;

    public ComplianceRule() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getRuleType() { return ruleType; }
    public void setRuleType(String ruleType) { this.ruleType = ruleType; }

    public String getKeyword() { return keyword; }
    public void setKeyword(String keyword) { this.keyword = keyword; }

    public String getSeverity() { return severity; }
    public void setSeverity(String severity) { this.severity = severity; }

    public String getReplacementSuggestion() { return replacementSuggestion; }
    public void setReplacementSuggestion(String replacementSuggestion) { this.replacementSuggestion = replacementSuggestion; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
