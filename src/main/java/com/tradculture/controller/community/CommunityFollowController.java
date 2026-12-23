package com.tradculture.controller.community;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.community.CommunityFollow;
import com.tradculture.service.community.CommunityFollowService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 用户关注关系 接口。
 */
@RestController
@RequestMapping("/api/community/community-follow")
@RequiredArgsConstructor
@Tag(name = "文化社区 - 用户关注关系")
public class CommunityFollowController {

    private final CommunityFollowService communityFollowService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<CommunityFollow>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Long followerId,
            @RequestParam(required = false) Long followeeId) {
        LambdaQueryWrapper<CommunityFollow> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(followerId != null, CommunityFollow::getFollowerId, followerId);
        wrapper.eq(followeeId != null, CommunityFollow::getFolloweeId, followeeId);
        wrapper.orderByDesc(CommunityFollow::getCreatedAt);
        return Result.success(PageResult.of(communityFollowService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<CommunityFollow>> list() {
        return Result.success(communityFollowService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<CommunityFollow> getById(@PathVariable Long id) {
        return Result.success(communityFollowService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody CommunityFollow entity) {
        return communityFollowService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody CommunityFollow entity) {
        return communityFollowService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return communityFollowService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 follower_id 查询列表。
     */
    @GetMapping("/list-by-follower-id")
    @Operation(summary = "根据 follower_id 查询列表")
    public Result<List<CommunityFollow>> listByFollowerId(@RequestParam Long followerId) {
        return Result.success(communityFollowService.listByFollowerId(followerId));
    }

    /**
     * 根据 followee_id 查询列表。
     */
    @GetMapping("/list-by-followee-id")
    @Operation(summary = "根据 followee_id 查询列表")
    public Result<List<CommunityFollow>> listByFolloweeId(@RequestParam Long followeeId) {
        return Result.success(communityFollowService.listByFolloweeId(followeeId));
    }
}