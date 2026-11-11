package com.videoreach.media.repository;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.videoreach.media.domain.MediaAsset;
import com.videoreach.media.dto.MediaAssetMatchVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface MediaAssetMapper extends BaseMapper<MediaAsset> {

    @Update("""
        UPDATE md_media_asset
        SET embedding = #{embedding}::vector, updated_at = CURRENT_TIMESTAMP
        WHERE id = #{id}
    """)
    int updateEmbedding(@Param("id") String id, @Param("embedding") String embedding);

    @Select("""
        <script>
        SELECT
            m.id,
            m.file_name AS fileName,
            m.file_url AS fileUrl,
            m.thumbnail_url AS thumbnailUrl,
            m.primary_category AS primaryCategory,
            m.duration,
            CONCAT(m.width, 'x', m.height) AS resolution,
            (m.embedding &lt;=&gt; #{embedding}::vector) AS distance
        FROM md_media_asset m
        WHERE m.tenant_id = #{tenantId}
        <if test="category != null and category != ''">
          AND m.primary_category = #{category}
        </if>
        ORDER BY distance ASC
        LIMIT #{limit}
        </script>
    """)
    List<MediaAssetMatchVO> searchMatchingAssets(
            @Param("tenantId") String tenantId,
            @Param("embedding") String embedding,
            @Param("category") String category,
            @Param("limit") int limit
    );
}
