package com.tradculture.service.intangible;

import com.tradculture.entity.intangible.IntangibleProjectInheritor;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 非遗项目与传承人多对多 业务服务接口。
 */
public interface IntangibleProjectInheritorService extends BaseService<IntangibleProjectInheritor> {

    /**
     * 根据 project_id 查询列表。
     */
    List<IntangibleProjectInheritor> listByProjectId(Long projectId);

    /**
     * 根据 inheritor_id 查询列表。
     */
    List<IntangibleProjectInheritor> listByInheritorId(Long inheritorId);
}