package com.videoreach.billing.repository;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.videoreach.billing.domain.RechargeOrder;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface RechargeOrderMapper extends BaseMapper<RechargeOrder> {
}
