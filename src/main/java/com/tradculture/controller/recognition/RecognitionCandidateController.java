package com.tradculture.controller.recognition;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.recognition.RecognitionCandidate;
import com.tradculture.service.recognition.RecognitionCandidateService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 识别任务候选文物结果 接口。
 */
@RestController
@RequestMapping("/api/recognition/recognition-candidate")
@RequiredArgsConstructor
@Tag(name = "文物识别 - 识别任务候选文物结果")
public class RecognitionCandidateController {

    private final RecognitionCandidateService recognitionCandidateService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<RecognitionCandidate>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Long taskId,
            @RequestParam(required = false) Long artifactId,
            @RequestParam(required = false) String keyword) {
        LambdaQueryWrapper<RecognitionCandidate> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(taskId != null, RecognitionCandidate::getTaskId, taskId);
        wrapper.eq(artifactId != null, RecognitionCandidate::getArtifactId, artifactId);
        if (org.springframework.util.StringUtils.hasText(keyword)) {
            wrapper.and(w -> w.like(RecognitionCandidate::getSimilarityScore, keyword));
        }
        wrapper.orderByDesc(RecognitionCandidate::getCreatedAt);
        return Result.success(PageResult.of(recognitionCandidateService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<RecognitionCandidate>> list() {
        return Result.success(recognitionCandidateService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<RecognitionCandidate> getById(@PathVariable Long id) {
        return Result.success(recognitionCandidateService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody RecognitionCandidate entity) {
        return recognitionCandidateService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody RecognitionCandidate entity) {
        return recognitionCandidateService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return recognitionCandidateService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 task_id 查询列表。
     */
    @GetMapping("/list-by-task-id")
    @Operation(summary = "根据 task_id 查询列表")
    public Result<List<RecognitionCandidate>> listByTaskId(@RequestParam Long taskId) {
        return Result.success(recognitionCandidateService.listByTaskId(taskId));
    }

    /**
     * 根据 artifact_id 查询列表。
     */
    @GetMapping("/list-by-artifact-id")
    @Operation(summary = "根据 artifact_id 查询列表")
    public Result<List<RecognitionCandidate>> listByArtifactId(@RequestParam Long artifactId) {
        return Result.success(recognitionCandidateService.listByArtifactId(artifactId));
    }
}