package com.tradculture.controller.expert;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.expert.Question;
import com.tradculture.service.expert.QuestionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 专家交流问题 接口。
 */
@RestController
@RequestMapping("/api/expert/question")
@RequiredArgsConstructor
@Tag(name = "专家交流 - 专家交流问题")
public class QuestionController {

    private final QuestionService questionService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<Question>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Integer status,
            @RequestParam(required = false) Long userId,
            @RequestParam(required = false) String keyword) {
        LambdaQueryWrapper<Question> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(status != null, Question::getStatus, status);
        wrapper.eq(userId != null, Question::getUserId, userId);
        if (org.springframework.util.StringUtils.hasText(keyword)) {
            wrapper.and(w -> w.like(Question::getTitle, keyword));
        }
        wrapper.orderByDesc(Question::getCreatedAt);
        return Result.success(PageResult.of(questionService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<Question>> list() {
        return Result.success(questionService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<Question> getById(@PathVariable Long id) {
        return Result.success(questionService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody Question entity) {
        return questionService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody Question entity) {
        return questionService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return questionService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 user_id 查询列表。
     */
    @GetMapping("/list-by-user-id")
    @Operation(summary = "根据 user_id 查询列表")
    public Result<List<Question>> listByUserId(@RequestParam Long userId) {
        return Result.success(questionService.listByUserId(userId));
    }

    /**
     * 根据状态查询列表。
     */
    @GetMapping("/list-by-status")
    @Operation(summary = "根据状态查询列表")
    public Result<List<Question>> listByStatus(@RequestParam Integer status) {
        return Result.success(questionService.listByStatus(status));
    }
}