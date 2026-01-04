package com.frank.cloud.module.product.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.product.entity.PropertyValueDO;
import com.frank.cloud.module.product.entity.vo.PropertyValuePageReqVO;
import com.frank.cloud.module.product.entity.vo.PropertyValueRespVO;
import com.frank.cloud.module.product.entity.vo.PropertyValueSaveReqVO;
import com.frank.cloud.module.product.service.PropertyValueService;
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
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.singleton;

@Tag(name = "管理后台 - 商品属性值")
@RestController
@RequestMapping("/product/property/value")
@Validated
public class PropertyValueController {

    @Resource
    private PropertyValueService propertyValueService;

    /**
     * 创建属性值
     *
     * @param createReqVO 创建属性值请求
     * @return 属性值 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建属性值")
    @PreAuthorize("@ss.hasPermission('product:property:create')")
    public CommonResult<Long> createPropertyValue(@Valid @RequestBody PropertyValueSaveReqVO createReqVO) {
        return success(propertyValueService.createPropertyValue(createReqVO));
    }

    /**
     * 更新属性值
     *
     * @param updateReqVO 更新属性值请求
     * @return 更新属性值是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新属性值")
    @PreAuthorize("@ss.hasPermission('product:property:update')")
    public CommonResult<Boolean> updatePropertyValue(@Valid @RequestBody PropertyValueSaveReqVO updateReqVO) {
        propertyValueService.updatePropertyValue(updateReqVO);
        return success(true);
    }

    /**
     * 删除属性值
     *
     * @param id 属性值 Id
     * @return 删除属性值是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除属性值")
    @Parameter(name = "id", description = "属性值 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('product:property:delete')")
    public CommonResult<Boolean> deletePropertyValue(@RequestParam("id") Long id) {
        propertyValueService.deletePropertyValue(id);
        return success(true);
    }

    /**
     * 获取属性值
     *
     * @param id 属性值 Id
     * @return 属性值
     */
    @GetMapping("/get")
    @Operation(summary = "获取属性值")
    @Parameter(name = "id", description = "属性值 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('product:property:query')")
    public CommonResult<PropertyValueRespVO> getPropertyValue(@RequestParam("id") Long id) {
        PropertyValueDO value = propertyValueService.getPropertyValue(id);
        return success(BeanUtils.toBean(value, PropertyValueRespVO.class));
    }

    /**
     * 获取属性值分页列表
     *
     * @param pageVO 属性值分页请求
     * @return 属性值分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取属性值分页列表")
    @PreAuthorize("@ss.hasPermission('product:property:query')")
    public CommonResult<PageResult<PropertyValueRespVO>> getPropertyValuePage(@Valid PropertyValuePageReqVO pageVO) {
        PageResult<PropertyValueDO> pageResult = propertyValueService.getPropertyValuePage(pageVO);
        return success(BeanUtils.toBean(pageResult, PropertyValueRespVO.class));
    }

    /**
     * 获取属性值精简列表
     *
     * @param propertyId 属性值 Id
     * @return 属性值精简列表
     */
    @GetMapping("/simple-list")
    @Operation(summary = "获取属性值精简列表")
    @Parameter(name = "propertyId", description = "属性值 Id", required = true, example = "1024")
    public CommonResult<List<PropertyValueRespVO>> getPropertyValueSimpleList(@RequestParam("propertyId") Long propertyId) {
        List<PropertyValueDO> list = propertyValueService.getPropertyValueListByPropertyId(singleton(propertyId));
        // 只返回 id、name 属性
        return success(convertList(list, value -> new PropertyValueRespVO().setId(value.getId()).setName(value.getName())));
    }
}
