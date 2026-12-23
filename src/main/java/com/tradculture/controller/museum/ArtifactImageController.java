package com.tradculture.controller.museum;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.museum.ArtifactImage;
import com.tradculture.service.museum.ArtifactImageService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 文物主图/局部图/细节图 接口。
 */
@RestController
@RequestMapping("/api/museum/artifact-image")
@RequiredArgsConstructor
@Tag(name = "数字展馆 - 文物主图/局部图/细节图")
public class ArtifactImageController {

    private final ArtifactImageService artifactImageService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<ArtifactImage>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Long artifactId,
            @RequestParam(required = false) Long fileId,
            @RequestParam(required = false) String keyword) {
        LambdaQueryWrapper<ArtifactImage> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(artifactId != null, ArtifactImage::getArtifactId, artifactId);
        wrapper.eq(fileId != null, ArtifactImage::getFileId, fileId);
        if (org.springframework.util.StringUtils.hasText(keyword)) {
            wrapper.and(w -> w.like(ArtifactImage::getViewAngle, keyword));
        }
        wrapper.orderByDesc(ArtifactImage::getCreatedAt);
        return Result.success(PageResult.of(artifactImageService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<ArtifactImage>> list() {
        return Result.success(artifactImageService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<ArtifactImage> getById(@PathVariable Long id) {
        return Result.success(artifactImageService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody ArtifactImage entity) {
        return artifactImageService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody ArtifactImage entity) {
        return artifactImageService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return artifactImageService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 artifact_id 查询列表。
     */
    @GetMapping("/list-by-artifact-id")
    @Operation(summary = "根据 artifact_id 查询列表")
    public Result<List<ArtifactImage>> listByArtifactId(@RequestParam Long artifactId) {
        return Result.success(artifactImageService.listByArtifactId(artifactId));
    }

    /**
     * 根据 file_id 查询列表。
     */
    @GetMapping("/list-by-file-id")
    @Operation(summary = "根据 file_id 查询列表")
    public Result<List<ArtifactImage>> listByFileId(@RequestParam Long fileId) {
        return Result.success(artifactImageService.listByFileId(fileId));
    }
}