package com.tradculture.controller.recommend;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.recommend.RecommendationFeedback;
import com.tradculture.service.recommend.RecommendationFeedbackService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 推荐反馈，与曝光记录关联 接口。
 */
@RestController
@RequestMapping("/api/recommend/recommendation-feedback")
@RequiredArgsConstructor
@Tag(name = "画像推荐 - 推荐反馈，与曝光记录关联")
public class RecommendationFeedbackController {

    private final RecommendationFeedbackService recommendationFeedbackService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<RecommendationFeedback>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Long impressionId,
            @RequestParam(required = false) Long orderId) {
        LambdaQueryWrapper<RecommendationFeedback> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(impressionId != null, RecommendationFeedback::getImpressionId, impressionId);
        wrapper.eq(orderId != null, RecommendationFeedback::getOrderId, orderId);
        wrapper.orderByDesc(RecommendationFeedback::getCreatedAt);
        return Result.success(PageResult.of(recommendationFeedbackService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<RecommendationFeedback>> list() {
        return Result.success(recommendationFeedbackService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<RecommendationFeedback> getById(@PathVariable Long id) {
        return Result.success(recommendationFeedbackService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody RecommendationFeedback entity) {
        return recommendationFeedbackService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody RecommendationFeedback entity) {
        return recommendationFeedbackService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return recommendationFeedbackService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 impression_id 查询列表。
     */
    @GetMapping("/list-by-impression-id")
    @Operation(summary = "根据 impression_id 查询列表")
    public Result<List<RecommendationFeedback>> listByImpressionId(@RequestParam Long impressionId) {
        return Result.success(recommendationFeedbackService.listByImpressionId(impressionId));
    }

    /**
     * 根据 order_id 查询列表。
     */
    @GetMapping("/list-by-order-id")
    @Operation(summary = "根据 order_id 查询列表")
    public Result<List<RecommendationFeedback>> listByOrderId(@RequestParam Long orderId) {
        return Result.success(recommendationFeedbackService.listByOrderId(orderId));
    }
}