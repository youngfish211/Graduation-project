package com.tradculture.controller.file;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.file.FileAsset;
import com.tradculture.service.file.FileAssetService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 统一文件元数据，文件本体存对象存储 接口。
 */
@RestController
@RequestMapping("/api/file/file-asset")
@RequiredArgsConstructor
@Tag(name = "文件管理 - 统一文件元数据，文件本体存对象存储")
public class FileAssetController {

    private final FileAssetService fileAssetService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<FileAsset>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Integer status,
            @RequestParam(required = false) Long ownerUserId,
            @RequestParam(required = false) String storageKey,
            @RequestParam(required = false) String keyword) {
        LambdaQueryWrapper<FileAsset> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(status != null, FileAsset::getStatus, status);
        wrapper.eq(ownerUserId != null, FileAsset::getOwnerUserId, ownerUserId);
        wrapper.like(org.springframework.util.StringUtils.hasText(storageKey), FileAsset::getStorageKey, storageKey);
        if (org.springframework.util.StringUtils.hasText(keyword)) {
            wrapper.and(w -> w.like(FileAsset::getStorageKey, keyword));
        }
        wrapper.orderByDesc(FileAsset::getCreatedAt);
        return Result.success(PageResult.of(fileAssetService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<FileAsset>> list() {
        return Result.success(fileAssetService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<FileAsset> getById(@PathVariable Long id) {
        return Result.success(fileAssetService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody FileAsset entity) {
        return fileAssetService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody FileAsset entity) {
        return fileAssetService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return fileAssetService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 owner_user_id 查询列表。
     */
    @GetMapping("/list-by-owner-user-id")
    @Operation(summary = "根据 owner_user_id 查询列表")
    public Result<List<FileAsset>> listByOwnerUserId(@RequestParam Long ownerUserId) {
        return Result.success(fileAssetService.listByOwnerUserId(ownerUserId));
    }

    /**
     * 根据 storage_key 查询单条记录。
     */
    @GetMapping("/get-by-storage-key")
    @Operation(summary = "根据 storage_key 查询单条记录")
    public Result<FileAsset> getByStorageKey(@RequestParam String storageKey) {
        return Result.success(fileAssetService.getByStorageKey(storageKey));
    }

    /**
     * 根据状态查询列表。
     */
    @GetMapping("/list-by-status")
    @Operation(summary = "根据状态查询列表")
    public Result<List<FileAsset>> listByStatus(@RequestParam Integer status) {
        return Result.success(fileAssetService.listByStatus(status));
    }
}