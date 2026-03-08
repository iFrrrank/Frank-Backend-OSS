package com.frank.cloud.module.promotion.api.impl;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.module.api.SeckillActivityApi;
import com.frank.cloud.module.api.dto.SeckillValidateJoinRespDTO;
import com.frank.cloud.module.promotion.service.PromotionSeckillActivityService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;

@RestController
@Validated
public class SeckillActivityApiImpl implements SeckillActivityApi {

    @Resource
    private PromotionSeckillActivityService activityService;

    @Override
    public CommonResult<Boolean> updateSeckillStockDecr(Long id, Long skuId, Integer count) {
        activityService.updateSeckillStockDecr(id, skuId, count);
        return success(true);
    }

    @Override
    public CommonResult<Boolean> updateSeckillStockIncr(Long id, Long skuId, Integer count) {
        activityService.updateSeckillStockIncr(id, skuId, count);
        return success(true);
    }

    @Override
    public CommonResult<SeckillValidateJoinRespDTO> validateJoinSeckill(Long activityId, Long skuId, Integer count) {
        return success(activityService.validateJoinSeckill(activityId, skuId, count));
    }
}
