package com.tradculture.controller.recommend;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.recommend.RecommendationImpression;
import com.tradculture.service.recommend.RecommendationImpressionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 推荐曝光明细 接口。
 */
@RestController
@RequestMapping("/api/recommend/recommendation-impression")
@RequiredArgsConstructor
@Tag(name = "画像推荐 - 推荐曝光明细")
public class RecommendationImpressionController {

    private final RecommendationImpressionService recommendationImpressionService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<RecommendationImpression>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Long userId,
            @RequestParam(required = false) Long modelVersionId,
            @RequestParam(required = false) String keyword) {
        LambdaQueryWrapper<RecommendationImpression> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(userId != null, RecommendationImpression::getUserId, userId);
        wrapper.eq(modelVersionId != null, RecommendationImpression::getModelVersionId, modelVersionId);
        if (org.springframework.util.StringUtils.hasText(keyword)) {
            wrapper.and(w -> w.like(RecommendationImpression::getRequestId, keyword));
        }
        wrapper.orderByDesc(RecommendationImpression::getCreatedAt);
        return Result.success(PageResult.of(recommendationImpressionService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<RecommendationImpression>> list() {
        return Result.success(recommendationImpressionService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<RecommendationImpression> getById(@PathVariable Long id) {
        return Result.success(recommendationImpressionService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody RecommendationImpression entity) {
        return recommendationImpressionService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody RecommendationImpression entity) {
        return recommendationImpressionService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return recommendationImpressionService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 user_id 查询列表。
     */
    @GetMapping("/list-by-user-id")
    @Operation(summary = "根据 user_id 查询列表")
    public Result<List<RecommendationImpression>> listByUserId(@RequestParam Long userId) {
        return Result.success(recommendationImpressionService.listByUserId(userId));
    }

    /**
     * 根据 model_version_id 查询列表。
     */
    @GetMapping("/list-by-model-version-id")
    @Operation(summary = "根据 model_version_id 查询列表")
    public Result<List<RecommendationImpression>> listByModelVersionId(@RequestParam Long modelVersionId) {
        return Result.success(recommendationImpressionService.listByModelVersionId(modelVersionId));
    }
}