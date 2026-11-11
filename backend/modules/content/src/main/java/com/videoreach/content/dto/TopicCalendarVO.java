package com.videoreach.content.dto;

import java.util.ArrayList;
import java.util.List;

public class TopicCalendarVO {

    private String date;        // 格式: YYYY-MM-DD
    private String dayOfWeek;   // 周一, 周二...
    private Integer topicCount;
    private List<TopicVO> topics = new ArrayList<>();

    public TopicCalendarVO() {}

    public TopicCalendarVO(String date, String dayOfWeek) {
        this.date = date;
        this.dayOfWeek = dayOfWeek;
        this.topicCount = 0;
    }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getDayOfWeek() { return dayOfWeek; }
    public void setDayOfWeek(String dayOfWeek) { this.dayOfWeek = dayOfWeek; }

    public Integer getTopicCount() { return topicCount; }
    public void setTopicCount(Integer topicCount) { this.topicCount = topicCount; }

    public List<TopicVO> getTopics() { return topics; }
    public void setTopics(List<TopicVO> topics) {
        this.topics = topics;
        this.topicCount = topics != null ? topics.size() : 0;
    }
}
