package com.videoreach.publishing.review.repository;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.videoreach.publishing.review.domain.AuditLog;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface AuditLogMapper extends BaseMapper<AuditLog> {
}
