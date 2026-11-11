package com.videoreach.publishing.repository;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.videoreach.publishing.domain.PublishLog;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface PublishLogMapper extends BaseMapper<PublishLog> {
}
