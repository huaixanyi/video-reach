package com.videoreach.merchant.repository;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.videoreach.merchant.domain.ServiceEntity;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ServiceMapper extends BaseMapper<ServiceEntity> {
}
