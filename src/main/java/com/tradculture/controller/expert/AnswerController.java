package com.tradculture.controller.expert;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.expert.Answer;
import com.tradculture.service.expert.AnswerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 问题回答 接口。
 */
@RestController
@RequestMapping("/api/expert/answer")
@RequiredArgsConstructor
@Tag(name = "专家交流 - 问题回答")
public class AnswerController {

    private final AnswerService answerService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<Answer>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Integer status,
            @RequestParam(required = false) Long questionId,
            @RequestParam(required = false) Long userId,
            @RequestParam(required = false) String keyword) {
        LambdaQueryWrapper<Answer> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(status != null, Answer::getStatus, status);
        wrapper.eq(questionId != null, Answer::getQuestionId, questionId);
        wrapper.eq(userId != null, Answer::getUserId, userId);
        if (org.springframework.util.StringUtils.hasText(keyword)) {
            wrapper.and(w -> w.like(Answer::getContent, keyword));
        }
        wrapper.orderByDesc(Answer::getCreatedAt);
        return Result.success(PageResult.of(answerService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<Answer>> list() {
        return Result.success(answerService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<Answer> getById(@PathVariable Long id) {
        return Result.success(answerService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody Answer entity) {
        return answerService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody Answer entity) {
        return answerService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return answerService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 question_id 查询列表。
     */
    @GetMapping("/list-by-question-id")
    @Operation(summary = "根据 question_id 查询列表")
    public Result<List<Answer>> listByQuestionId(@RequestParam Long questionId) {
        return Result.success(answerService.listByQuestionId(questionId));
    }

    /**
     * 根据 user_id 查询列表。
     */
    @GetMapping("/list-by-user-id")
    @Operation(summary = "根据 user_id 查询列表")
    public Result<List<Answer>> listByUserId(@RequestParam Long userId) {
        return Result.success(answerService.listByUserId(userId));
    }

    /**
     * 根据状态查询列表。
     */
    @GetMapping("/list-by-status")
    @Operation(summary = "根据状态查询列表")
    public Result<List<Answer>> listByStatus(@RequestParam Integer status) {
        return Result.success(answerService.listByStatus(status));
    }
}