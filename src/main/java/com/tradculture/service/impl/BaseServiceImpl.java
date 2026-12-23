package com.tradculture.service.impl;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.tradculture.dao.BaseDao;
import com.tradculture.service.BaseService;
import org.springframework.beans.factory.annotation.Autowired;

import java.io.Serializable;
import java.util.Collection;
import java.util.List;

/**
 * 业务服务层通用实现基类，将通用 CRUD 委托给对应 Dao。
 *
 * @param <D> 数据访问接口类型
 * @param <T> 实体类型
 */
public abstract class BaseServiceImpl<D extends BaseDao<T>, T> implements BaseService<T> {

    @Autowired
    protected D baseDao;

    @Override
    public T getById(Serializable id) {
        return baseDao.getById(id);
    }

    @Override
    public List<T> list() {
        return baseDao.list();
    }

    @Override
    public List<T> list(Wrapper<T> queryWrapper) {
        return baseDao.list(queryWrapper);
    }

    @Override
    public <E extends IPage<T>> E page(E page, Wrapper<T> queryWrapper) {
        return baseDao.page(page, queryWrapper);
    }

    @Override
    public boolean save(T entity) {
        return baseDao.save(entity);
    }

    @Override
    public boolean saveBatch(Collection<T> entityList) {
        return baseDao.saveBatch(entityList);
    }

    @Override
    public boolean updateById(T entity) {
        return baseDao.updateById(entity);
    }

    @Override
    public boolean removeById(Serializable id) {
        return baseDao.removeById(id);
    }

    @Override
    public boolean remove(Wrapper<T> queryWrapper) {
        return baseDao.remove(queryWrapper);
    }
}
