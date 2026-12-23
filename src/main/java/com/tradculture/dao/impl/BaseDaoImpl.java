package com.tradculture.dao.impl;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.tradculture.dao.BaseDao;

import java.io.Serializable;
import java.util.Collection;
import java.util.List;

/**
 * 数据访问层通用实现基类。
 * <p>
 * 继承 MyBatis-Plus 的 {@link ServiceImpl}，自动注入 Mapper 并提供基础 CRUD。
 * 业务 DaoImpl 只需继承本类并实现各自的接口方法。
 *
 * @param <M> Mapper 类型
 * @param <T> 实体类型
 */
public abstract class BaseDaoImpl<M extends BaseMapper<T>, T>
        extends ServiceImpl<M, T> implements BaseDao<T> {

    /**
     * 暴露 Mapper 供子类自定义查询使用。
     */
    protected M getMapper() {
        return baseMapper;
    }

    @Override
    public T getById(Serializable id) {
        return super.getById(id);
    }

    @Override
    public List<T> list() {
        return super.list();
    }

    @Override
    public List<T> list(Wrapper<T> queryWrapper) {
        return super.list(queryWrapper);
    }

    @Override
    public <E extends IPage<T>> E page(E page, Wrapper<T> queryWrapper) {
        return super.page(page, queryWrapper);
    }

    @Override
    public boolean save(T entity) {
        return super.save(entity);
    }

    @Override
    public boolean saveBatch(Collection<T> entityList) {
        return super.saveBatch(entityList);
    }

    @Override
    public boolean updateById(T entity) {
        return super.updateById(entity);
    }

    @Override
    public boolean removeById(Serializable id) {
        return super.removeById(id);
    }

    @Override
    public boolean remove(Wrapper<T> queryWrapper) {
        return super.remove(queryWrapper);
    }
}
