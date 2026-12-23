package com.tradculture.controller.community;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.community.CommunityPostMedia;
import com.tradculture.service.community.CommunityPostMediaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 动态图片或视频附件 接口。
 */
@RestController
@RequestMapping("/api/community/community-post-media")
@RequiredArgsConstructor
@Tag(name = "文化社区 - 动态图片或视频附件")
public class CommunityPostMediaController {

    private final CommunityPostMediaService communityPostMediaService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<CommunityPostMedia>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Long postId,
            @RequestParam(required = false) Long fileId) {
        LambdaQueryWrapper<CommunityPostMedia> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(postId != null, CommunityPostMedia::getPostId, postId);
        wrapper.eq(fileId != null, CommunityPostMedia::getFileId, fileId);
        wrapper.orderByDesc(CommunityPostMedia::getCreatedAt);
        return Result.success(PageResult.of(communityPostMediaService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<CommunityPostMedia>> list() {
        return Result.success(communityPostMediaService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<CommunityPostMedia> getById(@PathVariable Long id) {
        return Result.success(communityPostMediaService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody CommunityPostMedia entity) {
        return communityPostMediaService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody CommunityPostMedia entity) {
        return communityPostMediaService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return communityPostMediaService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 post_id 查询列表。
     */
    @GetMapping("/list-by-post-id")
    @Operation(summary = "根据 post_id 查询列表")
    public Result<List<CommunityPostMedia>> listByPostId(@RequestParam Long postId) {
        return Result.success(communityPostMediaService.listByPostId(postId));
    }

    /**
     * 根据 file_id 查询列表。
     */
    @GetMapping("/list-by-file-id")
    @Operation(summary = "根据 file_id 查询列表")
    public Result<List<CommunityPostMedia>> listByFileId(@RequestParam Long fileId) {
        return Result.success(communityPostMediaService.listByFileId(fileId));
    }
}