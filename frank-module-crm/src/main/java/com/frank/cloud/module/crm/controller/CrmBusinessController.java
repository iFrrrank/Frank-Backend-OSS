package com.frank.cloud.module.crm.controller;

import cn.hutool.core.collection.CollUtil;
import com.frank.cloud.framework.apilog.core.annotation.ApiAccessLog;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.collection.MapUtils;
import com.frank.cloud.framework.common.util.number.NumberUtils;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.framework.excel.core.util.ExcelUtils;
import com.frank.cloud.module.api.AdminUserApi;
import com.frank.cloud.module.api.DeptApi;
import com.frank.cloud.module.api.dto.AdminUserRespDTO;
import com.frank.cloud.module.api.dto.DeptRespDTO;
import com.frank.cloud.module.crm.entity.CrmBusinessDO;
import com.frank.cloud.module.crm.entity.CrmBusinessProductDO;
import com.frank.cloud.module.crm.entity.CrmBusinessStatusDO;
import com.frank.cloud.module.crm.entity.CrmBusinessStatusTypeDO;
import com.frank.cloud.module.crm.entity.CrmCustomerDO;
import com.frank.cloud.module.crm.entity.CrmProductDO;
import com.frank.cloud.module.crm.entity.vo.CrmBusinessPageReqVO;
import com.frank.cloud.module.crm.entity.vo.CrmBusinessRespVO;
import com.frank.cloud.module.crm.entity.vo.CrmBusinessSaveReqVO;
import com.frank.cloud.module.crm.entity.vo.CrmBusinessTransferReqVO;
import com.frank.cloud.module.crm.entity.vo.CrmBusinessUpdateStatusReqVO;
import com.frank.cloud.module.crm.service.CrmBusinessService;
import com.frank.cloud.module.crm.service.CrmBusinessStatusService;
import com.frank.cloud.module.crm.service.CrmCustomerService;
import com.frank.cloud.module.crm.service.CrmProductService;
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
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

import static com.frank.cloud.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.framework.common.pojo.CommonResult.success;
import static com.frank.cloud.framework.common.pojo.PageParam.PAGE_SIZE_NONE;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertListByFlatMap;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSet;
import static com.frank.cloud.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CUSTOMER_NOT_EXISTS;

@Tag(name = "管理后台 - CRM 商机")
@RestController
@RequestMapping("/crm/business")
@Validated
public class CrmBusinessController {

    @Resource
    private CrmBusinessService businessService;

    @Resource
    private CrmCustomerService customerService;

    @Resource
    private CrmBusinessStatusService businessStatusTypeService;

    @Resource
    private CrmBusinessStatusService businessStatusService;

    @Resource
    private CrmProductService productService;

    @Resource
    private AdminUserApi adminUserApi;

    @Resource
    private DeptApi deptApi;

    /**
     * 创建商机
     *
     * @param createReqVO 创建商机请求
     * @return 商机 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建商机")
    @PreAuthorize("@ss.hasPermission('crm:business:create')")
    public CommonResult<Long> createBusiness(@Valid @RequestBody CrmBusinessSaveReqVO createReqVO) {
        return success(businessService.createBusiness(createReqVO, getLoginUserId()));
    }

    /**
     * 更新商机
     *
     * @param updateReqVO 更新商机请求
     * @return 更新商机是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新商机")
    @PreAuthorize("@ss.hasPermission('crm:business:update')")
    public CommonResult<Boolean> updateBusiness(@Valid @RequestBody CrmBusinessSaveReqVO updateReqVO) {
        businessService.updateBusiness(updateReqVO);
        return success(true);
    }

    /**
     * 更新商机状态
     *
     * @param updateStatusReqVO 更新商机状态请求
     * @return 更新商机状态是否成功
     */
    @PutMapping("/update-status")
    @Operation(summary = "更新商机状态")
    @PreAuthorize("@ss.hasPermission('crm:business:update')")
    public CommonResult<Boolean> updateBusinessStatus(@Valid @RequestBody CrmBusinessUpdateStatusReqVO updateStatusReqVO) {
        businessService.updateBusinessStatus(updateStatusReqVO);
        return success(true);
    }

    /**
     * 删除商机
     *
     * @param id 商机 Id
     * @return 删除商机是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除商机")
    @Parameter(name = "id", description = "商机 Id", required = true)
    @PreAuthorize("@ss.hasPermission('crm:business:delete')")
    public CommonResult<Boolean> deleteBusiness(@RequestParam("id") Long id) {
        businessService.deleteBusiness(id);
        return success(true);
    }

    /**
     * 获取商机详情
     *
     * @param id 商机 Id
     * @return 商机详情
     */
    @GetMapping("/get")
    @Operation(summary = "获取商机详情")
    @Parameter(name = "id", description = "商机 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('crm:business:query')")
    public CommonResult<CrmBusinessRespVO> getBusiness(@RequestParam("id") Long id) {
        CrmBusinessDO business = businessService.getBusiness(id);
        return success(buildBusinessDetail(business));
    }

