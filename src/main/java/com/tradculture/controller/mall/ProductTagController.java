package com.tradculture.controller.mall;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.mall.ProductTag;
import com.tradculture.service.mall.ProductTagService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 传统工艺/节日主题/文化地域标签 接口。
 */
@RestController
@RequestMapping("/api/mall/product-tag")
@RequiredArgsConstructor
@Tag(name = "文创商城 - 传统工艺/节日主题/文化地域标签")
public class ProductTagController {

    private final ProductTagService productTagService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<ProductTag>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) String tagName,
            @RequestParam(required = false) String keyword) {
        LambdaQueryWrapper<ProductTag> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(org.springframework.util.StringUtils.hasText(tagName), ProductTag::getTagName, tagName);
        if (org.springframework.util.StringUtils.hasText(keyword)) {
            wrapper.and(w -> w.like(ProductTag::getTagName, keyword));
        }
        wrapper.orderByDesc(ProductTag::getCreatedAt);
        return Result.success(PageResult.of(productTagService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<ProductTag>> list() {
        return Result.success(productTagService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<ProductTag> getById(@PathVariable Long id) {
        return Result.success(productTagService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody ProductTag entity) {
        return productTagService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody ProductTag entity) {
        return productTagService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return productTagService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 tag_name 查询单条记录。
     */
    @GetMapping("/get-by-tag-name")
    @Operation(summary = "根据 tag_name 查询单条记录")
    public Result<ProductTag> getByTagName(@RequestParam String tagName) {
        return Result.success(productTagService.getByTagName(tagName));
    }
}