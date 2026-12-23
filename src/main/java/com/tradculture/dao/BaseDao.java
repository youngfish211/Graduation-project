package com.tradculture.dao;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;

import java.io.Serializable;
import java.util.Collection;
import java.util.List;

/**
 * 数据访问层通用接口。
 * <p>
 * 继承 MyBatis-Plus 的 {@link IService}，复用其 CRUD、批量、分页等能力，
 * 同时暴露 {@code getBaseMapper()} 供子类调用 Mapper 层自定义方法。
 *
 * @param <T> 实体类型
 */
public interface BaseDao<T> extends IService<T> {

    /**
     * 根据 ID 查询（未命中返回 null）。
     */
    @Override
    T getById(Serializable id);

    /**
     * 查询全部。
     */
    @Override
    List<T> list();

    /**
     * 条件查询列表。
     */
    @Override
    List<T> list(Wrapper<T> queryWrapper);

    /**
     * 分页查询。
     */
    @Override
    <E extends IPage<T>> E page(E page, Wrapper<T> queryWrapper);

    /**
     * 新增。
     */
    @Override
    boolean save(T entity);

    /**
     * 批量新增。
     */
    @Override
    boolean saveBatch(Collection<T> entityList);

    /**
     * 根据 ID 修改。
     */
    @Override
    boolean updateById(T entity);

    /**
     * 根据 ID 删除。
     */
    @Override
    boolean removeById(Serializable id);

    /**
     * 根据条件删除。
     */
    @Override
    boolean remove(Wrapper<T> queryWrapper);
}
