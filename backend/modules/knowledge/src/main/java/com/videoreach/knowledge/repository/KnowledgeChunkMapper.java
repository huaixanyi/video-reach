package com.videoreach.knowledge.repository;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.videoreach.knowledge.domain.KnowledgeChunk;
import com.videoreach.knowledge.dto.KnowledgeChunkVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface KnowledgeChunkMapper extends BaseMapper<KnowledgeChunk> {

    @Select("""
        <script>
        SELECT 
            c.id, c.tenant_id AS tenantId, c.doc_id AS docId, c.industry_code AS industryCode, 
            c.chunk_index AS chunkIndex, c.chunk_content AS chunkContent, 
            c.token_count AS tokenCount, c.metadata::text AS metadata, c.created_at AS createdAt,
            d.title AS docTitle,
            ROUND((1 - (c.embedding &lt;=&gt; #{vectorStr}::vector))::numeric, 4) AS similarityScore
        FROM knowledge_chunk c
        LEFT JOIN knowledge_document d ON c.doc_id = d.id
        WHERE c.tenant_id = #{tenantId}
        <if test="industryCode != null and industryCode != ''">
            AND c.industry_code = #{industryCode}
        </if>
        ORDER BY c.embedding &lt;=&gt; #{vectorStr}::vector ASC
        LIMIT #{topK}
        </script>
        """)
    List<KnowledgeChunkVO> searchSimilarChunks(
            @Param("tenantId") String tenantId,
            @Param("industryCode") String industryCode,
            @Param("vectorStr") String vectorStr,
            @Param("topK") int topK);
}
