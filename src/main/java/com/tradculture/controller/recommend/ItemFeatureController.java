package com.tradculture.controller.recommend;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.recommend.ItemFeature;
import com.tradculture.service.recommend.ItemFeatureService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 商品/文化内容特征标签，多态关联 接口。
 */
@RestController
@RequestMapping("/api/recommend/item-feature")
@RequiredArgsConstructor
@Tag(name = "画像推荐 - 商品/文化内容特征标签，多态关联")
public class ItemFeatureController {

    private final ItemFeatureService itemFeatureService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<ItemFeature>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) String keyword) {
        LambdaQueryWrapper<ItemFeature> wrapper = new LambdaQueryWrapper<>();
        if (org.springframework.util.StringUtils.hasText(keyword)) {
            wrapper.and(w -> w.like(ItemFeature::getItemType, keyword));
        }
        wrapper.orderByDesc(ItemFeature::getCreatedAt);
        return Result.success(PageResult.of(itemFeatureService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<ItemFeature>> list() {
        return Result.success(itemFeatureService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<ItemFeature> getById(@PathVariable Long id) {
        return Result.success(itemFeatureService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody ItemFeature entity) {
        return itemFeatureService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody ItemFeature entity) {
        return itemFeatureService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return itemFeatureService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }
}