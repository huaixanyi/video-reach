package com.videoreach.content.dto;

public class CreateTopicDTO {

    private String industry;
    private String prompt;
    private String targetAudience;

    public CreateTopicDTO() {}

    public CreateTopicDTO(String industry, String prompt, String targetAudience) {
        this.industry = industry;
        this.prompt = prompt;
        this.targetAudience = targetAudience;
    }

    public String getIndustry() { return industry; }
    public void setIndustry(String industry) { this.industry = industry; }

    public String getPrompt() { return prompt; }
    public void setPrompt(String prompt) { this.prompt = prompt; }

    public String getTargetAudience() { return targetAudience; }
    public void setTargetAudience(String targetAudience) { this.targetAudience = targetAudience; }
}
