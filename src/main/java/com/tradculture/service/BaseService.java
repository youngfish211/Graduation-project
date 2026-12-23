package com.tradculture.service;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;

import java.io.Serializable;
import java.util.Collection;
import java.util.List;

/**
 * 业务服务层通用接口。
 *
 * @param <T> 实体类型
 */
public interface BaseService<T> {

    /**
     * 根据 ID 查询。
     */
    T getById(Serializable id);

    /**
     * 查询全部。
     */
    List<T> list();

    /**
     * 条件查询列表。
     */
    List<T> list(Wrapper<T> queryWrapper);

    /**
     * 分页查询。
     */
    <E extends IPage<T>> E page(E page, Wrapper<T> queryWrapper);

    /**
     * 新增。
     */
    boolean save(T entity);

    /**
     * 批量新增。
     */
    boolean saveBatch(Collection<T> entityList);

    /**
     * 根据 ID 修改。
     */
    boolean updateById(T entity);

    /**
     * 根据 ID 删除。
     */
    boolean removeById(Serializable id);

    /**
     * 根据条件删除。
     */
    boolean remove(Wrapper<T> queryWrapper);
}
