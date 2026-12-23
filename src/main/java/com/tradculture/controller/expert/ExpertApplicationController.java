package com.tradculture.controller.expert;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.expert.ExpertApplication;
import com.tradculture.service.expert.ExpertApplicationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 专家申请记录 接口。
 */
@RestController
@RequestMapping("/api/expert/expert-application")
@RequiredArgsConstructor
@Tag(name = "专家交流 - 专家申请记录")
public class ExpertApplicationController {

    private final ExpertApplicationService expertApplicationService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<ExpertApplication>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Integer status,
            @RequestParam(required = false) Long userId,
            @RequestParam(required = false) Long reviewerId,
            @RequestParam(required = false) String keyword) {
        LambdaQueryWrapper<ExpertApplication> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(status != null, ExpertApplication::getStatus, status);
        wrapper.eq(userId != null, ExpertApplication::getUserId, userId);
        wrapper.eq(reviewerId != null, ExpertApplication::getReviewerId, reviewerId);
        if (org.springframework.util.StringUtils.hasText(keyword)) {
            wrapper.and(w -> w.like(ExpertApplication::getRealName, keyword));
        }
        wrapper.orderByDesc(ExpertApplication::getCreatedAt);
        return Result.success(PageResult.of(expertApplicationService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<ExpertApplication>> list() {
        return Result.success(expertApplicationService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<ExpertApplication> getById(@PathVariable Long id) {
        return Result.success(expertApplicationService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody ExpertApplication entity) {
        return expertApplicationService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody ExpertApplication entity) {
        return expertApplicationService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return expertApplicationService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 user_id 查询列表。
     */
    @GetMapping("/list-by-user-id")
    @Operation(summary = "根据 user_id 查询列表")
    public Result<List<ExpertApplication>> listByUserId(@RequestParam Long userId) {
        return Result.success(expertApplicationService.listByUserId(userId));
    }

    /**
     * 根据 reviewer_id 查询列表。
     */
    @GetMapping("/list-by-reviewer-id")
    @Operation(summary = "根据 reviewer_id 查询列表")
    public Result<List<ExpertApplication>> listByReviewerId(@RequestParam Long reviewerId) {
        return Result.success(expertApplicationService.listByReviewerId(reviewerId));
    }

    /**
     * 根据状态查询列表。
     */
    @GetMapping("/list-by-status")
    @Operation(summary = "根据状态查询列表")
    public Result<List<ExpertApplication>> listByStatus(@RequestParam Integer status) {
        return Result.success(expertApplicationService.listByStatus(status));
    }
}