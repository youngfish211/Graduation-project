package com.tradculture.controller.message;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.message.PushDeliveryLog;
import com.tradculture.service.message.PushDeliveryLogService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 推送尝试、渠道返回状态和失败原因 接口。
 */
@RestController
@RequestMapping("/api/message/push-delivery-log")
@RequiredArgsConstructor
@Tag(name = "消息通知 - 推送尝试、渠道返回状态和失败原因")
public class PushDeliveryLogController {

    private final PushDeliveryLogService pushDeliveryLogService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<PushDeliveryLog>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Integer status,
            @RequestParam(required = false) Long userId,
            @RequestParam(required = false) Long messageId,
            @RequestParam(required = false) String keyword) {
        LambdaQueryWrapper<PushDeliveryLog> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(status != null, PushDeliveryLog::getStatus, status);
        wrapper.eq(userId != null, PushDeliveryLog::getUserId, userId);
        wrapper.eq(messageId != null, PushDeliveryLog::getMessageId, messageId);
        if (org.springframework.util.StringUtils.hasText(keyword)) {
            wrapper.and(w -> w.like(PushDeliveryLog::getChannel, keyword));
        }
        wrapper.orderByDesc(PushDeliveryLog::getCreatedAt);
        return Result.success(PageResult.of(pushDeliveryLogService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<PushDeliveryLog>> list() {
        return Result.success(pushDeliveryLogService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<PushDeliveryLog> getById(@PathVariable Long id) {
        return Result.success(pushDeliveryLogService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody PushDeliveryLog entity) {
        return pushDeliveryLogService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody PushDeliveryLog entity) {
        return pushDeliveryLogService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return pushDeliveryLogService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 user_id 查询列表。
     */
    @GetMapping("/list-by-user-id")
    @Operation(summary = "根据 user_id 查询列表")
    public Result<List<PushDeliveryLog>> listByUserId(@RequestParam Long userId) {
        return Result.success(pushDeliveryLogService.listByUserId(userId));
    }

    /**
     * 根据 message_id 查询列表。
     */
    @GetMapping("/list-by-message-id")
    @Operation(summary = "根据 message_id 查询列表")
    public Result<List<PushDeliveryLog>> listByMessageId(@RequestParam Long messageId) {
        return Result.success(pushDeliveryLogService.listByMessageId(messageId));
    }

    /**
     * 根据状态查询列表。
     */
    @GetMapping("/list-by-status")
    @Operation(summary = "根据状态查询列表")
    public Result<List<PushDeliveryLog>> listByStatus(@RequestParam Integer status) {
        return Result.success(pushDeliveryLogService.listByStatus(status));
    }
}