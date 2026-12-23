package com.tradculture.controller.event;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.event.EventRegistration;
import com.tradculture.service.event.EventRegistrationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 活动报名记录 接口。
 */
@RestController
@RequestMapping("/api/event/event-registration")
@RequiredArgsConstructor
@Tag(name = "文化活动 - 活动报名记录")
public class EventRegistrationController {

    private final EventRegistrationService eventRegistrationService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<EventRegistration>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Integer status,
            @RequestParam(required = false) Long eventId,
            @RequestParam(required = false) Long userId,
            @RequestParam(required = false) String keyword) {
        LambdaQueryWrapper<EventRegistration> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(status != null, EventRegistration::getStatus, status);
        wrapper.eq(eventId != null, EventRegistration::getEventId, eventId);
        wrapper.eq(userId != null, EventRegistration::getUserId, userId);
        if (org.springframework.util.StringUtils.hasText(keyword)) {
            wrapper.and(w -> w.like(EventRegistration::getContactName, keyword));
        }
        wrapper.orderByDesc(EventRegistration::getCreatedAt);
        return Result.success(PageResult.of(eventRegistrationService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<EventRegistration>> list() {
        return Result.success(eventRegistrationService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<EventRegistration> getById(@PathVariable Long id) {
        return Result.success(eventRegistrationService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody EventRegistration entity) {
        return eventRegistrationService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody EventRegistration entity) {
        return eventRegistrationService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return eventRegistrationService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 event_id 查询列表。
     */
    @GetMapping("/list-by-event-id")
    @Operation(summary = "根据 event_id 查询列表")
    public Result<List<EventRegistration>> listByEventId(@RequestParam Long eventId) {
        return Result.success(eventRegistrationService.listByEventId(eventId));
    }

    /**
     * 根据 user_id 查询列表。
     */
    @GetMapping("/list-by-user-id")
    @Operation(summary = "根据 user_id 查询列表")
    public Result<List<EventRegistration>> listByUserId(@RequestParam Long userId) {
        return Result.success(eventRegistrationService.listByUserId(userId));
    }

    /**
     * 根据状态查询列表。
     */
    @GetMapping("/list-by-status")
    @Operation(summary = "根据状态查询列表")
    public Result<List<EventRegistration>> listByStatus(@RequestParam Integer status) {
        return Result.success(eventRegistrationService.listByStatus(status));
    }
}