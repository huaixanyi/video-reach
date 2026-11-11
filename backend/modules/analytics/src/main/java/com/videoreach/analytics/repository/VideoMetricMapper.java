package com.videoreach.analytics.repository;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.videoreach.analytics.domain.VideoMetric;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface VideoMetricMapper extends BaseMapper<VideoMetric> {
}
