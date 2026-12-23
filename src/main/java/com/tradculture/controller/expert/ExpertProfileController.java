package com.tradculture.controller.expert;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.expert.ExpertProfile;
import com.tradculture.service.expert.ExpertProfileService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 认证通过后的专家公开档案 接口。
 */
@RestController
@RequestMapping("/api/expert/expert-profile")
@RequiredArgsConstructor
@Tag(name = "专家交流 - 认证通过后的专家公开档案")
public class ExpertProfileController {

    private final ExpertProfileService expertProfileService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<ExpertProfile>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Long userId,
            @RequestParam(required = false) String keyword) {
        LambdaQueryWrapper<ExpertProfile> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(userId != null, ExpertProfile::getUserId, userId);
        if (org.springframework.util.StringUtils.hasText(keyword)) {
            wrapper.and(w -> w.like(ExpertProfile::getTitle, keyword));
        }
        wrapper.orderByDesc(ExpertProfile::getCreatedAt);
        return Result.success(PageResult.of(expertProfileService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<ExpertProfile>> list() {
        return Result.success(expertProfileService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<ExpertProfile> getById(@PathVariable Long id) {
        return Result.success(expertProfileService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody ExpertProfile entity) {
        return expertProfileService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody ExpertProfile entity) {
        return expertProfileService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return expertProfileService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 user_id 查询列表。
     */
    @GetMapping("/list-by-user-id")
    @Operation(summary = "根据 user_id 查询列表")
    public Result<List<ExpertProfile>> listByUserId(@RequestParam Long userId) {
        return Result.success(expertProfileService.listByUserId(userId));
    }
}