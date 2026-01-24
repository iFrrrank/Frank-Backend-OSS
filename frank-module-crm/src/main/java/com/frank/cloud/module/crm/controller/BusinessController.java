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
import com.frank.cloud.module.crm.entity.BusinessDO;
import com.frank.cloud.module.crm.entity.BusinessProductDO;
import com.frank.cloud.module.crm.entity.BusinessStatusDO;
import com.frank.cloud.module.crm.entity.BusinessStatusTypeDO;
import com.frank.cloud.module.crm.entity.CustomerDO;
import com.frank.cloud.module.crm.entity.ProductDO;
import com.frank.cloud.module.crm.entity.vo.BusinessPageReqVO;
import com.frank.cloud.module.crm.entity.vo.BusinessRespVO;
import com.frank.cloud.module.crm.entity.vo.BusinessSaveReqVO;
import com.frank.cloud.module.crm.entity.vo.BusinessTransferReqVO;
import com.frank.cloud.module.crm.entity.vo.BusinessUpdateStatusReqVO;
import com.frank.cloud.module.crm.service.BusinessService;
import com.frank.cloud.module.crm.service.BusinessStatusService;
import com.frank.cloud.module.crm.service.CustomerService;
import com.frank.cloud.module.crm.service.ProductService;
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
public class BusinessController {

    @Resource
    private BusinessService businessService;

    @Resource
    private CustomerService customerService;

    @Resource
    private BusinessStatusService businessStatusTypeService;

    @Resource
    private BusinessStatusService businessStatusService;

    @Resource
    private ProductService productService;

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
    public CommonResult<Long> createBusiness(@Valid @RequestBody BusinessSaveReqVO createReqVO) {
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
    public CommonResult<Boolean> updateBusiness(@Valid @RequestBody BusinessSaveReqVO updateReqVO) {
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
    public CommonResult<Boolean> updateBusinessStatus(@Valid @RequestBody BusinessUpdateStatusReqVO updateStatusReqVO) {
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
    public CommonResult<BusinessRespVO> getBusiness(@RequestParam("id") Long id) {
        BusinessDO business = businessService.getBusiness(id);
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
    public CommonResult<List<BusinessRespVO>> getSimpleContactList() {
        BusinessPageReqVO reqVO = new BusinessPageReqVO();
        // 不分页
        reqVO.setPageSize(PAGE_SIZE_NONE);
        PageResult<BusinessDO> pageResult = businessService.getBusinessPage(reqVO, getLoginUserId());
        // 只返回 id、name 字段
        return success(convertList(pageResult.getList(), business -> new BusinessRespVO().setId(business.getId()).setName(business.getName()).setCustomerId(business.getCustomerId())));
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
    public CommonResult<PageResult<BusinessRespVO>> getBusinessPage(@Valid BusinessPageReqVO pageVO) {
        PageResult<BusinessDO> pageResult = businessService.getBusinessPage(pageVO, getLoginUserId());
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
    public CommonResult<PageResult<BusinessRespVO>> getBusinessPageByCustomer(@Valid BusinessPageReqVO pageReqVO) {
        if (pageReqVO.getCustomerId() == null) {
            throw exception(CUSTOMER_NOT_EXISTS);
        }
        PageResult<BusinessDO> pageResult = businessService.getBusinessPageByCustomerId(pageReqVO);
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
    public CommonResult<PageResult<BusinessRespVO>> getBusinessContactPage(@Valid BusinessPageReqVO pageReqVO) {
        PageResult<BusinessDO> pageResult = businessService.getBusinessPageByContact(pageReqVO);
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
    public void exportBusinessExcel(@Valid BusinessPageReqVO exportReqVO, HttpServletResponse response) throws IOException {
        exportReqVO.setPageSize(PAGE_SIZE_NONE);
        List<BusinessDO> list = businessService.getBusinessPage(exportReqVO, getLoginUserId()).getList();
        // 导出 Excel
        ExcelUtils.write(response, "商机.xls", "数据", BusinessRespVO.class, buildBusinessDetailList(list));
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
    public CommonResult<Boolean> transferBusiness(@Valid @RequestBody BusinessTransferReqVO reqVO) {
        businessService.transferBusiness(reqVO, getLoginUserId());
        return success(true);
    }

    /**
     * 构建商机详情
     *
     * @param business 商机
     * @return 商机详情
     */
    private BusinessRespVO buildBusinessDetail(BusinessDO business) {
        if (business == null) {
            return null;
        }
        BusinessRespVO businessVO = buildBusinessDetailList(Collections.singletonList(business)).get(0);
        // 拼接产品项
        List<BusinessProductDO> businessProducts = businessService.getBusinessProductListByBusinessId(businessVO.getId());
        Map<Long, ProductDO> productMap = productService.getProductMap(convertSet(businessProducts, BusinessProductDO::getProductId));
        businessVO.setProducts(BeanUtils.toBean(businessProducts, BusinessRespVO.Product.class, businessProductVO ->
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
    public List<BusinessRespVO> buildBusinessDetailList(List<BusinessDO> list) {
        if (CollUtil.isEmpty(list)) {
            return Collections.emptyList();
        }
        // 1.1 获取客户列表
        Map<Long, CustomerDO> customerMap = customerService.getCustomerMap(convertSet(list, BusinessDO::getCustomerId));
        // 1.2 获取创建人、负责人列表
        Map<Long, AdminUserRespDTO> userMap = adminUserApi.getUserMap(convertListByFlatMap(list, contact -> Stream.of(NumberUtils.parseLong(contact.getCreator()), contact.getOwnerUserId())));
        Map<Long, DeptRespDTO> deptMap = deptApi.getDeptMap(convertSet(userMap.values(), AdminUserRespDTO::getDeptId));
        // 1.3 获得商机状态组
        Map<Long, BusinessStatusTypeDO> statusTypeMap = businessStatusTypeService.getBusinessStatusTypeMap(convertSet(list, BusinessDO::getStatusTypeId));
        Map<Long, BusinessStatusDO> statusMap = businessStatusService.getBusinessStatusMap(convertSet(list, BusinessDO::getStatusId));
        // 2. 拼接数据
        return BeanUtils.toBean(list, BusinessRespVO.class, businessVO -> {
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
