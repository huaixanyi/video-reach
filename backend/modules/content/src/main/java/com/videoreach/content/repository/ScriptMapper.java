package com.videoreach.content.repository;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.videoreach.content.domain.script.Script;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ScriptMapper extends BaseMapper<Script> {
}
