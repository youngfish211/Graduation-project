package com.tradculture.dao.intangible;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.intangible.IntangibleProjectInheritor;
import java.util.List;

/**
 * 非遗项目与传承人多对多 数据访问接口。
 */
public interface IntangibleProjectInheritorDao extends BaseDao<IntangibleProjectInheritor> {

    /**
     * 根据 project_id 查询列表。
     */
    List<IntangibleProjectInheritor> listByProjectId(Long projectId);

    /**
     * 根据 inheritor_id 查询列表。
     */
    List<IntangibleProjectInheritor> listByInheritorId(Long inheritorId);
}