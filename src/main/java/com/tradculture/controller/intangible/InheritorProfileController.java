package com.tradculture.controller.intangible;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.intangible.InheritorProfile;
import com.tradculture.service.intangible.InheritorProfileService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 传承人公开资料 接口。
 */
@RestController
@RequestMapping("/api/intangible/inheritor-profile")
@RequiredArgsConstructor
@Tag(name = "非遗展示 - 传承人公开资料")
public class InheritorProfileController {

    private final InheritorProfileService inheritorProfileService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<InheritorProfile>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Long userId,
            @RequestParam(required = false) String keyword) {
        LambdaQueryWrapper<InheritorProfile> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(userId != null, InheritorProfile::getUserId, userId);
        if (org.springframework.util.StringUtils.hasText(keyword)) {
            wrapper.and(w -> w.like(InheritorProfile::getName, keyword));
        }
        wrapper.orderByDesc(InheritorProfile::getCreatedAt);
        return Result.success(PageResult.of(inheritorProfileService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<InheritorProfile>> list() {
        return Result.success(inheritorProfileService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<InheritorProfile> getById(@PathVariable Long id) {
        return Result.success(inheritorProfileService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody InheritorProfile entity) {
        return inheritorProfileService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody InheritorProfile entity) {
        return inheritorProfileService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return inheritorProfileService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 user_id 查询列表。
     */
    @GetMapping("/list-by-user-id")
    @Operation(summary = "根据 user_id 查询列表")
    public Result<List<InheritorProfile>> listByUserId(@RequestParam Long userId) {
        return Result.success(inheritorProfileService.listByUserId(userId));
    }
}