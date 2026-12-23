package com.tradculture.dao.file;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.file.FileAsset;
import java.util.List;

/**
 * 统一文件元数据，文件本体存对象存储 数据访问接口。
 */
public interface FileAssetDao extends BaseDao<FileAsset> {

    /**
     * 根据 owner_user_id 查询列表。
     */
    List<FileAsset> listByOwnerUserId(Long ownerUserId);

    /**
     * 根据 storage_key 查询单条记录。
     */
    FileAsset getByStorageKey(String storageKey);

    /**
     * 根据状态查询列表。
     */
    List<FileAsset> listByStatus(Integer status);
}