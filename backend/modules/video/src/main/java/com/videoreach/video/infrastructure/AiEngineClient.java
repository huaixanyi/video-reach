package com.videoreach.video.infrastructure;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.time.Duration;
import java.util.Collections;
import java.util.List;
import java.util.Map;

@Component
public class AiEngineClient {

    private static final Logger log = LoggerFactory.getLogger(AiEngineClient.class);

    private final RestTemplate restTemplate;
    private final String baseUrl;

    public AiEngineClient(
            RestTemplateBuilder builder,
            @Value("${ai-engine.base-url:http://localhost:8002}") String baseUrl) {
        this.restTemplate = builder
                .setConnectTimeout(Duration.ofSeconds(5))
                .setReadTimeout(Duration.ofSeconds(30))
                .build();
        this.baseUrl = baseUrl.endsWith("/") ? baseUrl.substring(0, baseUrl.length() - 1) : baseUrl;
    }

    public Map<String, Object> triggerRender(Map<String, Object> reqPayload) {
        String url = baseUrl + "/api/v1/ai/videos/render";
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<Map<String, Object>> entity = new HttpEntity<>(reqPayload, headers);
            ResponseEntity<Map> response = restTemplate.postForEntity(url, entity, Map.class);
            return response.getBody();
        } catch (Exception e) {
            log.error("Failed to trigger video render on AI engine: {}", e.getMessage(), e);
            throw new RuntimeException("调用视频渲染引擎失败: " + e.getMessage());
        }
    }

    public Map<String, Object> getRenderStatus(String taskId) {
        String url = baseUrl + "/api/v1/ai/videos/status/" + taskId;
        try {
            ResponseEntity<Map> response = restTemplate.getForEntity(url, Map.class);
            return response.getBody();
        } catch (Exception e) {
            log.warn("Failed to get render status for task {}: {}", taskId, e.getMessage());
            return null;
        }
    }

    @SuppressWarnings("unchecked")
    public List<Map<String, Object>> listVoices() {
        String url = baseUrl + "/api/v1/ai/videos/voices";
        try {
            ResponseEntity<List> response = restTemplate.getForEntity(url, List.class);
            return response.getBody();
        } catch (Exception e) {
            log.warn("Failed to list voices from AI engine: {}", e.getMessage());
            return Collections.emptyList();
        }
    }

    @SuppressWarnings("unchecked")
    public List<Map<String, Object>> listBgms() {
        String url = baseUrl + "/api/v1/ai/videos/bgms";
        try {
            ResponseEntity<List> response = restTemplate.getForEntity(url, List.class);
            return response.getBody();
        } catch (Exception e) {
            log.warn("Failed to list bgms from AI engine: {}", e.getMessage());
            return Collections.emptyList();
        }
    }
}
