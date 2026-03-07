package com.frank.cloud.module.product.api.impl;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.module.api.ProductCategoryApi;
import com.frank.cloud.module.product.service.ProductCategoryService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.Collection;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;

@RestController
@Validated
public class ProductCategoryApiImpl implements ProductCategoryApi {

    @Resource
    private ProductCategoryService productCategoryService;

    @Override
    public CommonResult<Boolean> validateCategoryList(Collection<Long> ids) {
        productCategoryService.validateCategoryList(ids);
        return success(true);
    }
}
