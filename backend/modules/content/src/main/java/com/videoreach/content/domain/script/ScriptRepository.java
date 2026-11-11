package com.videoreach.content.domain.script;

import java.util.Optional;

public interface ScriptRepository {

    Script save(Script script);

    Optional<Script> findById(Long id);

    Optional<Script> findByTopicId(Long topicId);
}
