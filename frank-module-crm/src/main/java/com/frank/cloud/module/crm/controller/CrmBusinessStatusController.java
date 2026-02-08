package com.frank.cloud.module.crm.controller;

import cn.hutool.core.collection.CollUtil;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageParam;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.number.NumberUtils;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.api.AdminUserApi;
import com.frank.cloud.module.api.DeptApi;
import com.frank.cloud.module.api.dto.AdminUserRespDTO;
import com.frank.cloud.module.api.dto.DeptRespDTO;
import com.frank.cloud.module.crm.entity.CrmBusinessStatusDO;
import com.frank.cloud.module.crm.entity.CrmBusinessStatusTypeDO;
import com.frank.cloud.module.crm.entity.vo.CrmBusinessStatusRespVO;
import com.frank.cloud.module.crm.entity.vo.CrmBusinessStatusSaveReqVO;
import com.frank.cloud.module.crm.service.CrmBusinessStatusService;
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
import java.util.Map;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSet;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSetByFlatMap;
import static com.frank.cloud.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;

@Tag(name = "管理后台 - CRM 商机状态")
@RestController
@RequestMapping("/crm/business-status")
@Validated
public class CrmBusinessStatusController {

    @Resource
    private CrmBusinessStatusService businessStatusTypeService;

    @Resource
    private AdminUserApi adminUserApi;

    @Resource
    private DeptApi deptApi;

    /**
     * 创建商机状态
     *
     * @param createReqVO 创建商机状态请求
     * @return 商机状态 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建商机状态")
    @PreAuthorize("@ss.hasPermission('crm:business-status:create')")
    public CommonResult<Long> createBusinessStatus(@Valid @RequestBody CrmBusinessStatusSaveReqVO createReqVO) {
        return success(businessStatusTypeService.createBusinessStatus(createReqVO));
    }

    /**
     * 更新商机状态
     *
     * @param updateReqVO 更新商机状态请求
     * @return 更新商机状态是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新商机状态")
    @PreAuthorize("@ss.hasPermission('crm:business-status:update')")
    public CommonResult<Boolean> updateBusinessStatus(@Valid @RequestBody CrmBusinessStatusSaveReqVO updateReqVO) {
        businessStatusTypeService.updateBusinessStatus(updateReqVO);
        return success(true);
    }

    /**
     * 删除商机状态
     *
     * @param id 商机状态 Id
     * @return 删除商机状态是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除商机状态")
    @Parameter(name = "id", description = "商机状态 Id", required = true)
    @PreAuthorize("@ss.hasPermission('crm:business-status:delete')")
    public CommonResult<Boolean> deleteBusinessStatusType(@RequestParam("id") Long id) {
        businessStatusTypeService.deleteBusinessStatusType(id);
        return success(true);
    }

    /**
     * 获取商机状态
     *
     * @param id 商机状态 Id
     * @return 商机状态
     */
    @GetMapping("/get")
    @Operation(summary = "获取商机状态")
    @Parameter(name = "id", description = "商机状态 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('crm:business-status:query')")
    public CommonResult<CrmBusinessStatusRespVO> getBusinessStatusType(@RequestParam("id") Long id) {
        CrmBusinessStatusTypeDO statusType = businessStatusTypeService.getBusinessStatusType(id);
        if (statusType == null) {
            return success(null);
        }
        List<CrmBusinessStatusDO> statuses = businessStatusTypeService.getBusinessStatusListByTypeId(id);
        return success(BeanUtils.toBean(statusType, CrmBusinessStatusRespVO.class, statusTypeVO -> statusTypeVO.setStatuses(BeanUtils.toBean(statuses, CrmBusinessStatusRespVO.Status.class))));
    }

    /**
     * 获取商机状态分页列表
     *
     * @param pageReqVO 商机状态分页请求
     * @return 商机状态分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取商机状态分页列表")
    @PreAuthorize("@ss.hasPermission('crm:business-status:query')")
    public CommonResult<PageResult<CrmBusinessStatusRespVO>> getBusinessStatusPage(@Valid PageParam pageReqVO) {
        // 1. 查询数据
        PageResult<CrmBusinessStatusTypeDO> pageResult = businessStatusTypeService.getBusinessStatusTypePage(pageReqVO);
        if (CollUtil.isEmpty(pageResult.getList())) {
            return success(PageResult.empty(pageResult.getTotal()));
        }
        // 2. 拼接数据
        Map<Long, AdminUserRespDTO> userMap = adminUserApi.getUserMap(convertSet(pageResult.getList(), statusType -> Long.parseLong(statusType.getCreator())));
        Map<Long, DeptRespDTO> deptMap = deptApi.getDeptMap(convertSetByFlatMap(pageResult.getList(), CrmBusinessStatusTypeDO::getDeptIds, Collection::stream));
        return success(BeanUtils.toBean(pageResult, CrmBusinessStatusRespVO.class, statusTypeVO -> {
            statusTypeVO.setCreator(userMap.get(NumberUtils.parseLong(statusTypeVO.getCreator())).getNickname());
            statusTypeVO.setDeptNames(convertList(statusTypeVO.getDeptIds(), deptId -> deptMap.containsKey(deptId) ? deptMap.get(deptId).getName() : null));
        }));
    }

    /**
     * 获取商机状态组列表
     *
     * @return 商机状态组列表
     */
    @GetMapping("/type-simple-list")
    @Operation(summary = "获取商机状态组列表")
    public CommonResult<List<CrmBusinessStatusRespVO>> getBusinessStatusTypeSimpleList() {
        List<CrmBusinessStatusTypeDO> list = businessStatusTypeService.getBusinessStatusTypeList();
        // 过滤掉部门不匹配的
        Long deptId = adminUserApi.getUser(getLoginUserId()).getCheckedData().getDeptId();
        list.removeIf(statusType -> CollUtil.isNotEmpty(statusType.getDeptIds()) && !statusType.getDeptIds().contains(deptId));
        return success(BeanUtils.toBean(list, CrmBusinessStatusRespVO.class));
    }

    /**
     * 获取商机状态列表
     *
     * @param typeId 商机状态类型 Id
     * @return 商机状态列表
     */
    @GetMapping("/status-simple-list")
    @Operation(summary = "获取商机状态列表")
    @Parameter(name = "typeId", description = "商机状态类型 Id", required = true, example = "1024")
    public CommonResult<List<CrmBusinessStatusRespVO.Status>> getBusinessStatusSimpleList(@RequestParam("typeId") Long typeId) {
        List<CrmBusinessStatusDO> list = businessStatusTypeService.getBusinessStatusListByTypeId(typeId);
        return success(BeanUtils.toBean(list, CrmBusinessStatusRespVO.Status.class));
    }
}
