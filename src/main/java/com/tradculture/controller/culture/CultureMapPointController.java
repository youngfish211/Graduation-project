package com.tradculture.controller.culture;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.culture.CultureMapPoint;
import com.tradculture.service.culture.CultureMapPointService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 文化地图点位 接口。
 */
@RestController
@RequestMapping("/api/culture/culture-map-point")
@RequiredArgsConstructor
@Tag(name = "文化目录 - 文化地图点位")
public class CultureMapPointController {

    private final CultureMapPointService cultureMapPointService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<CultureMapPoint>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Long regionId,
            @RequestParam(required = false) String keyword) {
        LambdaQueryWrapper<CultureMapPoint> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(regionId != null, CultureMapPoint::getRegionId, regionId);
        if (org.springframework.util.StringUtils.hasText(keyword)) {
            wrapper.and(w -> w.like(CultureMapPoint::getName, keyword));
        }
        wrapper.orderByDesc(CultureMapPoint::getCreatedAt);
        return Result.success(PageResult.of(cultureMapPointService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<CultureMapPoint>> list() {
        return Result.success(cultureMapPointService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<CultureMapPoint> getById(@PathVariable Long id) {
        return Result.success(cultureMapPointService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody CultureMapPoint entity) {
        return cultureMapPointService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody CultureMapPoint entity) {
        return cultureMapPointService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return cultureMapPointService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 region_id 查询列表。
     */
    @GetMapping("/list-by-region-id")
    @Operation(summary = "根据 region_id 查询列表")
    public Result<List<CultureMapPoint>> listByRegionId(@RequestParam Long regionId) {
        return Result.success(cultureMapPointService.listByRegionId(regionId));
    }
}