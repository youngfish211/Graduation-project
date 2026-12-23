package com.tradculture.controller.museum;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.museum.Artifact;
import com.tradculture.service.museum.ArtifactService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 文物/展品知识主表 接口。
 */
@RestController
@RequestMapping("/api/museum/artifact")
@RequiredArgsConstructor
@Tag(name = "数字展馆 - 文物/展品知识主表")
public class ArtifactController {

    private final ArtifactService artifactService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<Artifact>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) String keyword) {
        LambdaQueryWrapper<Artifact> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(categoryId != null, Artifact::getCategoryId, categoryId);
        if (org.springframework.util.StringUtils.hasText(keyword)) {
            wrapper.and(w -> w.like(Artifact::getName, keyword));
        }
        wrapper.orderByDesc(Artifact::getCreatedAt);
        return Result.success(PageResult.of(artifactService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<Artifact>> list() {
        return Result.success(artifactService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<Artifact> getById(@PathVariable Long id) {
        return Result.success(artifactService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody Artifact entity) {
        return artifactService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody Artifact entity) {
        return artifactService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return artifactService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 category_id 查询列表。
     */
    @GetMapping("/list-by-category-id")
    @Operation(summary = "根据 category_id 查询列表")
    public Result<List<Artifact>> listByCategoryId(@RequestParam Long categoryId) {
        return Result.success(artifactService.listByCategoryId(categoryId));
    }
}