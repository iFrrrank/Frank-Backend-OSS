package com.frank.cloud.module.trade.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.trade.entity.DeliveryExpressTemplateDO;
import com.frank.cloud.module.trade.entity.convert.DeliveryExpressTemplateConvert;
import com.frank.cloud.module.trade.entity.vo.DeliveryExpressTemplateCreateReqVO;
import com.frank.cloud.module.trade.entity.vo.DeliveryExpressTemplateDetailRespVO;
import com.frank.cloud.module.trade.entity.vo.DeliveryExpressTemplatePageReqVO;
import com.frank.cloud.module.trade.entity.vo.DeliveryExpressTemplateRespVO;
import com.frank.cloud.module.trade.entity.vo.DeliveryExpressTemplateSimpleRespVO;
import com.frank.cloud.module.trade.entity.vo.DeliveryExpressTemplateUpdateReqVO;
import com.frank.cloud.module.trade.service.DeliveryExpressTemplateService;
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
import java.util.Collection;
import java.util.List;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 快递运费模板")
@RestController
@RequestMapping("/trade/delivery/express-template")
@Validated
public class DeliveryExpressTemplateController {

    @Resource
    private DeliveryExpressTemplateService deliveryExpressTemplateService;

    /**
     * 创建快递运费模板
     *
     * @param createReqVO 创建快递运费模板请求
     * @return 快递运费模板 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建快递运费模板")
    @PreAuthorize("@ss.hasPermission('trade:delivery:express-template:create')")
    public CommonResult<Long> createDeliveryExpressTemplate(@Valid @RequestBody DeliveryExpressTemplateCreateReqVO createReqVO) {
        return success(deliveryExpressTemplateService.createDeliveryExpressTemplate(createReqVO));
    }

    /**
     * 更新快递运费模板
     *
     * @param updateReqVO 更新快递运费模板请求
     * @return 更新快递运费模板是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新快递运费模板")
    @PreAuthorize("@ss.hasPermission('trade:delivery:express-template:update')")
    public CommonResult<Boolean> updateDeliveryExpressTemplate(@Valid @RequestBody DeliveryExpressTemplateUpdateReqVO updateReqVO) {
        deliveryExpressTemplateService.updateDeliveryExpressTemplate(updateReqVO);
        return success(true);
    }

    /**
     * 删除快递运费模板
     *
     * @param id 快递运费模板 Id
     * @return 删除快递运费模板是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除快递运费模板")
    @Parameter(name = "id", description = "快递运费模板 Id", required = true)
    @PreAuthorize("@ss.hasPermission('trade:delivery:express-template:delete')")
    public CommonResult<Boolean> deleteDeliveryExpressTemplate(@RequestParam("id") Long id) {
        deliveryExpressTemplateService.deleteDeliveryExpressTemplate(id);
        return success(true);
    }

    /**
     * 获取快递运费模板
     *
     * @param id 快递运费模板 Id
     * @return 快递运费模板
     */
    @GetMapping("/get")
    @Operation(summary = "获取快递运费模板")
    @Parameter(name = "id", description = "快递运费模板 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('trade:delivery:express-template:query')")
    public CommonResult<DeliveryExpressTemplateDetailRespVO> getDeliveryExpressTemplate(@RequestParam("id") Long id) {
        return success(deliveryExpressTemplateService.getDeliveryExpressTemplate(id));
    }

    /**
     * 获取快递运费模板列表
     *
     * @param ids 快递运费模板 Ids
     * @return 快递运费模板列表
     */
    @GetMapping("/list")
    @Operation(summary = "获取快递运费模板列表")
    @Parameter(name = "ids", description = "快递运费模板 Ids", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('trade:delivery:express-template:query')")
    public CommonResult<List<DeliveryExpressTemplateRespVO>> getDeliveryExpressTemplateList(@RequestParam("ids") Collection<Long> ids) {
        List<DeliveryExpressTemplateDO> list = deliveryExpressTemplateService.getDeliveryExpressTemplateList(ids);
        return success(DeliveryExpressTemplateConvert.INSTANCE.convertList(list));
    }

    /**
     * 获取快递模版精简信息列表
     *
     * @return 快递模版精简信息列表
     */
    @GetMapping("/list-all-simple")
    @Operation(summary = "获取快递模版精简信息列表", description = "主要用于前端的下拉选项")
    public CommonResult<List<DeliveryExpressTemplateSimpleRespVO>> getSimpleTemplateList() {
        // 获取运费模版列表，只要开启状态的
        List<DeliveryExpressTemplateDO> list = deliveryExpressTemplateService.getDeliveryExpressTemplateList();
        // 排序后，返回给前端
        return success(DeliveryExpressTemplateConvert.INSTANCE.convertList1(list));
    }

    /**
     * 获取快递运费模板分页列表
     *
     * @param pageVO 快递运费模板分页请求
     * @return 快递运费模板分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取快递运费模板分页列表")
    @PreAuthorize("@ss.hasPermission('trade:delivery:express-template:query')")
    public CommonResult<PageResult<DeliveryExpressTemplateRespVO>> getDeliveryExpressTemplatePage(@Valid DeliveryExpressTemplatePageReqVO pageVO) {
        PageResult<DeliveryExpressTemplateDO> pageResult = deliveryExpressTemplateService.getDeliveryExpressTemplatePage(pageVO);
        return success(DeliveryExpressTemplateConvert.INSTANCE.convertPage(pageResult));
    }
}
