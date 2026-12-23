package com.tradculture.controller.expert;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.expert.AnswerComment;
import com.tradculture.service.expert.AnswerCommentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 回答下的评论/回复 接口。
 */
@RestController
@RequestMapping("/api/expert/answer-comment")
@RequiredArgsConstructor
@Tag(name = "专家交流 - 回答下的评论/回复")
public class AnswerCommentController {

    private final AnswerCommentService answerCommentService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<AnswerComment>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Integer status,
            @RequestParam(required = false) Long answerId,
            @RequestParam(required = false) Long userId,
            @RequestParam(required = false) Long parentId,
            @RequestParam(required = false) String keyword) {
        LambdaQueryWrapper<AnswerComment> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(status != null, AnswerComment::getStatus, status);
        wrapper.eq(answerId != null, AnswerComment::getAnswerId, answerId);
        wrapper.eq(userId != null, AnswerComment::getUserId, userId);
        wrapper.eq(parentId != null, AnswerComment::getParentId, parentId);
        if (org.springframework.util.StringUtils.hasText(keyword)) {
            wrapper.and(w -> w.like(AnswerComment::getContent, keyword));
        }
        wrapper.orderByDesc(AnswerComment::getCreatedAt);
        return Result.success(PageResult.of(answerCommentService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<AnswerComment>> list() {
        return Result.success(answerCommentService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<AnswerComment> getById(@PathVariable Long id) {
        return Result.success(answerCommentService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody AnswerComment entity) {
        return answerCommentService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody AnswerComment entity) {
        return answerCommentService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return answerCommentService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 answer_id 查询列表。
     */
    @GetMapping("/list-by-answer-id")
    @Operation(summary = "根据 answer_id 查询列表")
    public Result<List<AnswerComment>> listByAnswerId(@RequestParam Long answerId) {
        return Result.success(answerCommentService.listByAnswerId(answerId));
    }

    /**
     * 根据 user_id 查询列表。
     */
    @GetMapping("/list-by-user-id")
    @Operation(summary = "根据 user_id 查询列表")
    public Result<List<AnswerComment>> listByUserId(@RequestParam Long userId) {
        return Result.success(answerCommentService.listByUserId(userId));
    }

    /**
     * 根据 parent_id 查询列表。
     */
    @GetMapping("/list-by-parent-id")
    @Operation(summary = "根据 parent_id 查询列表")
    public Result<List<AnswerComment>> listByParentId(@RequestParam Long parentId) {
        return Result.success(answerCommentService.listByParentId(parentId));
    }

    /**
     * 根据状态查询列表。
     */
    @GetMapping("/list-by-status")
    @Operation(summary = "根据状态查询列表")
    public Result<List<AnswerComment>> listByStatus(@RequestParam Integer status) {
        return Result.success(answerCommentService.listByStatus(status));
    }
}