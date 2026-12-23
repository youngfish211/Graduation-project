package com.tradculture.controller.recommend;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.recommend.UserInterest;
import com.tradculture.service.recommend.UserInterestService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 用户兴趣权重 接口。
 */
@RestController
@RequestMapping("/api/recommend/user-interest")
@RequiredArgsConstructor
@Tag(name = "画像推荐 - 用户兴趣权重")
public class UserInterestController {

    private final UserInterestService userInterestService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<UserInterest>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Long userId,
            @RequestParam(required = false) String keyword) {
        LambdaQueryWrapper<UserInterest> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(userId != null, UserInterest::getUserId, userId);
        if (org.springframework.util.StringUtils.hasText(keyword)) {
            wrapper.and(w -> w.like(UserInterest::getInterestType, keyword));
        }
        wrapper.orderByDesc(UserInterest::getCreatedAt);
        return Result.success(PageResult.of(userInterestService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<UserInterest>> list() {
        return Result.success(userInterestService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<UserInterest> getById(@PathVariable Long id) {
        return Result.success(userInterestService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody UserInterest entity) {
        return userInterestService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody UserInterest entity) {
        return userInterestService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return userInterestService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 user_id 查询列表。
     */
    @GetMapping("/list-by-user-id")
    @Operation(summary = "根据 user_id 查询列表")
    public Result<List<UserInterest>> listByUserId(@RequestParam Long userId) {
        return Result.success(userInterestService.listByUserId(userId));
    }
}