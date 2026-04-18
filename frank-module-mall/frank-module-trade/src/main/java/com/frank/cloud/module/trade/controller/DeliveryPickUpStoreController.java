package com.frank.cloud.module.trade.controller;

import cn.hutool.core.collection.CollUtil;
import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.api.AdminUserApi;
import com.frank.cloud.module.api.dto.AdminUserRespDTO;
import com.frank.cloud.module.trade.entity.DeliveryPickUpStoreDO;
import com.frank.cloud.module.trade.entity.convert.DeliveryPickUpStoreConvert;
import com.frank.cloud.module.trade.entity.vo.DeliveryPickUpBindReqVO;
import com.frank.cloud.module.trade.entity.vo.DeliveryPickUpStoreCreateReqVO;
import com.frank.cloud.module.trade.entity.vo.DeliveryPickUpStorePageReqVO;
import com.frank.cloud.module.trade.entity.vo.DeliveryPickUpStoreRespVO;
import com.frank.cloud.module.trade.entity.vo.DeliveryPickUpStoreSimpleRespVO;
import com.frank.cloud.module.trade.entity.vo.DeliveryPickUpStoreUpdateReqVO;
import com.frank.cloud.module.trade.entity.vo.UserSimpleBaseVO;
import com.frank.cloud.module.trade.service.DeliveryPickUpStoreService;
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

@Tag(name = "管理后台 - 自提门店")
@RestController
@RequestMapping("/trade/delivery/pick-up-store")
@Validated
public class DeliveryPickUpStoreController {

    @Resource
    private DeliveryPickUpStoreService deliveryPickUpStoreService;

    @Resource
    private AdminUserApi adminUserApi;

    /**
     * 创建自提门店
     *
     * @param createReqVO 创建自提门店请求
     * @return 自提门店 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建自提门店")
    @PreAuthorize("@ss.hasPermission('trade:delivery:pick-up-store:create')")
    public CommonResult<Long> createDeliveryPickUpStore(@Valid @RequestBody DeliveryPickUpStoreCreateReqVO createReqVO) {
        return success(deliveryPickUpStoreService.createDeliveryPickUpStore(createReqVO));
    }

    /**
     * 更新自提门店
     *
     * @param updateReqVO 更新自提门店请求
     * @return 更新自提门店是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新自提门店")
    @PreAuthorize("@ss.hasPermission('trade:delivery:pick-up-store:update')")
    public CommonResult<Boolean> updateDeliveryPickUpStore(@Valid @RequestBody DeliveryPickUpStoreUpdateReqVO updateReqVO) {
        deliveryPickUpStoreService.updateDeliveryPickUpStore(updateReqVO);
        return success(true);
    }

    /**
     * 删除自提门店
     *
     * @param id 自提门店 Id
     * @return 删除自提门店是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除自提门店")
    @Parameter(name = "id", description = "自提门店 Id", required = true)
    @PreAuthorize("@ss.hasPermission('trade:delivery:pick-up-store:delete')")
    public CommonResult<Boolean> deleteDeliveryPickUpStore(@RequestParam("id") Long id) {
        deliveryPickUpStoreService.deleteDeliveryPickUpStore(id);
        return success(true);
    }

    /**
     * 获取自提门店
     *
     * @param id 自提门店 Id
     * @return 自提门店
     */
    @GetMapping("/get")
    @Operation(summary = "获取自提门店")
    @Parameter(name = "id", description = "自提门店 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('trade:delivery:pick-up-store:query')")
    public CommonResult<DeliveryPickUpStoreRespVO> getDeliveryPickUpStore(@RequestParam("id") Long id) {
        DeliveryPickUpStoreDO deliveryPickUpStore = deliveryPickUpStoreService.getDeliveryPickUpStore(id);
        if (deliveryPickUpStore == null) {
            return success(null);
        }
        List<AdminUserRespDTO> verifyUsers = CollUtil.isNotEmpty(deliveryPickUpStore.getVerifyUserIds()) ? adminUserApi.getUserList(deliveryPickUpStore.getVerifyUserIds()).getCheckedData() : null;
        return success(BeanUtils.toBean(deliveryPickUpStore, DeliveryPickUpStoreRespVO.class).setVerifyUsers(BeanUtils.toBean(verifyUsers, UserSimpleBaseVO.class)));
    }

    /**
     * 获取自提门店精简信息列表
     *
     * @return 自提门店精简信息列表
     */
    @GetMapping("/simple-list")
    @Operation(summary = "获取自提门店精简信息列表")
    public CommonResult<List<DeliveryPickUpStoreSimpleRespVO>> getSimpleDeliveryPickUpStoreList() {
        List<DeliveryPickUpStoreDO> list = deliveryPickUpStoreService.getDeliveryPickUpStoreListByStatus(CommonStatusEnum.ENABLE.getStatus());
        return success(DeliveryPickUpStoreConvert.INSTANCE.convertList1(list));
    }

    /**
     * 获取自提门店列表
     *
     * @param ids 自提门店列表 Ids
     * @return 自提门店列表
     */
    @GetMapping("/list")
    @Operation(summary = "获取自提门店列表")
    @Parameter(name = "ids", description = "自提门店列表 Ids", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('trade:delivery:pick-up-store:query')")
    public CommonResult<List<DeliveryPickUpStoreRespVO>> getDeliveryPickUpStoreList(@RequestParam("ids") Collection<Long> ids) {
        List<DeliveryPickUpStoreDO> list = deliveryPickUpStoreService.getDeliveryPickUpStoreList(ids);
        return success(DeliveryPickUpStoreConvert.INSTANCE.convertList(list));
    }

    /**
     * 获取自提门店分页列表
     *
     * @param pageVO 自提门店分页请求
     * @return 自提门店分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取自提门店分页列表")
    @PreAuthorize("@ss.hasPermission('trade:delivery:pick-up-store:query')")
    public CommonResult<PageResult<DeliveryPickUpStoreRespVO>> getDeliveryPickUpStorePage(@Valid DeliveryPickUpStorePageReqVO pageVO) {
        PageResult<DeliveryPickUpStoreDO> pageResult = deliveryPickUpStoreService.getDeliveryPickUpStorePage(pageVO);
        return success(DeliveryPickUpStoreConvert.INSTANCE.convertPage(pageResult));
    }

    /**
     * 绑定自提店员
     *
     * @param bindReqVO 自提门店绑定核销人请求
     * @return 绑定自提店员是否成功
     */
    @PostMapping("/bind")
    @Operation(summary = "绑定自提店员")
    @PreAuthorize("@ss.hasPermission('trade:delivery:pick-up-store:create')")
    public CommonResult<Boolean> bindDeliveryPickUpStore(@Valid @RequestBody DeliveryPickUpBindReqVO bindReqVO) {
        deliveryPickUpStoreService.bindDeliveryPickUpStore(bindReqVO);
        return success(true);
    }
}
