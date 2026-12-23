package com.tradculture.controller.community;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.community.CommunityComment;
import com.tradculture.service.community.CommunityCommentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 动态评论及回复 接口。
 */
@RestController
@RequestMapping("/api/community/community-comment")
@RequiredArgsConstructor
@Tag(name = "文化社区 - 动态评论及回复")
public class CommunityCommentController {

    private final CommunityCommentService communityCommentService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<CommunityComment>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Integer status,
            @RequestParam(required = false) Long postId,
            @RequestParam(required = false) Long userId,
            @RequestParam(required = false) Long parentId,
            @RequestParam(required = false) String keyword) {
        LambdaQueryWrapper<CommunityComment> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(status != null, CommunityComment::getStatus, status);
        wrapper.eq(postId != null, CommunityComment::getPostId, postId);
        wrapper.eq(userId != null, CommunityComment::getUserId, userId);
        wrapper.eq(parentId != null, CommunityComment::getParentId, parentId);
        if (org.springframework.util.StringUtils.hasText(keyword)) {
            wrapper.and(w -> w.like(CommunityComment::getContent, keyword));
        }
        wrapper.orderByDesc(CommunityComment::getCreatedAt);
        return Result.success(PageResult.of(communityCommentService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<CommunityComment>> list() {
        return Result.success(communityCommentService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<CommunityComment> getById(@PathVariable Long id) {
        return Result.success(communityCommentService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody CommunityComment entity) {
        return communityCommentService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody CommunityComment entity) {
        return communityCommentService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return communityCommentService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 post_id 查询列表。
     */
    @GetMapping("/list-by-post-id")
    @Operation(summary = "根据 post_id 查询列表")
    public Result<List<CommunityComment>> listByPostId(@RequestParam Long postId) {
        return Result.success(communityCommentService.listByPostId(postId));
    }

    /**
     * 根据 user_id 查询列表。
     */
    @GetMapping("/list-by-user-id")
    @Operation(summary = "根据 user_id 查询列表")
    public Result<List<CommunityComment>> listByUserId(@RequestParam Long userId) {
        return Result.success(communityCommentService.listByUserId(userId));
    }

    /**
     * 根据 parent_id 查询列表。
     */
    @GetMapping("/list-by-parent-id")
    @Operation(summary = "根据 parent_id 查询列表")
    public Result<List<CommunityComment>> listByParentId(@RequestParam Long parentId) {
        return Result.success(communityCommentService.listByParentId(parentId));
    }

    /**
     * 根据状态查询列表。
     */
    @GetMapping("/list-by-status")
    @Operation(summary = "根据状态查询列表")
    public Result<List<CommunityComment>> listByStatus(@RequestParam Integer status) {
        return Result.success(communityCommentService.listByStatus(status));
    }
}