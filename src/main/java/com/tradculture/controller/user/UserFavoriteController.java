package com.tradculture.controller.user;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.user.UserFavorite;
import com.tradculture.service.user.UserFavoriteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 统一收藏表，多态关联由业务层校验 接口。
 */
@RestController
@RequestMapping("/api/user/user-favorite")
@RequiredArgsConstructor
@Tag(name = "用户中心 - 统一收藏表，多态关联由业务层校验")
public class UserFavoriteController {

    private final UserFavoriteService userFavoriteService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<UserFavorite>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Long userId,
            @RequestParam(required = false) String keyword) {
        LambdaQueryWrapper<UserFavorite> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(userId != null, UserFavorite::getUserId, userId);
        if (org.springframework.util.StringUtils.hasText(keyword)) {
            wrapper.and(w -> w.like(UserFavorite::getTargetType, keyword));
        }
        wrapper.orderByDesc(UserFavorite::getCreatedAt);
        return Result.success(PageResult.of(userFavoriteService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<UserFavorite>> list() {
        return Result.success(userFavoriteService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<UserFavorite> getById(@PathVariable Long id) {
        return Result.success(userFavoriteService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody UserFavorite entity) {
        return userFavoriteService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody UserFavorite entity) {
        return userFavoriteService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return userFavoriteService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 user_id 查询列表。
     */
    @GetMapping("/list-by-user-id")
    @Operation(summary = "根据 user_id 查询列表")
    public Result<List<UserFavorite>> listByUserId(@RequestParam Long userId) {
        return Result.success(userFavoriteService.listByUserId(userId));
    }

    /**
     * 根据目标类型和目标ID查询列表。
     */
    @GetMapping("/list-by-target")
    @Operation(summary = "根据目标类型和目标ID查询列表")
    public Result<List<UserFavorite>> listByTarget(@RequestParam String targetType, @RequestParam Long targetId) {
        return Result.success(userFavoriteService.listByTarget(targetType, targetId));
    }
}