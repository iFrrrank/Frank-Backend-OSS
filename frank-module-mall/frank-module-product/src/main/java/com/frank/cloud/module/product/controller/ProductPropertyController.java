package com.frank.cloud.module.product.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.product.entity.ProductPropertyDO;
import com.frank.cloud.module.product.entity.vo.ProductPropertyPageReqVO;
import com.frank.cloud.module.product.entity.vo.ProductPropertyRespVO;
import com.frank.cloud.module.product.entity.vo.ProductPropertySaveReqVO;
import com.frank.cloud.module.product.service.ProductPropertyService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.List;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;

@Tag(name = "管理后台 - 商品属性项")
@RestController
@RequestMapping("/product/property")
@Validated
public class ProductPropertyController {

    @Resource
    private ProductPropertyService propertyService;

    /**
     * 创建属性
     *
     * @param createReqVO 创建属性请求
     * @return 属性 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建属性")
    @PreAuthorize("@ss.hasPermission('product:property:create')")
    public CommonResult<Long> createProperty(@Valid @RequestBody ProductPropertySaveReqVO createReqVO) {
        return success(propertyService.createProperty(createReqVO));
    }

    /**
     * 更新属性
     *
     * @param updateReqVO 更新属性请求
     * @return 更新属性是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新属性")
    @PreAuthorize("@ss.hasPermission('product:property:update')")
    public CommonResult<Boolean> updateProperty(@Valid @RequestBody ProductPropertySaveReqVO updateReqVO) {
        propertyService.updateProperty(updateReqVO);
        return success(true);
    }

    /**
     * 删除属性
     *
     * @param id 属性 Id
     * @return 删除属性是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除属性")
    @Parameter(name = "id", description = "属性 Id", required = true)
    @PreAuthorize("@ss.hasPermission('product:property:delete')")
    public CommonResult<Boolean> deleteProperty(@RequestParam("id") Long id) {
        propertyService.deleteProperty(id);
        return success(true);
    }

    /**
     * 获取属性
     *
     * @param id 属性 Id
     * @return 属性
     */
    @GetMapping("/get")
    @Operation(summary = "获取属性")
    @Parameter(name = "id", description = "属性 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('product:property:query')")
    public CommonResult<ProductPropertyRespVO> getProperty(@RequestParam("id") Long id) {
        ProductPropertyDO property = propertyService.getProperty(id);
        return success(BeanUtils.toBean(property, ProductPropertyRespVO.class));
    }

    /**
     * 获取属性分页列表
     *
     * @param pageVO 属性分页列表请求
     * @return 属性分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取属性分页列表")
    @PreAuthorize("@ss.hasPermission('product:property:query')")
    public CommonResult<PageResult<ProductPropertyRespVO>> getPropertyPage(@Valid ProductPropertyPageReqVO pageVO) {
        PageResult<ProductPropertyDO> pageResult = propertyService.getPropertyPage(pageVO);
        return success(BeanUtils.toBean(pageResult, ProductPropertyRespVO.class));
    }

    /**
     * 获取属性项精简列表
     *
     * @return 属性项精简列表
     */
    @GetMapping("/simple-list")
    @Operation(summary = "获取属性项精简列表")
    public CommonResult<List<ProductPropertyRespVO>> getPropertySimpleList() {
        List<ProductPropertyDO> list = propertyService.getPropertySimpleList();
        // 只返回 id、name 属性
        return success(convertList(list, property -> new ProductPropertyRespVO().setId(property.getId()).setName(property.getName())));
    }
}
