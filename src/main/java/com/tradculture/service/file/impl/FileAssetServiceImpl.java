package com.tradculture.service.file.impl;

import com.tradculture.dao.file.FileAssetDao;
import com.tradculture.entity.file.FileAsset;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.file.FileAssetService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 统一文件元数据，文件本体存对象存储 业务服务实现。
 */
@Service
public class FileAssetServiceImpl extends BaseServiceImpl<FileAssetDao, FileAsset> implements FileAssetService {

    @Override
    public List<FileAsset> listByOwnerUserId(Long ownerUserId) {
        return baseDao.listByOwnerUserId(ownerUserId);
    }

    @Override
    public FileAsset getByStorageKey(String storageKey) {
        return baseDao.getByStorageKey(storageKey);
    }

    @Override
    public List<FileAsset> listByStatus(Integer status) {
        return baseDao.listByStatus(status);
    }
}