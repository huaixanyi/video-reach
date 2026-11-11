package com.videoreach.publishing.review.dto;

import java.io.Serializable;

public class ComplianceRuleVO implements Serializable {

    private String id;
    private String ruleType;
    private String ruleTypeLabel;
    private String keyword;
    private String severity;
    private String replacementSuggestion;
    private String description;

    public ComplianceRuleVO() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getRuleType() { return ruleType; }
    public void setRuleType(String ruleType) { this.ruleType = ruleType; }

    public String getRuleTypeLabel() { return ruleTypeLabel; }
    public void setRuleTypeLabel(String ruleTypeLabel) { this.ruleTypeLabel = ruleTypeLabel; }

    public String getKeyword() { return keyword; }
    public void setKeyword(String keyword) { this.keyword = keyword; }

    public String getSeverity() { return severity; }
    public void setSeverity(String severity) { this.severity = severity; }

    public String getReplacementSuggestion() { return replacementSuggestion; }
    public void setReplacementSuggestion(String replacementSuggestion) { this.replacementSuggestion = replacementSuggestion; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
