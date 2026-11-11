package com.videoreach.merchant.repository;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.videoreach.merchant.domain.Merchant;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface MerchantMapper extends BaseMapper<Merchant> {
}
