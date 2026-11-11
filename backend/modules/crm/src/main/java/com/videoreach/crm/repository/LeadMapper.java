package com.videoreach.crm.repository;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.videoreach.crm.domain.Lead;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface LeadMapper extends BaseMapper<Lead> {
}
