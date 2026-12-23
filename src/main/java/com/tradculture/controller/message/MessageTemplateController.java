package com.tradculture.controller.message;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.message.MessageTemplate;
import com.tradculture.service.message.MessageTemplateService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 站内消息或订阅消息模板 接口。
 */
@RestController
@RequestMapping("/api/message/message-template")
@RequiredArgsConstructor
@Tag(name = "消息通知 - 站内消息或订阅消息模板")
public class MessageTemplateController {

    private final MessageTemplateService messageTemplateService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<MessageTemplate>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Integer status,
            @RequestParam(required = false) String templateCode,
            @RequestParam(required = false) String keyword) {
        LambdaQueryWrapper<MessageTemplate> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(status != null, MessageTemplate::getStatus, status);
        wrapper.like(org.springframework.util.StringUtils.hasText(templateCode), MessageTemplate::getTemplateCode, templateCode);
        if (org.springframework.util.StringUtils.hasText(keyword)) {
            wrapper.and(w -> w.like(MessageTemplate::getTemplateCode, keyword));
        }
        wrapper.orderByDesc(MessageTemplate::getCreatedAt);
        return Result.success(PageResult.of(messageTemplateService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<MessageTemplate>> list() {
        return Result.success(messageTemplateService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<MessageTemplate> getById(@PathVariable Long id) {
        return Result.success(messageTemplateService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody MessageTemplate entity) {
        return messageTemplateService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody MessageTemplate entity) {
        return messageTemplateService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return messageTemplateService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 template_code 查询单条记录。
     */
    @GetMapping("/get-by-template-code")
    @Operation(summary = "根据 template_code 查询单条记录")
    public Result<MessageTemplate> getByTemplateCode(@RequestParam String templateCode) {
        return Result.success(messageTemplateService.getByTemplateCode(templateCode));
    }

    /**
     * 根据状态查询列表。
     */
    @GetMapping("/list-by-status")
    @Operation(summary = "根据状态查询列表")
    public Result<List<MessageTemplate>> listByStatus(@RequestParam Integer status) {
        return Result.success(messageTemplateService.listByStatus(status));
    }
}