package com.videoreach.billing.repository;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.videoreach.billing.domain.TenantSubscription;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface TenantSubscriptionMapper extends BaseMapper<TenantSubscription> {
}
