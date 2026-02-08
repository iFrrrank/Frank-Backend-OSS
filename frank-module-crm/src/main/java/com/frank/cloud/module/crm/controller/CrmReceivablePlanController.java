package com.frank.cloud.module.crm.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.lang.Assert;
import com.frank.cloud.framework.apilog.core.annotation.ApiAccessLog;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.number.NumberUtils;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.framework.excel.core.util.ExcelUtils;
import com.frank.cloud.module.api.AdminUserApi;
import com.frank.cloud.module.api.dto.AdminUserRespDTO;
import com.frank.cloud.module.crm.entity.CrmContractDO;
import com.frank.cloud.module.crm.entity.CrmCustomerDO;
import com.frank.cloud.module.crm.entity.CrmReceivableDO;
import com.frank.cloud.module.crm.entity.CrmReceivablePlanDO;
import com.frank.cloud.module.crm.entity.vo.CrmReceivablePlanPageReqVO;
import com.frank.cloud.module.crm.entity.vo.CrmReceivablePlanRespVO;
import com.frank.cloud.module.crm.entity.vo.CrmReceivablePlanSaveReqVO;
import com.frank.cloud.module.crm.entity.vo.CrmReceivableRespVO;
import com.frank.cloud.module.crm.service.CrmContractService;
import com.frank.cloud.module.crm.service.CrmCustomerService;
import com.frank.cloud.module.crm.service.CrmReceivablePlanService;
import com.frank.cloud.module.crm.service.CrmReceivableService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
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
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

import static com.frank.cloud.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static com.frank.cloud.framework.common.pojo.CommonResult.success;
import static com.frank.cloud.framework.common.pojo.PageParam.PAGE_SIZE_NONE;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertListByFlatMap;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSet;
import static com.frank.cloud.framework.common.util.collection.MapUtils.findAndThen;
import static com.frank.cloud.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;

@Tag(name = "管理后台 - CRM 回款计划")
@RestController
@RequestMapping("/crm/receivable-plan")
@Validated
public class CrmReceivablePlanController {

    @Resource
    private CrmReceivablePlanService receivablePlanService;

    @Resource
    private CrmReceivableService receivableService;

    @Resource
    private CrmContractService contractService;

    @Resource
    private CrmCustomerService customerService;

    @Resource
    private AdminUserApi adminUserApi;

    /**
     * 创建回款计划
     *
     * @param createReqVO 创建回款计划请求
     * @return 回款计划 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建回款计划")
    @PreAuthorize("@ss.hasPermission('crm:receivable-plan:create')")
    public CommonResult<Long> createReceivablePlan(@Valid @RequestBody CrmReceivablePlanSaveReqVO createReqVO) {
        return success(receivablePlanService.createReceivablePlan(createReqVO));
    }

    /**
     * 更新回款计划
     *
     * @param updateReqVO 更新回款计划请求
     * @return 更新回款计划是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新回款计划")
    @PreAuthorize("@ss.hasPermission('crm:receivable-plan:update')")
    public CommonResult<Boolean> updateReceivablePlan(@Valid @RequestBody CrmReceivablePlanSaveReqVO updateReqVO) {
        receivablePlanService.updateReceivablePlan(updateReqVO);
        return success(true);
    }

    /**
     * 删除回款计划
     *
     * @param id 回款计划 Id
     * @return 删除回款计划是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除回款计划")
    @Parameter(name = "id", description = "回款计划 Id", required = true)
    @PreAuthorize("@ss.hasPermission('crm:receivable-plan:delete')")
    public CommonResult<Boolean> deleteReceivablePlan(@RequestParam("id") Long id) {
        receivablePlanService.deleteReceivablePlan(id);
        return success(true);
    }

    /**
     * 获取回款计划
     *
     * @param id 回款计划 Id
     * @return 回款计划
     */
    @GetMapping("/get")
    @Operation(summary = "获取回款计划")
    @Parameter(name = "id", description = "回款计划 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('crm:receivable-plan:query')")
    public CommonResult<CrmReceivablePlanRespVO> getReceivablePlan(@RequestParam("id") Long id) {
        CrmReceivablePlanDO receivablePlan = receivablePlanService.getReceivablePlan(id);
        return success(buildReceivablePlanDetail(receivablePlan));
    }

    /**
     * 获取回款计划分页列表
     *
     * @param pageReqVO 回款计划分页请求
     * @return 回款计划分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取回款计划分页列表")
    @PreAuthorize("@ss.hasPermission('crm:receivable-plan:query')")
    public CommonResult<PageResult<CrmReceivablePlanRespVO>> getReceivablePlanPage(@Valid CrmReceivablePlanPageReqVO pageReqVO) {
        PageResult<CrmReceivablePlanDO> pageResult = receivablePlanService.getReceivablePlanPage(pageReqVO, getLoginUserId());
        return success(new PageResult<>(buildReceivableDetailList(pageResult.getList()), pageResult.getTotal()));
    }

    /**
     * 基于指定客户获取回款计划分页列表
     *
     * @param pageReqVO 回款计划分页请求
     * @return 回款计划分页列表
     */
    @GetMapping("/page-by-customer")
    @Operation(summary = "基于指定客户获取回款计划分页列表")
    public CommonResult<PageResult<CrmReceivablePlanRespVO>> getReceivablePlanPageByCustomer(@Valid CrmReceivablePlanPageReqVO pageReqVO) {
        Assert.notNull(pageReqVO.getCustomerId(), "客户 Id 不能为空");
        PageResult<CrmReceivablePlanDO> pageResult = receivablePlanService.getReceivablePlanPageByCustomerId(pageReqVO);
        return success(new PageResult<>(buildReceivableDetailList(pageResult.getList()), pageResult.getTotal()));
    }

