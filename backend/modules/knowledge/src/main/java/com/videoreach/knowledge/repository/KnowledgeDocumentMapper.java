package com.videoreach.knowledge.repository;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.videoreach.knowledge.domain.KnowledgeDocument;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface KnowledgeDocumentMapper extends BaseMapper<KnowledgeDocument> {
}
