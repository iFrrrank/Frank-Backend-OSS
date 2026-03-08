package com.frank.cloud.module.promotion.api.impl;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.module.api.PointActivityApi;
import com.frank.cloud.module.api.dto.PointValidateJoinRespDTO;
import com.frank.cloud.module.promotion.service.PromotionPointActivityService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;

@RestController
@Validated
public class PointActivityApiImpl implements PointActivityApi {

    @Resource
    private PromotionPointActivityService pointActivityService;

    @Override
    public CommonResult<PointValidateJoinRespDTO> validateJoinPointActivity(Long activityId, Long skuId, Integer count) {
        return success(pointActivityService.validateJoinPointActivity(activityId, skuId, count));
    }

    @Override
    public CommonResult<Boolean> updatePointStockDecr(Long id, Long skuId, Integer count) {
        pointActivityService.updatePointStockDecr(id, skuId, count);
        return success(true);
    }

    @Override
    public CommonResult<Boolean> updatePointStockIncr(Long id, Long skuId, Integer count) {
        pointActivityService.updatePointStockIncr(id, skuId, count);
        return success(true);
    }
}
