package com.tradculture.controller.museum;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.museum.MuseumExhibitionItem;
import com.tradculture.service.museum.MuseumExhibitionItemService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 展览与文物关联 接口。
 */
@RestController
@RequestMapping("/api/museum/museum-exhibition-item")
@RequiredArgsConstructor
@Tag(name = "数字展馆 - 展览与文物关联")
public class MuseumExhibitionItemController {

    private final MuseumExhibitionItemService museumExhibitionItemService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<MuseumExhibitionItem>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Long exhibitionId,
            @RequestParam(required = false) Long artifactId,
            @RequestParam(required = false) String keyword) {
        LambdaQueryWrapper<MuseumExhibitionItem> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(exhibitionId != null, MuseumExhibitionItem::getExhibitionId, exhibitionId);
        wrapper.eq(artifactId != null, MuseumExhibitionItem::getArtifactId, artifactId);
        if (org.springframework.util.StringUtils.hasText(keyword)) {
            wrapper.and(w -> w.like(MuseumExhibitionItem::getSectionTitle, keyword));
        }
        wrapper.orderByDesc(MuseumExhibitionItem::getCreatedAt);
        return Result.success(PageResult.of(museumExhibitionItemService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<MuseumExhibitionItem>> list() {
        return Result.success(museumExhibitionItemService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<MuseumExhibitionItem> getById(@PathVariable Long id) {
        return Result.success(museumExhibitionItemService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody MuseumExhibitionItem entity) {
        return museumExhibitionItemService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody MuseumExhibitionItem entity) {
        return museumExhibitionItemService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return museumExhibitionItemService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 exhibition_id 查询列表。
     */
    @GetMapping("/list-by-exhibition-id")
    @Operation(summary = "根据 exhibition_id 查询列表")
    public Result<List<MuseumExhibitionItem>> listByExhibitionId(@RequestParam Long exhibitionId) {
        return Result.success(museumExhibitionItemService.listByExhibitionId(exhibitionId));
    }

    /**
     * 根据 artifact_id 查询列表。
     */
    @GetMapping("/list-by-artifact-id")
    @Operation(summary = "根据 artifact_id 查询列表")
    public Result<List<MuseumExhibitionItem>> listByArtifactId(@RequestParam Long artifactId) {
        return Result.success(museumExhibitionItemService.listByArtifactId(artifactId));
    }
}