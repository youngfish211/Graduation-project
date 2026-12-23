package com.tradculture.controller.recommend;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.recommend.UserBehavior;
import com.tradculture.service.recommend.UserBehaviorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 行为事件明细，高频日志可按月分区或归档 接口。
 */
@RestController
@RequestMapping("/api/recommend/user-behavior")
@RequiredArgsConstructor
@Tag(name = "画像推荐 - 行为事件明细，高频日志可按月分区或归档")
public class UserBehaviorController {

    private final UserBehaviorService userBehaviorService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<UserBehavior>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Long userId,
            @RequestParam(required = false) String keyword) {
        LambdaQueryWrapper<UserBehavior> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(userId != null, UserBehavior::getUserId, userId);
        if (org.springframework.util.StringUtils.hasText(keyword)) {
            wrapper.and(w -> w.like(UserBehavior::getAnonymousId, keyword));
        }
        wrapper.orderByDesc(UserBehavior::getCreatedAt);
        return Result.success(PageResult.of(userBehaviorService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<UserBehavior>> list() {
        return Result.success(userBehaviorService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<UserBehavior> getById(@PathVariable Long id) {
        return Result.success(userBehaviorService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody UserBehavior entity) {
        return userBehaviorService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody UserBehavior entity) {
        return userBehaviorService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return userBehaviorService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 user_id 查询列表。
     */
    @GetMapping("/list-by-user-id")
    @Operation(summary = "根据 user_id 查询列表")
    public Result<List<UserBehavior>> listByUserId(@RequestParam Long userId) {
        return Result.success(userBehaviorService.listByUserId(userId));
    }

    /**
     * 根据目标类型和目标ID查询列表。
     */
    @GetMapping("/list-by-target")
    @Operation(summary = "根据目标类型和目标ID查询列表")
    public Result<List<UserBehavior>> listByTarget(@RequestParam String targetType, @RequestParam Long targetId) {
        return Result.success(userBehaviorService.listByTarget(targetType, targetId));
    }
}