    /**
     * 导出回款计划 Excel
     *
     * @param exportReqVO 导出回款计划请求
     * @param response    导出回款计划响应
     * @throws IOException 导出回款计划异常
     */
    @GetMapping("/export-excel")
    @Operation(summary = "导出回款计划 Excel")
    @PreAuthorize("@ss.hasPermission('crm:receivable-plan:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportReceivablePlanExcel(@Valid CrmReceivablePlanPageReqVO exportReqVO, HttpServletResponse response) throws IOException {
        exportReqVO.setPageSize(PAGE_SIZE_NONE);
        List<CrmReceivablePlanDO> list = receivablePlanService.getReceivablePlanPage(exportReqVO, getLoginUserId()).getList();
        // 导出 Excel
        ExcelUtils.write(response, "回款计划.xls", "数据", CrmReceivablePlanRespVO.class, buildReceivableDetailList(list));
    }

    /**
     * 获取回款计划精简列表
     *
     * @param customerId 客户 Id
     * @param contractId 合同 Id
     * @return 回款计划精简列表
     */
    @GetMapping("/simple-list")
    @Operation(summary = "获取回款计划精简列表", description = "获取回款计划精简列表，主要用于前端的下拉选项")
    @Parameters({@Parameter(name = "customerId", description = "客户 Id", required = true), @Parameter(name = "contractId", description = "合同 Id", required = true)})
    @PreAuthorize("@ss.hasPermission('crm:receivable-plan:query')")
    public CommonResult<List<CrmReceivablePlanRespVO>> getReceivablePlanSimpleList(@RequestParam("customerId") Long customerId, @RequestParam("contractId") Long contractId) {
        CrmReceivablePlanPageReqVO pageReqVO = new CrmReceivablePlanPageReqVO().setCustomerId(customerId).setContractId(contractId);
        pageReqVO.setPageNo(PAGE_SIZE_NONE);
        PageResult<CrmReceivablePlanDO> pageResult = receivablePlanService.getReceivablePlanPageByCustomerId(pageReqVO);
        // 只返回 id、period 等信息
        return success(convertList(pageResult.getList(), receivablePlan -> new CrmReceivablePlanRespVO()
                .setId(receivablePlan.getId()).setPeriod(receivablePlan.getPeriod()).setReceivableId(receivablePlan.getReceivableId())
                .setPrice(receivablePlan.getPrice()).setReturnType(receivablePlan.getReturnType())));
    }

    /**
     * 获取待回款提醒数量
     *
     * @return 待回款提醒数量
     */
    @GetMapping("/remind-count")
    @Operation(summary = "获取待回款提醒数量")
    @PreAuthorize("@ss.hasPermission('crm:receivable-plan:query')")
    public CommonResult<Long> getReceivablePlanRemindCount() {
        return success(receivablePlanService.getReceivablePlanRemindCount(getLoginUserId()));
    }

    /**
     * 构建回款计划详情
     *
     * @param receivablePlan 回款计划
     * @return 回款计划详情
     */
    private CrmReceivablePlanRespVO buildReceivablePlanDetail(CrmReceivablePlanDO receivablePlan) {
        if (receivablePlan == null) {
            return null;
        }
        return buildReceivableDetailList(Collections.singletonList(receivablePlan)).get(0);
    }

    /**
     * 构建回款计划详情列表
     *
     * @param receivablePlanList 回款计划列表
     * @return 回款计划详情列表
     */
    private List<CrmReceivablePlanRespVO> buildReceivableDetailList(List<CrmReceivablePlanDO> receivablePlanList) {
        if (CollUtil.isEmpty(receivablePlanList)) {
            return Collections.emptyList();
        }
        // 1.1 获取客户 Map
        Map<Long, CrmCustomerDO> customerMap = customerService.getCustomerMap(convertSet(receivablePlanList, CrmReceivablePlanDO::getCustomerId));
        // 1.2 获取创建人、负责人列表
        Map<Long, AdminUserRespDTO> userMap = adminUserApi.getUserMap(convertListByFlatMap(receivablePlanList,
                contact -> Stream.of(NumberUtils.parseLong(contact.getCreator()), contact.getOwnerUserId())));
        // 1.3 获取合同 Map
        Map<Long, CrmContractDO> contractMap = contractService.getContractMap(convertSet(receivablePlanList, CrmReceivablePlanDO::getContractId));
        // 1.4 获取回款 Map
        Map<Long, CrmReceivableDO> receivableMap = receivableService.getReceivableMap(convertSet(receivablePlanList, CrmReceivablePlanDO::getReceivableId));
        // 2. 拼接数据
        return BeanUtils.toBean(receivablePlanList, CrmReceivablePlanRespVO.class, (receivablePlanVO) -> {
            // 2.1 拼接客户信息
            findAndThen(customerMap, receivablePlanVO.getCustomerId(), customer -> receivablePlanVO.setCustomerName(customer.getName()));
            // 2.2 拼接用户信息
            findAndThen(userMap, receivablePlanVO.getOwnerUserId(), user -> receivablePlanVO.setOwnerUserName(user.getNickname()));
            findAndThen(userMap, Long.parseLong(receivablePlanVO.getCreator()), user -> receivablePlanVO.setCreatorName(user.getNickname()));
            // 2.3 拼接合同信息
            findAndThen(contractMap, receivablePlanVO.getContractId(), contract -> receivablePlanVO.setContractNo(contract.getNo()));
            // 2.4 拼接回款信息
            receivablePlanVO.setReceivable(BeanUtils.toBean(receivableMap.get(receivablePlanVO.getReceivableId()), CrmReceivableRespVO.class));
        });
    }
}
