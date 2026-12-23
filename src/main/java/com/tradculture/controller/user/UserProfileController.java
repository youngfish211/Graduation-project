package com.tradculture.controller.user;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.user.UserProfile;
import com.tradculture.service.user.UserProfileService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 个人资料扩展表 接口。
 */
@RestController
@RequestMapping("/api/user/user-profile")
@RequiredArgsConstructor
@Tag(name = "用户中心 - 个人资料扩展表")
public class UserProfileController {

    private final UserProfileService userProfileService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<UserProfile>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Long userId,
            @RequestParam(required = false) Long avatarFileId,
            @RequestParam(required = false) Long regionId,
            @RequestParam(required = false) String keyword) {
        LambdaQueryWrapper<UserProfile> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(userId != null, UserProfile::getUserId, userId);
        wrapper.eq(avatarFileId != null, UserProfile::getAvatarFileId, avatarFileId);
        wrapper.eq(regionId != null, UserProfile::getRegionId, regionId);
        if (org.springframework.util.StringUtils.hasText(keyword)) {
            wrapper.and(w -> w.like(UserProfile::getNickname, keyword));
        }
        wrapper.orderByDesc(UserProfile::getCreatedAt);
        return Result.success(PageResult.of(userProfileService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<UserProfile>> list() {
        return Result.success(userProfileService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<UserProfile> getById(@PathVariable Long id) {
        return Result.success(userProfileService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody UserProfile entity) {
        return userProfileService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody UserProfile entity) {
        return userProfileService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return userProfileService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 user_id 查询列表。
     */
    @GetMapping("/list-by-user-id")
    @Operation(summary = "根据 user_id 查询列表")
    public Result<List<UserProfile>> listByUserId(@RequestParam Long userId) {
        return Result.success(userProfileService.listByUserId(userId));
    }

    /**
     * 根据 avatar_file_id 查询列表。
     */
    @GetMapping("/list-by-avatar-file-id")
    @Operation(summary = "根据 avatar_file_id 查询列表")
    public Result<List<UserProfile>> listByAvatarFileId(@RequestParam Long avatarFileId) {
        return Result.success(userProfileService.listByAvatarFileId(avatarFileId));
    }

    /**
     * 根据 region_id 查询列表。
     */
    @GetMapping("/list-by-region-id")
    @Operation(summary = "根据 region_id 查询列表")
    public Result<List<UserProfile>> listByRegionId(@RequestParam Long regionId) {
        return Result.success(userProfileService.listByRegionId(regionId));
    }
}