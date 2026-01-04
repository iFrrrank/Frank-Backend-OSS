package com.frank.cloud.module.product.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.product.entity.PropertyDO;
import com.frank.cloud.module.product.entity.vo.PropertyPageReqVO;
import com.frank.cloud.module.product.entity.vo.PropertyRespVO;
import com.frank.cloud.module.product.entity.vo.PropertySaveReqVO;
import com.frank.cloud.module.product.service.PropertyService;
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
public class PropertyController {

    @Resource
    private PropertyService propertyService;

    /**
     * 创建属性
     *
     * @param createReqVO 创建属性请求
     * @return 属性 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建属性")
    @PreAuthorize("@ss.hasPermission('product:property:create')")
    public CommonResult<Long> createProperty(@Valid @RequestBody PropertySaveReqVO createReqVO) {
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
    public CommonResult<Boolean> updateProperty(@Valid @RequestBody PropertySaveReqVO updateReqVO) {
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
    public CommonResult<PropertyRespVO> getProperty(@RequestParam("id") Long id) {
        PropertyDO property = propertyService.getProperty(id);
        return success(BeanUtils.toBean(property, PropertyRespVO.class));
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
    public CommonResult<PageResult<PropertyRespVO>> getPropertyPage(@Valid PropertyPageReqVO pageVO) {
        PageResult<PropertyDO> pageResult = propertyService.getPropertyPage(pageVO);
        return success(BeanUtils.toBean(pageResult, PropertyRespVO.class));
    }

    /**
     * 获取属性项精简列表
     *
     * @return 属性项精简列表
     */
    @GetMapping("/simple-list")
    @Operation(summary = "获取属性项精简列表")
    public CommonResult<List<PropertyRespVO>> getPropertySimpleList() {
        List<PropertyDO> list = propertyService.getPropertySimpleList();
        // 只返回 id、name 属性
        return success(convertList(list, property -> new PropertyRespVO().setId(property.getId()).setName(property.getName())));
    }
}
