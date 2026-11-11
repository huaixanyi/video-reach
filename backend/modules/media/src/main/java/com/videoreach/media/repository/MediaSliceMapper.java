package com.videoreach.media.repository;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.videoreach.media.domain.MediaSlice;
import com.videoreach.media.dto.MediaSliceMatchVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface MediaSliceMapper extends BaseMapper<MediaSlice> {

    @Update("""
        UPDATE md_media_slice
        SET embedding = #{embedding}::vector
        WHERE id = #{id}
    """)
    int updateEmbedding(@Param("id") Long id, @Param("embedding") String embedding);

    @Select("""
        SELECT
            s.id,
            s.media_id AS mediaId,
            s.slice_index AS sliceIndex,
            s.start_time AS startTime,
            s.end_time AS endTime,
            s.duration,
            s.keyframe_url AS keyframeUrl,
            s.scene_label AS sceneLabel,
            s.shot_type AS shotType,
            s.description,
            (s.embedding <=> #{embedding}::vector) AS distance,
            m.file_name AS fileName,
            m.file_url AS fileUrl
        FROM md_media_slice s
        JOIN md_media_asset m ON s.media_id = m.id
        WHERE m.tenant_id = #{tenantId}
        ORDER BY distance ASC
        LIMIT #{limit}
    """)
    List<MediaSliceMatchVO> searchMatchingSlices(
            @Param("tenantId") String tenantId,
            @Param("embedding") String embedding,
            @Param("limit") int limit
    );
}
