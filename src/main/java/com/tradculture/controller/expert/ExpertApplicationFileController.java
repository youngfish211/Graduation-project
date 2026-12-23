package com.tradculture.controller.expert;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.expert.ExpertApplicationFile;
import com.tradculture.service.expert.ExpertApplicationFileService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 专家申请证明材料 接口。
 */
@RestController
@RequestMapping("/api/expert/expert-application-file")
@RequiredArgsConstructor
@Tag(name = "专家交流 - 专家申请证明材料")
public class ExpertApplicationFileController {

    private final ExpertApplicationFileService expertApplicationFileService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<ExpertApplicationFile>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Long applicationId,
            @RequestParam(required = false) Long fileId,
            @RequestParam(required = false) String keyword) {
        LambdaQueryWrapper<ExpertApplicationFile> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(applicationId != null, ExpertApplicationFile::getApplicationId, applicationId);
        wrapper.eq(fileId != null, ExpertApplicationFile::getFileId, fileId);
        if (org.springframework.util.StringUtils.hasText(keyword)) {
            wrapper.and(w -> w.like(ExpertApplicationFile::getFileType, keyword));
        }
        wrapper.orderByDesc(ExpertApplicationFile::getCreatedAt);
        return Result.success(PageResult.of(expertApplicationFileService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<ExpertApplicationFile>> list() {
        return Result.success(expertApplicationFileService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<ExpertApplicationFile> getById(@PathVariable Long id) {
        return Result.success(expertApplicationFileService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody ExpertApplicationFile entity) {
        return expertApplicationFileService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody ExpertApplicationFile entity) {
        return expertApplicationFileService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return expertApplicationFileService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 application_id 查询列表。
     */
    @GetMapping("/list-by-application-id")
    @Operation(summary = "根据 application_id 查询列表")
    public Result<List<ExpertApplicationFile>> listByApplicationId(@RequestParam Long applicationId) {
        return Result.success(expertApplicationFileService.listByApplicationId(applicationId));
    }

    /**
     * 根据 file_id 查询列表。
     */
    @GetMapping("/list-by-file-id")
    @Operation(summary = "根据 file_id 查询列表")
    public Result<List<ExpertApplicationFile>> listByFileId(@RequestParam Long fileId) {
        return Result.success(expertApplicationFileService.listByFileId(fileId));
    }
}