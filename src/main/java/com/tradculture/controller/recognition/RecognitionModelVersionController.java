package com.tradculture.controller.recognition;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.recognition.RecognitionModelVersion;
import com.tradculture.service.recognition.RecognitionModelVersionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 识别模型版本登记 接口。
 */
@RestController
@RequestMapping("/api/recognition/recognition-model-version")
@RequiredArgsConstructor
@Tag(name = "文物识别 - 识别模型版本登记")
public class RecognitionModelVersionController {

    private final RecognitionModelVersionService recognitionModelVersionService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<RecognitionModelVersion>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Integer status,
            @RequestParam(required = false) String keyword) {
        LambdaQueryWrapper<RecognitionModelVersion> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(status != null, RecognitionModelVersion::getStatus, status);
        if (org.springframework.util.StringUtils.hasText(keyword)) {
            wrapper.and(w -> w.like(RecognitionModelVersion::getModelCode, keyword));
        }
        wrapper.orderByDesc(RecognitionModelVersion::getCreatedAt);
        return Result.success(PageResult.of(recognitionModelVersionService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<RecognitionModelVersion>> list() {
        return Result.success(recognitionModelVersionService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<RecognitionModelVersion> getById(@PathVariable Long id) {
        return Result.success(recognitionModelVersionService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody RecognitionModelVersion entity) {
        return recognitionModelVersionService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody RecognitionModelVersion entity) {
        return recognitionModelVersionService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return recognitionModelVersionService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据状态查询列表。
     */
    @GetMapping("/list-by-status")
    @Operation(summary = "根据状态查询列表")
    public Result<List<RecognitionModelVersion>> listByStatus(@RequestParam Integer status) {
        return Result.success(recognitionModelVersionService.listByStatus(status));
    }
}