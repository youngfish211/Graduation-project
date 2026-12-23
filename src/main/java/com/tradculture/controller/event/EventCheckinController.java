package com.tradculture.controller.event;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.event.EventCheckin;
import com.tradculture.service.event.EventCheckinService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 签到记录，二维码应使用一次性或限时凭证 接口。
 */
@RestController
@RequestMapping("/api/event/event-checkin")
@RequiredArgsConstructor
@Tag(name = "文化活动 - 签到记录，二维码应使用一次性或限时凭证")
public class EventCheckinController {

    private final EventCheckinService eventCheckinService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<EventCheckin>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Long registrationId,
            @RequestParam(required = false) Long operatorId,
            @RequestParam(required = false) String checkinCode,
            @RequestParam(required = false) String keyword) {
        LambdaQueryWrapper<EventCheckin> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(registrationId != null, EventCheckin::getRegistrationId, registrationId);
        wrapper.eq(operatorId != null, EventCheckin::getOperatorId, operatorId);
        wrapper.like(org.springframework.util.StringUtils.hasText(checkinCode), EventCheckin::getCheckinCode, checkinCode);
        if (org.springframework.util.StringUtils.hasText(keyword)) {
            wrapper.and(w -> w.like(EventCheckin::getCheckinCode, keyword));
        }
        wrapper.orderByDesc(EventCheckin::getCreatedAt);
        return Result.success(PageResult.of(eventCheckinService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<EventCheckin>> list() {
        return Result.success(eventCheckinService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<EventCheckin> getById(@PathVariable Long id) {
        return Result.success(eventCheckinService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody EventCheckin entity) {
        return eventCheckinService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody EventCheckin entity) {
        return eventCheckinService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return eventCheckinService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 registration_id 查询列表。
     */
    @GetMapping("/list-by-registration-id")
    @Operation(summary = "根据 registration_id 查询列表")
    public Result<List<EventCheckin>> listByRegistrationId(@RequestParam Long registrationId) {
        return Result.success(eventCheckinService.listByRegistrationId(registrationId));
    }

    /**
     * 根据 operator_id 查询列表。
     */
    @GetMapping("/list-by-operator-id")
    @Operation(summary = "根据 operator_id 查询列表")
    public Result<List<EventCheckin>> listByOperatorId(@RequestParam Long operatorId) {
        return Result.success(eventCheckinService.listByOperatorId(operatorId));
    }

    /**
     * 根据 checkin_code 查询单条记录。
     */
    @GetMapping("/get-by-checkin-code")
    @Operation(summary = "根据 checkin_code 查询单条记录")
    public Result<EventCheckin> getByCheckinCode(@RequestParam String checkinCode) {
        return Result.success(eventCheckinService.getByCheckinCode(checkinCode));
    }
}