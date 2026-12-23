package com.tradculture.controller.culture;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.culture.CultureResourceTag;
import com.tradculture.service.culture.CultureResourceTagService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 文化资源与标签多对多 接口。
 */
@RestController
@RequestMapping("/api/culture/culture-resource-tag")
@RequiredArgsConstructor
@Tag(name = "文化目录 - 文化资源与标签多对多")
public class CultureResourceTagController {

    private final CultureResourceTagService cultureResourceTagService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<CultureResourceTag>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Long resourceId,
            @RequestParam(required = false) Long tagId) {
        LambdaQueryWrapper<CultureResourceTag> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(resourceId != null, CultureResourceTag::getResourceId, resourceId);
        wrapper.eq(tagId != null, CultureResourceTag::getTagId, tagId);
        wrapper.orderByDesc(CultureResourceTag::getCreatedAt);
        return Result.success(PageResult.of(cultureResourceTagService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<CultureResourceTag>> list() {
        return Result.success(cultureResourceTagService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<CultureResourceTag> getById(@PathVariable Long id) {
        return Result.success(cultureResourceTagService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody CultureResourceTag entity) {
        return cultureResourceTagService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody CultureResourceTag entity) {
        return cultureResourceTagService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return cultureResourceTagService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 resource_id 查询列表。
     */
    @GetMapping("/list-by-resource-id")
    @Operation(summary = "根据 resource_id 查询列表")
    public Result<List<CultureResourceTag>> listByResourceId(@RequestParam Long resourceId) {
        return Result.success(cultureResourceTagService.listByResourceId(resourceId));
    }

    /**
     * 根据 tag_id 查询列表。
     */
    @GetMapping("/list-by-tag-id")
    @Operation(summary = "根据 tag_id 查询列表")
    public Result<List<CultureResourceTag>> listByTagId(@RequestParam Long tagId) {
        return Result.success(cultureResourceTagService.listByTagId(tagId));
    }
}