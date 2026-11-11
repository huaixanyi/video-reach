package com.videoreach.content.repository;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.videoreach.content.domain.topic.Topic;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.Map;

@Mapper
public interface TopicMapper extends BaseMapper<Topic> {

    @Update("""
        UPDATE ct_topic
        SET embedding = #{embedding}::vector, updated_at = CURRENT_TIMESTAMP
        WHERE id = #{id}
    """)
    int updateEmbedding(@Param("id") Long id, @Param("embedding") String embedding);

    @Select("""
        SELECT id, title, hook, (1 - (embedding <=> #{embedding}::vector)) AS similarity
        FROM ct_topic
        WHERE tenant_id = #{tenantId}
          AND embedding IS NOT NULL
        ORDER BY embedding <=> #{embedding}::vector ASC
        LIMIT 1
    """)
    Map<String, Object> findMostSimilarTopic(@Param("tenantId") String tenantId, @Param("embedding") String embedding);
}
