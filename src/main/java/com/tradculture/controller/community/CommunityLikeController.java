package com.tradculture.controller.community;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.community.CommunityLike;
import com.tradculture.service.community.CommunityLikeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 动态/评论点赞关系，多态关联 接口。
 */
@RestController
@RequestMapping("/api/community/community-like")
@RequiredArgsConstructor
@Tag(name = "文化社区 - 动态/评论点赞关系，多态关联")
public class CommunityLikeController {

    private final CommunityLikeService communityLikeService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<CommunityLike>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Long userId,
            @RequestParam(required = false) String keyword) {
        LambdaQueryWrapper<CommunityLike> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(userId != null, CommunityLike::getUserId, userId);
        if (org.springframework.util.StringUtils.hasText(keyword)) {
            wrapper.and(w -> w.like(CommunityLike::getTargetType, keyword));
        }
        wrapper.orderByDesc(CommunityLike::getCreatedAt);
        return Result.success(PageResult.of(communityLikeService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<CommunityLike>> list() {
        return Result.success(communityLikeService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<CommunityLike> getById(@PathVariable Long id) {
        return Result.success(communityLikeService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody CommunityLike entity) {
        return communityLikeService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody CommunityLike entity) {
        return communityLikeService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return communityLikeService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 user_id 查询列表。
     */
    @GetMapping("/list-by-user-id")
    @Operation(summary = "根据 user_id 查询列表")
    public Result<List<CommunityLike>> listByUserId(@RequestParam Long userId) {
        return Result.success(communityLikeService.listByUserId(userId));
    }

    /**
     * 根据目标类型和目标ID查询列表。
     */
    @GetMapping("/list-by-target")
    @Operation(summary = "根据目标类型和目标ID查询列表")
    public Result<List<CommunityLike>> listByTarget(@RequestParam String targetType, @RequestParam Long targetId) {
        return Result.success(communityLikeService.listByTarget(targetType, targetId));
    }
}