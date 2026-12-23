package com.tradculture.controller.recognition;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.recognition.RecognitionFeedback;
import com.tradculture.service.recognition.RecognitionFeedbackService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 识别反馈，人工审核后才可作为训练数据 接口。
 */
@RestController
@RequestMapping("/api/recognition/recognition-feedback")
@RequiredArgsConstructor
@Tag(name = "文物识别 - 识别反馈，人工审核后才可作为训练数据")
public class RecognitionFeedbackController {

    private final RecognitionFeedbackService recognitionFeedbackService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<RecognitionFeedback>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Long taskId,
            @RequestParam(required = false) Long candidateId,
            @RequestParam(required = false) Long userId,
            @RequestParam(required = false) Long reviewedBy,
            @RequestParam(required = false) String keyword) {
        LambdaQueryWrapper<RecognitionFeedback> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(taskId != null, RecognitionFeedback::getTaskId, taskId);
        wrapper.eq(candidateId != null, RecognitionFeedback::getCandidateId, candidateId);
        wrapper.eq(userId != null, RecognitionFeedback::getUserId, userId);
        wrapper.eq(reviewedBy != null, RecognitionFeedback::getReviewedBy, reviewedBy);
        if (org.springframework.util.StringUtils.hasText(keyword)) {
            wrapper.and(w -> w.like(RecognitionFeedback::getComment, keyword));
        }
        wrapper.orderByDesc(RecognitionFeedback::getCreatedAt);
        return Result.success(PageResult.of(recognitionFeedbackService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<RecognitionFeedback>> list() {
        return Result.success(recognitionFeedbackService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<RecognitionFeedback> getById(@PathVariable Long id) {
        return Result.success(recognitionFeedbackService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody RecognitionFeedback entity) {
        return recognitionFeedbackService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody RecognitionFeedback entity) {
        return recognitionFeedbackService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return recognitionFeedbackService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 task_id 查询列表。
     */
    @GetMapping("/list-by-task-id")
    @Operation(summary = "根据 task_id 查询列表")
    public Result<List<RecognitionFeedback>> listByTaskId(@RequestParam Long taskId) {
        return Result.success(recognitionFeedbackService.listByTaskId(taskId));
    }

    /**
     * 根据 candidate_id 查询列表。
     */
    @GetMapping("/list-by-candidate-id")
    @Operation(summary = "根据 candidate_id 查询列表")
    public Result<List<RecognitionFeedback>> listByCandidateId(@RequestParam Long candidateId) {
        return Result.success(recognitionFeedbackService.listByCandidateId(candidateId));
    }

    /**
     * 根据 user_id 查询列表。
     */
    @GetMapping("/list-by-user-id")
    @Operation(summary = "根据 user_id 查询列表")
    public Result<List<RecognitionFeedback>> listByUserId(@RequestParam Long userId) {
        return Result.success(recognitionFeedbackService.listByUserId(userId));
    }

    /**
     * 根据 reviewed_by 查询列表。
     */
    @GetMapping("/list-by-reviewed-by")
    @Operation(summary = "根据 reviewed_by 查询列表")
    public Result<List<RecognitionFeedback>> listByReviewedBy(@RequestParam Long reviewedBy) {
        return Result.success(recognitionFeedbackService.listByReviewedBy(reviewedBy));
    }
}