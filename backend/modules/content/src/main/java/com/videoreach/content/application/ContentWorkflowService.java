package com.videoreach.content.application;

import com.videoreach.content.domain.script.Script;
import com.videoreach.content.domain.topic.Topic;
import com.videoreach.content.dto.CreateTopicDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContentWorkflowService {

    private final TopicApplicationService topicService;
    private final ScriptApplicationService scriptService;

    public ContentWorkflowService(TopicApplicationService topicService, ScriptApplicationService scriptService) {
        this.topicService = topicService;
        this.scriptService = scriptService;
    }

    public Script executeFullContentGeneration(String tenantId, CreateTopicDTO dto) {
        List<Topic> topics = topicService.generateTopics(tenantId, dto);
        Topic selected = topics.getFirst();
        return scriptService.generateScriptForTopic(tenantId, 1L, selected.getTitle());
    }
}
