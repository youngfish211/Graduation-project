package com.tradculture.controller.culture;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.culture.CultureMedia;
import com.tradculture.service.culture.CultureMediaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 文化条目媒体附件 接口。
 */
@RestController
@RequestMapping("/api/culture/culture-media")
@RequiredArgsConstructor
@Tag(name = "文化目录 - 文化条目媒体附件")
public class CultureMediaController {

    private final CultureMediaService cultureMediaService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<CultureMedia>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Long resourceId,
            @RequestParam(required = false) Long fileId) {
        LambdaQueryWrapper<CultureMedia> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(resourceId != null, CultureMedia::getResourceId, resourceId);
        wrapper.eq(fileId != null, CultureMedia::getFileId, fileId);
        wrapper.orderByDesc(CultureMedia::getCreatedAt);
        return Result.success(PageResult.of(cultureMediaService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<CultureMedia>> list() {
        return Result.success(cultureMediaService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<CultureMedia> getById(@PathVariable Long id) {
        return Result.success(cultureMediaService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody CultureMedia entity) {
        return cultureMediaService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody CultureMedia entity) {
        return cultureMediaService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return cultureMediaService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 resource_id 查询列表。
     */
    @GetMapping("/list-by-resource-id")
    @Operation(summary = "根据 resource_id 查询列表")
    public Result<List<CultureMedia>> listByResourceId(@RequestParam Long resourceId) {
        return Result.success(cultureMediaService.listByResourceId(resourceId));
    }

    /**
     * 根据 file_id 查询列表。
     */
    @GetMapping("/list-by-file-id")
    @Operation(summary = "根据 file_id 查询列表")
    public Result<List<CultureMedia>> listByFileId(@RequestParam Long fileId) {
        return Result.success(cultureMediaService.listByFileId(fileId));
    }
}