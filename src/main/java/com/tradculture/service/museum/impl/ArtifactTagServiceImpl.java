package com.tradculture.service.museum.impl;

import com.tradculture.dao.museum.ArtifactTagDao;
import com.tradculture.entity.museum.ArtifactTag;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.museum.ArtifactTagService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 器型/纹饰/材质/工艺标签 业务服务实现。
 */
@Service
public class ArtifactTagServiceImpl extends BaseServiceImpl<ArtifactTagDao, ArtifactTag> implements ArtifactTagService {

    @Override
    public ArtifactTag getByTagName(String tagName) {
        return baseDao.getByTagName(tagName);
    }
}