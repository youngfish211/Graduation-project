package com.tradculture.controller.community;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.community.ContentReport;
import com.tradculture.service.community.ContentReportService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 举报及处理记录 接口。
 */
@RestController
@RequestMapping("/api/community/content-report")
@RequiredArgsConstructor
@Tag(name = "文化社区 - 举报及处理记录")
public class ContentReportController {

    private final ContentReportService contentReportService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<ContentReport>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Integer status,
            @RequestParam(required = false) Long reporterId,
            @RequestParam(required = false) Long handlerId,
            @RequestParam(required = false) String keyword) {
        LambdaQueryWrapper<ContentReport> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(status != null, ContentReport::getStatus, status);
        wrapper.eq(reporterId != null, ContentReport::getReporterId, reporterId);
        wrapper.eq(handlerId != null, ContentReport::getHandlerId, handlerId);
        if (org.springframework.util.StringUtils.hasText(keyword)) {
            wrapper.and(w -> w.like(ContentReport::getTargetType, keyword));
        }
        wrapper.orderByDesc(ContentReport::getCreatedAt);
        return Result.success(PageResult.of(contentReportService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<ContentReport>> list() {
        return Result.success(contentReportService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<ContentReport> getById(@PathVariable Long id) {
        return Result.success(contentReportService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody ContentReport entity) {
        return contentReportService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody ContentReport entity) {
        return contentReportService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return contentReportService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 reporter_id 查询列表。
     */
    @GetMapping("/list-by-reporter-id")
    @Operation(summary = "根据 reporter_id 查询列表")
    public Result<List<ContentReport>> listByReporterId(@RequestParam Long reporterId) {
        return Result.success(contentReportService.listByReporterId(reporterId));
    }

    /**
     * 根据 handler_id 查询列表。
     */
    @GetMapping("/list-by-handler-id")
    @Operation(summary = "根据 handler_id 查询列表")
    public Result<List<ContentReport>> listByHandlerId(@RequestParam Long handlerId) {
        return Result.success(contentReportService.listByHandlerId(handlerId));
    }

    /**
     * 根据目标类型和目标ID查询列表。
     */
    @GetMapping("/list-by-target")
    @Operation(summary = "根据目标类型和目标ID查询列表")
    public Result<List<ContentReport>> listByTarget(@RequestParam String targetType, @RequestParam Long targetId) {
        return Result.success(contentReportService.listByTarget(targetType, targetId));
    }

    /**
     * 根据状态查询列表。
     */
    @GetMapping("/list-by-status")
    @Operation(summary = "根据状态查询列表")
    public Result<List<ContentReport>> listByStatus(@RequestParam Integer status) {
        return Result.success(contentReportService.listByStatus(status));
    }
}