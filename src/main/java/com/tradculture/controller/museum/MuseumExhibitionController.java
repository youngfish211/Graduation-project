package com.tradculture.controller.museum;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.museum.MuseumExhibition;
import com.tradculture.service.museum.MuseumExhibitionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 线上展览信息 接口。
 */
@RestController
@RequestMapping("/api/museum/museum-exhibition")
@RequiredArgsConstructor
@Tag(name = "数字展馆 - 线上展览信息")
public class MuseumExhibitionController {

    private final MuseumExhibitionService museumExhibitionService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<MuseumExhibition>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Integer status,
            @RequestParam(required = false) Long coverFileId,
            @RequestParam(required = false) String keyword) {
        LambdaQueryWrapper<MuseumExhibition> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(status != null, MuseumExhibition::getStatus, status);
        wrapper.eq(coverFileId != null, MuseumExhibition::getCoverFileId, coverFileId);
        if (org.springframework.util.StringUtils.hasText(keyword)) {
            wrapper.and(w -> w.like(MuseumExhibition::getTitle, keyword));
        }
        wrapper.orderByDesc(MuseumExhibition::getCreatedAt);
        return Result.success(PageResult.of(museumExhibitionService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<MuseumExhibition>> list() {
        return Result.success(museumExhibitionService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<MuseumExhibition> getById(@PathVariable Long id) {
        return Result.success(museumExhibitionService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody MuseumExhibition entity) {
        return museumExhibitionService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody MuseumExhibition entity) {
        return museumExhibitionService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return museumExhibitionService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 cover_file_id 查询列表。
     */
    @GetMapping("/list-by-cover-file-id")
    @Operation(summary = "根据 cover_file_id 查询列表")
    public Result<List<MuseumExhibition>> listByCoverFileId(@RequestParam Long coverFileId) {
        return Result.success(museumExhibitionService.listByCoverFileId(coverFileId));
    }

    /**
     * 根据状态查询列表。
     */
    @GetMapping("/list-by-status")
    @Operation(summary = "根据状态查询列表")
    public Result<List<MuseumExhibition>> listByStatus(@RequestParam Integer status) {
        return Result.success(museumExhibitionService.listByStatus(status));
    }
}