    /**
     * 获取商机的精简列表
     *
     * @return 商机的精简列表
     */
    @GetMapping("/simple-all-list")
    @Operation(summary = "获取商机的精简列表")
    @PreAuthorize("@ss.hasPermission('crm:business:query')")
    public CommonResult<List<CrmBusinessRespVO>> getSimpleContactList() {
        CrmBusinessPageReqVO reqVO = new CrmBusinessPageReqVO();
        // 不分页
        reqVO.setPageSize(PAGE_SIZE_NONE);
        PageResult<CrmBusinessDO> pageResult = businessService.getBusinessPage(reqVO, getLoginUserId());
        // 只返回 id、name 字段
        return success(convertList(pageResult.getList(), business -> new CrmBusinessRespVO().setId(business.getId()).setName(business.getName()).setCustomerId(business.getCustomerId())));
    }

    /**
     * 获得商机列表，基于指定客户
     *
     * @param customerId 客户 Id
     * @return 商机列表
     */
    @GetMapping("/list-by-customer")
    @Operation(summary = "获得商机列表，基于指定客户")
    @Parameter(name = "customerId", description = "客户编号", required = true)
    @PreAuthorize("@ss.hasPermission('crm:business:query')")
    public CommonResult<List<CrmBusinessRespVO>> getBusinessListByCustomer(@RequestParam("customerId") Long customerId) {
        List<CrmBusinessDO> list = businessService.getBusinessListByCustomerId(customerId);
        return success(convertList(list, business ->
                new CrmBusinessRespVO().setId(business.getId()).setName(business.getName())
                        .setCustomerId(business.getCustomerId())));
    }

    /**
     * 获得商机列表，基于指定联系人
     *
     * @param contactId 联系人 Id
     * @return 商机列表
     */
    @GetMapping("/list-by-contact")
    @Operation(summary = "获得商机列表，基于指定联系人")
    @Parameter(name = "contactId", description = "联系人编号", required = true)
    @PreAuthorize("@ss.hasPermission('crm:business:query')")
    public CommonResult<List<CrmBusinessRespVO>> getBusinessListByContact(@RequestParam("contactId") Long contactId) {
        List<CrmBusinessDO> list = businessService.getBusinessListByContact(contactId);
        return success(buildBusinessDetailList(list));
    }

    /**
     * 获取商机分页列表
     *
     * @param pageVO 商机分页请求
     * @return 商机分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取商机分页列表")
    @PreAuthorize("@ss.hasPermission('crm:business:query')")
    public CommonResult<PageResult<CrmBusinessRespVO>> getBusinessPage(@Valid CrmBusinessPageReqVO pageVO) {
        PageResult<CrmBusinessDO> pageResult = businessService.getBusinessPage(pageVO, getLoginUserId());
        return success(new PageResult<>(buildBusinessDetailList(pageResult.getList()), pageResult.getTotal()));
    }

    /**
     * 基于指定客户获取商机分页列表
     *
     * @param pageReqVO 商机分页请求
     * @return 商机分页列表
     */
    @GetMapping("/page-by-customer")
    @Operation(summary = "基于指定客户获取商机分页列表")
    public CommonResult<PageResult<CrmBusinessRespVO>> getBusinessPageByCustomer(@Valid CrmBusinessPageReqVO pageReqVO) {
        if (pageReqVO.getCustomerId() == null) {
            throw exception(CUSTOMER_NOT_EXISTS);
        }
        PageResult<CrmBusinessDO> pageResult = businessService.getBusinessPageByCustomerId(pageReqVO);
        return success(new PageResult<>(buildBusinessDetailList(pageResult.getList()), pageResult.getTotal()));
    }

    /**
     * 获取联系人的商机分页列表
     *
     * @param pageReqVO 商机分页请求
     * @return 商机分页列表
     */
    @GetMapping("/page-by-contact")
    @Operation(summary = "获取联系人的商机分页列表")
    @PreAuthorize("@ss.hasPermission('crm:business:query')")
    public CommonResult<PageResult<CrmBusinessRespVO>> getBusinessContactPage(@Valid CrmBusinessPageReqVO pageReqVO) {
        PageResult<CrmBusinessDO> pageResult = businessService.getBusinessPageByContact(pageReqVO);
        return success(new PageResult<>(buildBusinessDetailList(pageResult.getList()), pageResult.getTotal()));
    }

