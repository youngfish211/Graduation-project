package com.tradculture.controller.message;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.message.PushPreference;
import com.tradculture.service.message.PushPreferenceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 按商品/活动/文化资讯等类别管理推送偏好 接口。
 */
@RestController
@RequestMapping("/api/message/push-preference")
@RequiredArgsConstructor
@Tag(name = "消息通知 - 按商品/活动/文化资讯等类别管理推送偏好")
public class PushPreferenceController {

    private final PushPreferenceService pushPreferenceService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<PushPreference>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Long userId,
            @RequestParam(required = false) String keyword) {
        LambdaQueryWrapper<PushPreference> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(userId != null, PushPreference::getUserId, userId);
        if (org.springframework.util.StringUtils.hasText(keyword)) {
            wrapper.and(w -> w.like(PushPreference::getCategory, keyword));
        }
        wrapper.orderByDesc(PushPreference::getCreatedAt);
        return Result.success(PageResult.of(pushPreferenceService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<PushPreference>> list() {
        return Result.success(pushPreferenceService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<PushPreference> getById(@PathVariable Long id) {
        return Result.success(pushPreferenceService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody PushPreference entity) {
        return pushPreferenceService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody PushPreference entity) {
        return pushPreferenceService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return pushPreferenceService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 user_id 查询列表。
     */
    @GetMapping("/list-by-user-id")
    @Operation(summary = "根据 user_id 查询列表")
    public Result<List<PushPreference>> listByUserId(@RequestParam Long userId) {
        return Result.success(pushPreferenceService.listByUserId(userId));
    }
}