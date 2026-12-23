package com.tradculture.mapper.message;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.message.PushPreference;
import org.apache.ibatis.annotations.Mapper;

/**
 * 按商品/活动/文化资讯等类别管理推送偏好 Mapper（IO接口）。
 */
@Mapper
public interface PushPreferenceMapper extends BaseMapper<PushPreference> {
}
