package com.tradculture.controller.culture;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.culture.CultureTag;
import com.tradculture.service.culture.CultureTagService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 文化主题/地域/技艺标签 接口。
 */
@RestController
@RequestMapping("/api/culture/culture-tag")
@RequiredArgsConstructor
@Tag(name = "文化目录 - 文化主题/地域/技艺标签")
public class CultureTagController {

    private final CultureTagService cultureTagService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<CultureTag>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) String tagName,
            @RequestParam(required = false) String keyword) {
        LambdaQueryWrapper<CultureTag> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(org.springframework.util.StringUtils.hasText(tagName), CultureTag::getTagName, tagName);
        if (org.springframework.util.StringUtils.hasText(keyword)) {
            wrapper.and(w -> w.like(CultureTag::getTagName, keyword));
        }
        wrapper.orderByDesc(CultureTag::getCreatedAt);
        return Result.success(PageResult.of(cultureTagService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<CultureTag>> list() {
        return Result.success(cultureTagService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<CultureTag> getById(@PathVariable Long id) {
        return Result.success(cultureTagService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody CultureTag entity) {
        return cultureTagService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody CultureTag entity) {
        return cultureTagService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return cultureTagService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 tag_name 查询单条记录。
     */
    @GetMapping("/get-by-tag-name")
    @Operation(summary = "根据 tag_name 查询单条记录")
    public Result<CultureTag> getByTagName(@RequestParam String tagName) {
        return Result.success(cultureTagService.getByTagName(tagName));
    }
}