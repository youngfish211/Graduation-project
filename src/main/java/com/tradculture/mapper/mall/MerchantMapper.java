package com.tradculture.mapper.mall;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.mall.Merchant;
import org.apache.ibatis.annotations.Mapper;

/**
 * 商家/匠人经营主体，资质审核独立于专家认证 Mapper（IO接口）。
 */
@Mapper
public interface MerchantMapper extends BaseMapper<Merchant> {
}
