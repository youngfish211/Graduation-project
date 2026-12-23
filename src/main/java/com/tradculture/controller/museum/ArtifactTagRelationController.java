package com.tradculture.controller.museum;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.museum.ArtifactTagRelation;
import com.tradculture.service.museum.ArtifactTagRelationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 文物与标签多对多 接口。
 */
@RestController
@RequestMapping("/api/museum/artifact-tag-relation")
@RequiredArgsConstructor
@Tag(name = "数字展馆 - 文物与标签多对多")
public class ArtifactTagRelationController {

    private final ArtifactTagRelationService artifactTagRelationService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<ArtifactTagRelation>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Long artifactId,
            @RequestParam(required = false) Long tagId) {
        LambdaQueryWrapper<ArtifactTagRelation> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(artifactId != null, ArtifactTagRelation::getArtifactId, artifactId);
        wrapper.eq(tagId != null, ArtifactTagRelation::getTagId, tagId);
        wrapper.orderByDesc(ArtifactTagRelation::getCreatedAt);
        return Result.success(PageResult.of(artifactTagRelationService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<ArtifactTagRelation>> list() {
        return Result.success(artifactTagRelationService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<ArtifactTagRelation> getById(@PathVariable Long id) {
        return Result.success(artifactTagRelationService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody ArtifactTagRelation entity) {
        return artifactTagRelationService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody ArtifactTagRelation entity) {
        return artifactTagRelationService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return artifactTagRelationService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 artifact_id 查询列表。
     */
    @GetMapping("/list-by-artifact-id")
    @Operation(summary = "根据 artifact_id 查询列表")
    public Result<List<ArtifactTagRelation>> listByArtifactId(@RequestParam Long artifactId) {
        return Result.success(artifactTagRelationService.listByArtifactId(artifactId));
    }

    /**
     * 根据 tag_id 查询列表。
     */
    @GetMapping("/list-by-tag-id")
    @Operation(summary = "根据 tag_id 查询列表")
    public Result<List<ArtifactTagRelation>> listByTagId(@RequestParam Long tagId) {
        return Result.success(artifactTagRelationService.listByTagId(tagId));
    }
}