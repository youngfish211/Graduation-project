package com.tradculture.dao.file.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.file.FileAssetDao;
import com.tradculture.entity.file.FileAsset;
import com.tradculture.mapper.file.FileAssetMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 统一文件元数据，文件本体存对象存储 数据访问实现。
 */
@Repository
public class FileAssetDaoImpl extends BaseDaoImpl<FileAssetMapper, FileAsset> implements FileAssetDao {

    /**
     * 根据 owner_user_id 查询列表。
     */
    @Override
    public List<FileAsset> listByOwnerUserId(Long ownerUserId) {
        return list(new LambdaQueryWrapper<FileAsset>()
                            .eq(FileAsset::getOwnerUserId, ownerUserId));
    }

    /**
     * 根据 storage_key 查询单条记录。
     */
    @Override
    public FileAsset getByStorageKey(String storageKey) {
        return getOne(new LambdaQueryWrapper<FileAsset>()
                            .eq(FileAsset::getStorageKey, storageKey), false);
    }

    /**
     * 根据状态查询列表。
     */
    @Override
    public List<FileAsset> listByStatus(Integer status) {
        return list(new LambdaQueryWrapper<FileAsset>()
                            .eq(FileAsset::getStatus, status));
    }
}