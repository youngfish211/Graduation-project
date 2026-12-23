package com.tradculture.controller.event;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.event.EventReview;
import com.tradculture.service.event.EventReviewService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 活动评价 接口。
 */
@RestController
@RequestMapping("/api/event/event-review")
@RequiredArgsConstructor
@Tag(name = "文化活动 - 活动评价")
public class EventReviewController {

    private final EventReviewService eventReviewService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<EventReview>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Long eventId,
            @RequestParam(required = false) Long userId,
            @RequestParam(required = false) String keyword) {
        LambdaQueryWrapper<EventReview> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(eventId != null, EventReview::getEventId, eventId);
        wrapper.eq(userId != null, EventReview::getUserId, userId);
        if (org.springframework.util.StringUtils.hasText(keyword)) {
            wrapper.and(w -> w.like(EventReview::getContent, keyword));
        }
        wrapper.orderByDesc(EventReview::getCreatedAt);
        return Result.success(PageResult.of(eventReviewService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<EventReview>> list() {
        return Result.success(eventReviewService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<EventReview> getById(@PathVariable Long id) {
        return Result.success(eventReviewService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody EventReview entity) {
        return eventReviewService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody EventReview entity) {
        return eventReviewService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return eventReviewService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 event_id 查询列表。
     */
    @GetMapping("/list-by-event-id")
    @Operation(summary = "根据 event_id 查询列表")
    public Result<List<EventReview>> listByEventId(@RequestParam Long eventId) {
        return Result.success(eventReviewService.listByEventId(eventId));
    }

    /**
     * 根据 user_id 查询列表。
     */
    @GetMapping("/list-by-user-id")
    @Operation(summary = "根据 user_id 查询列表")
    public Result<List<EventReview>> listByUserId(@RequestParam Long userId) {
        return Result.success(eventReviewService.listByUserId(userId));
    }
}