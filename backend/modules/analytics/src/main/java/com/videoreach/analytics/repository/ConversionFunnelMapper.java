package com.videoreach.analytics.repository;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.videoreach.analytics.domain.ConversionFunnel;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ConversionFunnelMapper extends BaseMapper<ConversionFunnel> {
}