    /**
     * 导出商机 Excel
     *
     * @param exportReqVO 导出商机 Excel 请求
     * @param response    导出商机 Excel 响应
     * @throws IOException 导出商机 Excel 异常
     */
    @GetMapping("/export-excel")
    @Operation(summary = "导出商机 Excel")
    @PreAuthorize("@ss.hasPermission('crm:business:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportBusinessExcel(@Valid CrmBusinessPageReqVO exportReqVO, HttpServletResponse response) throws IOException {
        exportReqVO.setPageSize(PAGE_SIZE_NONE);
        List<CrmBusinessDO> list = businessService.getBusinessPage(exportReqVO, getLoginUserId()).getList();
        // 导出 Excel
        ExcelUtils.write(response, "商机.xls", "数据", CrmBusinessRespVO.class, buildBusinessDetailList(list));
    }

    /**
     * 商机转移
     *
     * @param reqVO 商机转移请求
     * @return 商机转移是否成功
     */
    @PutMapping("/transfer")
    @Operation(summary = "商机转移")
    @PreAuthorize("@ss.hasPermission('crm:business:update')")
    public CommonResult<Boolean> transferBusiness(@Valid @RequestBody CrmBusinessTransferReqVO reqVO) {
        businessService.transferBusiness(reqVO, getLoginUserId());
        return success(true);
    }

    /**
     * 构建商机详情
     *
     * @param business 商机
     * @return 商机详情
     */
    private CrmBusinessRespVO buildBusinessDetail(CrmBusinessDO business) {
        if (business == null) {
            return null;
        }
        CrmBusinessRespVO businessVO = buildBusinessDetailList(Collections.singletonList(business)).get(0);
        // 拼接产品项
        List<CrmBusinessProductDO> businessProducts = businessService.getBusinessProductListByBusinessId(businessVO.getId());
        Map<Long, CrmProductDO> productMap = productService.getProductMap(convertSet(businessProducts, CrmBusinessProductDO::getProductId));
        businessVO.setProducts(BeanUtils.toBean(businessProducts, CrmBusinessRespVO.Product.class, businessProductVO ->
                MapUtils.findAndThen(productMap, businessProductVO.getProductId(), product -> businessProductVO.setProductName(product.getName())
                        .setProductNo(product.getNo()).setProductUnit(product.getUnit()))));
        return businessVO;
    }

    /**
     * 构建商机列表
     *
     * @param list 商机列表
     * @return 商机列表
     */
    public List<CrmBusinessRespVO> buildBusinessDetailList(List<CrmBusinessDO> list) {
        if (CollUtil.isEmpty(list)) {
            return Collections.emptyList();
        }
        // 1.1 获取客户列表
        Map<Long, CrmCustomerDO> customerMap = customerService.getCustomerMap(convertSet(list, CrmBusinessDO::getCustomerId));
        // 1.2 获取创建人、负责人列表
        Map<Long, AdminUserRespDTO> userMap = adminUserApi.getUserMap(convertListByFlatMap(list, contact -> Stream.of(NumberUtils.parseLong(contact.getCreator()), contact.getOwnerUserId())));
        Map<Long, DeptRespDTO> deptMap = deptApi.getDeptMap(convertSet(userMap.values(), AdminUserRespDTO::getDeptId));
        // 1.3 获取商机状态组
        Map<Long, CrmBusinessStatusTypeDO> statusTypeMap = businessStatusTypeService.getBusinessStatusTypeMap(convertSet(list, CrmBusinessDO::getStatusTypeId));
        Map<Long, CrmBusinessStatusDO> statusMap = businessStatusService.getBusinessStatusMap(convertSet(list, CrmBusinessDO::getStatusId));
        // 2. 拼接数据
        return BeanUtils.toBean(list, CrmBusinessRespVO.class, businessVO -> {
            // 2.1 设置客户名称
            MapUtils.findAndThen(customerMap, businessVO.getCustomerId(), customer -> businessVO.setCustomerName(customer.getName()));
            // 2.2 设置创建人、负责人名称
            MapUtils.findAndThen(userMap, NumberUtils.parseLong(businessVO.getCreator()), user -> businessVO.setCreatorName(user.getNickname()));
            MapUtils.findAndThen(userMap, businessVO.getOwnerUserId(), user -> {
                businessVO.setOwnerUserName(user.getNickname());
                MapUtils.findAndThen(deptMap, user.getDeptId(), dept -> businessVO.setOwnerUserDeptName(dept.getName()));
            });
            // 2.3 设置商机状态
            MapUtils.findAndThen(statusTypeMap, businessVO.getStatusTypeId(), statusType -> businessVO.setStatusTypeName(statusType.getName()));
            MapUtils.findAndThen(statusMap, businessVO.getStatusId(), status -> businessVO.setStatusName(businessService.getBusinessStatusName(businessVO.getEndStatus(), status)));
        });
    }
}
