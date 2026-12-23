package com.tradculture.controller.intangible;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.intangible.IntangibleProjectInheritor;
import com.tradculture.service.intangible.IntangibleProjectInheritorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 非遗项目与传承人多对多 接口。
 */
@RestController
@RequestMapping("/api/intangible/intangible-project-inheritor")
@RequiredArgsConstructor
@Tag(name = "非遗展示 - 非遗项目与传承人多对多")
public class IntangibleProjectInheritorController {

    private final IntangibleProjectInheritorService intangibleProjectInheritorService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<IntangibleProjectInheritor>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Long projectId,
            @RequestParam(required = false) Long inheritorId,
            @RequestParam(required = false) String keyword) {
        LambdaQueryWrapper<IntangibleProjectInheritor> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(projectId != null, IntangibleProjectInheritor::getProjectId, projectId);
        wrapper.eq(inheritorId != null, IntangibleProjectInheritor::getInheritorId, inheritorId);
        if (org.springframework.util.StringUtils.hasText(keyword)) {
            wrapper.and(w -> w.like(IntangibleProjectInheritor::getRelationType, keyword));
        }
        wrapper.orderByDesc(IntangibleProjectInheritor::getCreatedAt);
        return Result.success(PageResult.of(intangibleProjectInheritorService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<IntangibleProjectInheritor>> list() {
        return Result.success(intangibleProjectInheritorService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<IntangibleProjectInheritor> getById(@PathVariable Long id) {
        return Result.success(intangibleProjectInheritorService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody IntangibleProjectInheritor entity) {
        return intangibleProjectInheritorService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody IntangibleProjectInheritor entity) {
        return intangibleProjectInheritorService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return intangibleProjectInheritorService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 project_id 查询列表。
     */
    @GetMapping("/list-by-project-id")
    @Operation(summary = "根据 project_id 查询列表")
    public Result<List<IntangibleProjectInheritor>> listByProjectId(@RequestParam Long projectId) {
        return Result.success(intangibleProjectInheritorService.listByProjectId(projectId));
    }

    /**
     * 根据 inheritor_id 查询列表。
     */
    @GetMapping("/list-by-inheritor-id")
    @Operation(summary = "根据 inheritor_id 查询列表")
    public Result<List<IntangibleProjectInheritor>> listByInheritorId(@RequestParam Long inheritorId) {
        return Result.success(intangibleProjectInheritorService.listByInheritorId(inheritorId));
    }
}