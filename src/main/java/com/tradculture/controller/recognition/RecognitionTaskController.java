package com.tradculture.controller.recognition;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.recognition.RecognitionTask;
import com.tradculture.service.recognition.RecognitionTaskService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 图片识别请求任务 接口。
 */
@RestController
@RequestMapping("/api/recognition/recognition-task")
@RequiredArgsConstructor
@Tag(name = "文物识别 - 图片识别请求任务")
public class RecognitionTaskController {

    private final RecognitionTaskService recognitionTaskService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<RecognitionTask>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Integer status,
            @RequestParam(required = false) Long userId,
            @RequestParam(required = false) Long uploadFileId,
            @RequestParam(required = false) Long modelVersionId,
            @RequestParam(required = false) String keyword) {
        LambdaQueryWrapper<RecognitionTask> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(status != null, RecognitionTask::getStatus, status);
        wrapper.eq(userId != null, RecognitionTask::getUserId, userId);
        wrapper.eq(uploadFileId != null, RecognitionTask::getUploadFileId, uploadFileId);
        wrapper.eq(modelVersionId != null, RecognitionTask::getModelVersionId, modelVersionId);
        if (org.springframework.util.StringUtils.hasText(keyword)) {
            wrapper.and(w -> w.like(RecognitionTask::getImageQualityScore, keyword));
        }
        wrapper.orderByDesc(RecognitionTask::getCreatedAt);
        return Result.success(PageResult.of(recognitionTaskService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<RecognitionTask>> list() {
        return Result.success(recognitionTaskService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<RecognitionTask> getById(@PathVariable Long id) {
        return Result.success(recognitionTaskService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody RecognitionTask entity) {
        return recognitionTaskService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody RecognitionTask entity) {
        return recognitionTaskService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return recognitionTaskService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 user_id 查询列表。
     */
    @GetMapping("/list-by-user-id")
    @Operation(summary = "根据 user_id 查询列表")
    public Result<List<RecognitionTask>> listByUserId(@RequestParam Long userId) {
        return Result.success(recognitionTaskService.listByUserId(userId));
    }

    /**
     * 根据 upload_file_id 查询列表。
     */
    @GetMapping("/list-by-upload-file-id")
    @Operation(summary = "根据 upload_file_id 查询列表")
    public Result<List<RecognitionTask>> listByUploadFileId(@RequestParam Long uploadFileId) {
        return Result.success(recognitionTaskService.listByUploadFileId(uploadFileId));
    }

    /**
     * 根据 model_version_id 查询列表。
     */
    @GetMapping("/list-by-model-version-id")
    @Operation(summary = "根据 model_version_id 查询列表")
    public Result<List<RecognitionTask>> listByModelVersionId(@RequestParam Long modelVersionId) {
        return Result.success(recognitionTaskService.listByModelVersionId(modelVersionId));
    }

    /**
     * 根据状态查询列表。
     */
    @GetMapping("/list-by-status")
    @Operation(summary = "根据状态查询列表")
    public Result<List<RecognitionTask>> listByStatus(@RequestParam Integer status) {
        return Result.success(recognitionTaskService.listByStatus(status));
    }
}