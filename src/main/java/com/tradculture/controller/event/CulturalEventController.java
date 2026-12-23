package com.tradculture.controller.event;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.event.CulturalEvent;
import com.tradculture.service.event.CulturalEventService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 文化活动信息 接口。
 */
@RestController
@RequestMapping("/api/event/cultural-event")
@RequiredArgsConstructor
@Tag(name = "文化活动 - 文化活动信息")
public class CulturalEventController {

    private final CulturalEventService culturalEventService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<CulturalEvent>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Integer status,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) String keyword) {
        LambdaQueryWrapper<CulturalEvent> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(status != null, CulturalEvent::getStatus, status);
        wrapper.eq(categoryId != null, CulturalEvent::getCategoryId, categoryId);
        if (org.springframework.util.StringUtils.hasText(keyword)) {
            wrapper.and(w -> w.like(CulturalEvent::getTitle, keyword));
        }
        wrapper.orderByDesc(CulturalEvent::getCreatedAt);
        return Result.success(PageResult.of(culturalEventService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<CulturalEvent>> list() {
        return Result.success(culturalEventService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<CulturalEvent> getById(@PathVariable Long id) {
        return Result.success(culturalEventService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody CulturalEvent entity) {
        return culturalEventService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody CulturalEvent entity) {
        return culturalEventService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return culturalEventService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 category_id 查询列表。
     */
    @GetMapping("/list-by-category-id")
    @Operation(summary = "根据 category_id 查询列表")
    public Result<List<CulturalEvent>> listByCategoryId(@RequestParam Long categoryId) {
        return Result.success(culturalEventService.listByCategoryId(categoryId));
    }

    /**
     * 根据状态查询列表。
     */
    @GetMapping("/list-by-status")
    @Operation(summary = "根据状态查询列表")
    public Result<List<CulturalEvent>> listByStatus(@RequestParam Integer status) {
        return Result.success(culturalEventService.listByStatus(status));
    }
}