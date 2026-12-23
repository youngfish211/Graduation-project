package com.tradculture.controller.mall;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.mall.CartItem;
import com.tradculture.service.mall.CartItemService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 购物车SKU条目，加入购物车不锁定库存 接口。
 */
@RestController
@RequestMapping("/api/mall/cart-item")
@RequiredArgsConstructor
@Tag(name = "文创商城 - 购物车SKU条目，加入购物车不锁定库存")
public class CartItemController {

    private final CartItemService cartItemService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<CartItem>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Long cartId,
            @RequestParam(required = false) Long skuId) {
        LambdaQueryWrapper<CartItem> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(cartId != null, CartItem::getCartId, cartId);
        wrapper.eq(skuId != null, CartItem::getSkuId, skuId);
        wrapper.orderByDesc(CartItem::getCreatedAt);
        return Result.success(PageResult.of(cartItemService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<CartItem>> list() {
        return Result.success(cartItemService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<CartItem> getById(@PathVariable Long id) {
        return Result.success(cartItemService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody CartItem entity) {
        return cartItemService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody CartItem entity) {
        return cartItemService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return cartItemService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 cart_id 查询列表。
     */
    @GetMapping("/list-by-cart-id")
    @Operation(summary = "根据 cart_id 查询列表")
    public Result<List<CartItem>> listByCartId(@RequestParam Long cartId) {
        return Result.success(cartItemService.listByCartId(cartId));
    }

    /**
     * 根据 sku_id 查询列表。
     */
    @GetMapping("/list-by-sku-id")
    @Operation(summary = "根据 sku_id 查询列表")
    public Result<List<CartItem>> listBySkuId(@RequestParam Long skuId) {
        return Result.success(cartItemService.listBySkuId(skuId));
    }
}