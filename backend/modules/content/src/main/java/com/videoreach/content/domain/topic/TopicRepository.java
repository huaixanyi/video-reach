package com.videoreach.content.domain.topic;

import java.util.List;
import java.util.Optional;

public interface TopicRepository {

    Topic save(Topic topic);

    Optional<Topic> findById(Long id);

    List<Topic> findByTenantId(String tenantId);
}
