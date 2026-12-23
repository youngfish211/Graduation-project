package com.tradculture.controller.museum;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.museum.ArtifactTag;
import com.tradculture.service.museum.ArtifactTagService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 器型/纹饰/材质/工艺标签 接口。
 */
@RestController
@RequestMapping("/api/museum/artifact-tag")
@RequiredArgsConstructor
@Tag(name = "数字展馆 - 器型/纹饰/材质/工艺标签")
public class ArtifactTagController {

    private final ArtifactTagService artifactTagService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<ArtifactTag>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) String tagName,
            @RequestParam(required = false) String keyword) {
        LambdaQueryWrapper<ArtifactTag> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(org.springframework.util.StringUtils.hasText(tagName), ArtifactTag::getTagName, tagName);
        if (org.springframework.util.StringUtils.hasText(keyword)) {
            wrapper.and(w -> w.like(ArtifactTag::getTagName, keyword));
        }
        wrapper.orderByDesc(ArtifactTag::getCreatedAt);
        return Result.success(PageResult.of(artifactTagService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<ArtifactTag>> list() {
        return Result.success(artifactTagService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<ArtifactTag> getById(@PathVariable Long id) {
        return Result.success(artifactTagService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody ArtifactTag entity) {
        return artifactTagService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody ArtifactTag entity) {
        return artifactTagService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return artifactTagService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 tag_name 查询单条记录。
     */
    @GetMapping("/get-by-tag-name")
    @Operation(summary = "根据 tag_name 查询单条记录")
    public Result<ArtifactTag> getByTagName(@RequestParam String tagName) {
        return Result.success(artifactTagService.getByTagName(tagName));
    }
}