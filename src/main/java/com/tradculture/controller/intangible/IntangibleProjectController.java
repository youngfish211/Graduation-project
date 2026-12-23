package com.tradculture.controller.intangible;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.intangible.IntangibleProject;
import com.tradculture.service.intangible.IntangibleProjectService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 非遗项目主体信息 接口。
 */
@RestController
@RequestMapping("/api/intangible/intangible-project")
@RequiredArgsConstructor
@Tag(name = "非遗展示 - 非遗项目主体信息")
public class IntangibleProjectController {

    private final IntangibleProjectService intangibleProjectService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<IntangibleProject>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Integer status,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) Long regionId,
            @RequestParam(required = false) Long coverFileId,
            @RequestParam(required = false) String keyword) {
        LambdaQueryWrapper<IntangibleProject> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(status != null, IntangibleProject::getStatus, status);
        wrapper.eq(categoryId != null, IntangibleProject::getCategoryId, categoryId);
        wrapper.eq(regionId != null, IntangibleProject::getRegionId, regionId);
        wrapper.eq(coverFileId != null, IntangibleProject::getCoverFileId, coverFileId);
        if (org.springframework.util.StringUtils.hasText(keyword)) {
            wrapper.and(w -> w.like(IntangibleProject::getName, keyword));
        }
        wrapper.orderByDesc(IntangibleProject::getCreatedAt);
        return Result.success(PageResult.of(intangibleProjectService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<IntangibleProject>> list() {
        return Result.success(intangibleProjectService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<IntangibleProject> getById(@PathVariable Long id) {
        return Result.success(intangibleProjectService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody IntangibleProject entity) {
        return intangibleProjectService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody IntangibleProject entity) {
        return intangibleProjectService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return intangibleProjectService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 category_id 查询列表。
     */
    @GetMapping("/list-by-category-id")
    @Operation(summary = "根据 category_id 查询列表")
    public Result<List<IntangibleProject>> listByCategoryId(@RequestParam Long categoryId) {
        return Result.success(intangibleProjectService.listByCategoryId(categoryId));
    }

    /**
     * 根据 region_id 查询列表。
     */
    @GetMapping("/list-by-region-id")
    @Operation(summary = "根据 region_id 查询列表")
    public Result<List<IntangibleProject>> listByRegionId(@RequestParam Long regionId) {
        return Result.success(intangibleProjectService.listByRegionId(regionId));
    }

    /**
     * 根据 cover_file_id 查询列表。
     */
    @GetMapping("/list-by-cover-file-id")
    @Operation(summary = "根据 cover_file_id 查询列表")
    public Result<List<IntangibleProject>> listByCoverFileId(@RequestParam Long coverFileId) {
        return Result.success(intangibleProjectService.listByCoverFileId(coverFileId));
    }

    /**
     * 根据状态查询列表。
     */
    @GetMapping("/list-by-status")
    @Operation(summary = "根据状态查询列表")
    public Result<List<IntangibleProject>> listByStatus(@RequestParam Integer status) {
        return Result.success(intangibleProjectService.listByStatus(status));
    }
}