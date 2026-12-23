package com.tradculture.controller.mall;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.mall.Cart;
import com.tradculture.service.mall.CartService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 用户购物车主表 接口。
 */
@RestController
@RequestMapping("/api/mall/cart")
@RequiredArgsConstructor
@Tag(name = "文创商城 - 用户购物车主表")
public class CartController {

    private final CartService cartService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<Cart>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Long userId) {
        LambdaQueryWrapper<Cart> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(userId != null, Cart::getUserId, userId);
        wrapper.orderByDesc(Cart::getCreatedAt);
        return Result.success(PageResult.of(cartService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<Cart>> list() {
        return Result.success(cartService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<Cart> getById(@PathVariable Long id) {
        return Result.success(cartService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody Cart entity) {
        return cartService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody Cart entity) {
        return cartService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return cartService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 user_id 查询列表。
     */
    @GetMapping("/list-by-user-id")
    @Operation(summary = "根据 user_id 查询列表")
    public Result<List<Cart>> listByUserId(@RequestParam Long userId) {
        return Result.success(cartService.listByUserId(userId));
    }
}