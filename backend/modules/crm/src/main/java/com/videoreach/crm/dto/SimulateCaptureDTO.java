package com.videoreach.crm.dto;

import jakarta.validation.constraints.NotBlank;

/**
 * 模拟公域意向评论实时捕获请求DTO
 */
public class SimulateCaptureDTO {

    @NotBlank(message = "渠道不能为空")
    private String channel; // DOUYIN / XIAOHONGSHU / CHANNELS

    @NotBlank(message = "客户昵称不能为空")
    private String customerName;

    @NotBlank(message = "联系电话不能为空")
    private String customerPhone;

    @NotBlank(message = "评论/私信内容不能为空")
    private String content;

    private Long videoId;
    private String videoTitle;

    public SimulateCaptureDTO() {}

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerPhone() {
        return customerPhone;
    }

    public void setCustomerPhone(String customerPhone) {
        this.customerPhone = customerPhone;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Long getVideoId() {
        return videoId;
    }

    public void setVideoId(Long videoId) {
        this.videoId = videoId;
    }

    public String getVideoTitle() {
        return videoTitle;
    }

    public void setVideoTitle(String videoTitle) {
        this.videoTitle = videoTitle;
    }
}
