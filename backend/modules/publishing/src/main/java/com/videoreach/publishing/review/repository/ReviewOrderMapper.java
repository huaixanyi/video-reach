package com.videoreach.publishing.review.repository;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.videoreach.publishing.review.domain.ReviewOrder;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ReviewOrderMapper extends BaseMapper<ReviewOrder> {
}
