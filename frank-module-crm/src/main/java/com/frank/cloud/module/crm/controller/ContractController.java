package com.frank.cloud.module.crm.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.lang.Assert;
import com.frank.cloud.framework.apilog.core.annotation.ApiAccessLog;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageParam;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.number.NumberUtils;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.framework.excel.core.util.ExcelUtils;
import com.frank.cloud.module.api.AdminUserApi;
import com.frank.cloud.module.api.DeptApi;
import com.frank.cloud.module.api.dto.AdminUserRespDTO;
import com.frank.cloud.module.api.dto.DeptRespDTO;
import com.frank.cloud.module.crm.entity.BusinessDO;
import com.frank.cloud.module.crm.entity.ContactDO;
import com.frank.cloud.module.crm.entity.ContractDO;
import com.frank.cloud.module.crm.entity.ContractProductDO;
import com.frank.cloud.module.crm.entity.CustomerDO;
import com.frank.cloud.module.crm.entity.ProductDO;
import com.frank.cloud.module.crm.entity.vo.ContractPageReqVO;
import com.frank.cloud.module.crm.entity.vo.ContractRespVO;
import com.frank.cloud.module.crm.entity.vo.ContractSaveReqVO;
import com.frank.cloud.module.crm.entity.vo.ContractTransferReqVO;
import com.frank.cloud.module.crm.service.BusinessService;
import com.frank.cloud.module.crm.service.ContactService;
import com.frank.cloud.module.crm.service.ContractService;
import com.frank.cloud.module.crm.service.CustomerService;
import com.frank.cloud.module.crm.service.ProductService;
import com.frank.cloud.module.crm.service.ReceivableService;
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
import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

import static com.frank.cloud.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static com.frank.cloud.framework.common.pojo.CommonResult.success;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertListByFlatMap;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSet;
import static com.frank.cloud.framework.common.util.collection.MapUtils.findAndThen;
import static com.frank.cloud.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;
import static java.util.Collections.singletonList;

@Tag(name = "管理后台 - CRM 合同")
@RestController
@RequestMapping("/crm/contract")
@Validated
public class ContractController {

    @Resource
    private ContractService contractService;

    @Resource
    private CustomerService customerService;

    @Resource
    private ContactService contactService;

    @Resource
    private BusinessService businessService;

    @Resource
    private ProductService productService;

    @Resource
    private ReceivableService receivableService;

    @Resource
    private AdminUserApi adminUserApi;

    @Resource
    private DeptApi deptApi;

    /**
     * 创建合同
     *
     * @param createReqVO 创建合同请求
     * @return 合同 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建合同")
    @PreAuthorize("@ss.hasPermission('crm:contract:create')")
    public CommonResult<Long> createContract(@Valid @RequestBody ContractSaveReqVO createReqVO) {
        return success(contractService.createContract(createReqVO, getLoginUserId()));
    }

    /**
     * 更新合同
     *
     * @param updateReqVO 更新合同请求
     * @return 更新合同是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新合同")
    @PreAuthorize("@ss.hasPermission('crm:contract:update')")
    public CommonResult<Boolean> updateContract(@Valid @RequestBody ContractSaveReqVO updateReqVO) {
        contractService.updateContract(updateReqVO);
        return success(true);
    }

    /**
     * 删除合同
     *
     * @param id 合同 Id
     * @return 删除合同是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除合同")
    @Parameter(name = "id", description = "合同 Id", required = true)
    @PreAuthorize("@ss.hasPermission('crm:contract:delete')")
    public CommonResult<Boolean> deleteContract(@RequestParam("id") Long id) {
        contractService.deleteContract(id);
        return success(true);
    }

    /**
     * 获取合同
     *
     * @param id 合同 Id
     * @return 合同
     */
    @GetMapping("/get")
    @Operation(summary = "获取合同")
    @Parameter(name = "id", description = "合同 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('crm:contract:query')")
    public CommonResult<ContractRespVO> getContract(@RequestParam("id") Long id) {
        ContractDO contract = contractService.getContract(id);
        return success(buildContractDetail(contract));
    }

    /**
     * 获取合同分页列表
     *
     * @param pageVO 合同分页请求
     * @return 合同分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取合同分页列表")
    @PreAuthorize("@ss.hasPermission('crm:contract:query')")
    public CommonResult<PageResult<ContractRespVO>> getContractPage(@Valid ContractPageReqVO pageVO) {
        PageResult<ContractDO> pageResult = contractService.getContractPage(pageVO, getLoginUserId());
        return success(BeanUtils.toBean(pageResult, ContractRespVO.class).setList(buildContractDetailList(pageResult.getList())));
    }

    /**
     * 获取指定客户的合同分页列表
     *
     * @param pageVO 合同分页请求
     * @return 合同分页列表
     */
    @GetMapping("/page-by-customer")
    @Operation(summary = "获取指定客户的合同分页列表")
    public CommonResult<PageResult<ContractRespVO>> getContractPageByCustomer(@Valid ContractPageReqVO pageVO) {
        Assert.notNull(pageVO.getCustomerId(), "客户编号不能为空");
        PageResult<ContractDO> pageResult = contractService.getContractPageByCustomerId(pageVO);
        return success(BeanUtils.toBean(pageResult, ContractRespVO.class).setList(buildContractDetailList(pageResult.getList())));
    }

    /**
     * 获取指定商机的合同分页列表
     *
     * @param pageVO 合同分页请求
     * @return 合同分页列表
     */
    @GetMapping("/page-by-business")
    @Operation(summary = "获取指定商机的合同分页列表")
    public CommonResult<PageResult<ContractRespVO>> getContractPageByBusiness(@Valid ContractPageReqVO pageVO) {
        Assert.notNull(pageVO.getBusinessId(), "商机编号不能为空");
        PageResult<ContractDO> pageResult = contractService.getContractPageByBusinessId(pageVO);
        return success(BeanUtils.toBean(pageResult, ContractRespVO.class).setList(buildContractDetailList(pageResult.getList())));
    }

    /**
     * 导出合同 Excel
     *
     * @param exportReqVO 导出合同请求
     * @param response    导出合同响应
     * @throws IOException 导出合同异常
     */
    @GetMapping("/export-excel")
    @Operation(summary = "导出合同 Excel")
    @PreAuthorize("@ss.hasPermission('crm:contract:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportContractExcel(@Valid ContractPageReqVO exportReqVO, HttpServletResponse response) throws IOException {
        PageResult<ContractDO> pageResult = contractService.getContractPage(exportReqVO, getLoginUserId());
        // 导出 Excel
        ExcelUtils.write(response, "合同.xls", "数据", ContractRespVO.class, BeanUtils.toBean(pageResult.getList(), ContractRespVO.class));
    }

    /**
     * 合同转移
     *
     * @param reqVO 合同转移请求
     * @return 合同转移是否成功
     */
    @PutMapping("/transfer")
    @Operation(summary = "合同转移")
    @PreAuthorize("@ss.hasPermission('crm:contract:update')")
    public CommonResult<Boolean> transferContract(@Valid @RequestBody ContractTransferReqVO reqVO) {
        contractService.transferContract(reqVO, getLoginUserId());
        return success(true);
    }

    /**
     * 提交合同审批
     *
     * @param id 合同 Id
     * @return 合同审批是否成功
     */
    @PutMapping("/submit")
    @Operation(summary = "提交合同审批")
    @PreAuthorize("@ss.hasPermission('crm:contract:update')")
    public CommonResult<Boolean> submitContract(@RequestParam("id") Long id) {
        contractService.submitContract(id, getLoginUserId());
        return success(true);
    }

    /**
     * 获取待审核合同数量
     *
     * @return 待审核合同数量
     */
    @GetMapping("/audit-count")
    @Operation(summary = "获取待审核合同数量")
    @PreAuthorize("@ss.hasPermission('crm:contract:query')")
    public CommonResult<Long> getAuditContractCount() {
        return success(contractService.getAuditContractCount(getLoginUserId()));
    }

    /**
     * 获取即将到期（提醒）的合同数量
     *
     * @return 即将到期（提醒）的合同数量
     */
    @GetMapping("/remind-count")
    @Operation(summary = "获取即将到期（提醒）的合同数量")
    @PreAuthorize("@ss.hasPermission('crm:contract:query')")
    public CommonResult<Long> getRemindContractCount() {
        return success(contractService.getRemindContractCount(getLoginUserId()));
    }

    /**
     * 获取合同精简列表
     *
     * @param customerId 客户 Id
     * @return 合同精简列表
     */
    @GetMapping("/simple-list")
    @Operation(summary = "获取合同精简列表", description = "只包含的合同，主要用于前端的下拉选项")
    @Parameter(name = "customerId", description = "客户 Id", required = true)
    @PreAuthorize("@ss.hasPermission('crm:contract:query')")
    public CommonResult<List<ContractRespVO>> getContractSimpleList(@RequestParam("customerId") Long customerId) {
        ContractPageReqVO pageReqVO = new ContractPageReqVO().setCustomerId(customerId);
        // 不分页
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        PageResult<ContractDO> pageResult = contractService.getContractPageByCustomerId(pageReqVO);
        if (CollUtil.isEmpty(pageResult.getList())) {
            return success(Collections.emptyList());
        }
        // 拼接数据
        Map<Long, BigDecimal> receivablePriceMap = receivableService.getReceivablePriceMapByContractId(convertSet(pageResult.getList(), ContractDO::getId));
        // 只返回 id、name 等精简字段
        return success(convertList(pageResult.getList(), contract -> new ContractRespVO()
                .setId(contract.getId()).setName(contract.getName()).setAuditStatus(contract.getAuditStatus())
                .setTotalPrice(contract.getTotalPrice())
                .setTotalReceivablePrice(receivablePriceMap.getOrDefault(contract.getId(), BigDecimal.ZERO))));
    }

    /**
     * 构建合同详情
     *
     * @param contract 合同
     * @return 合同详情
     */
    private ContractRespVO buildContractDetail(ContractDO contract) {
        if (contract == null) {
            return null;
        }
        ContractRespVO contractVO = buildContractDetailList(singletonList(contract)).get(0);
        // 拼接产品项
        List<ContractProductDO> businessProducts = contractService.getContractProductListByContractId(contractVO.getId());
        Map<Long, ProductDO> productMap = productService.getProductMap(convertSet(businessProducts, ContractProductDO::getProductId));
        contractVO.setProducts(BeanUtils.toBean(businessProducts, ContractRespVO.Product.class, businessProductVO ->
                findAndThen(productMap, businessProductVO.getProductId(),
                        product -> businessProductVO.setProductName(product.getName()).setProductNo(product.getNo()).setProductUnit(product.getUnit()))));
        return contractVO;
    }

    /**
     * 构建合同详情列表
     *
     * @param contractList 合同列表
     * @return 合同详情列表
     */
    private List<ContractRespVO> buildContractDetailList(List<ContractDO> contractList) {
        if (CollUtil.isEmpty(contractList)) {
            return Collections.emptyList();
        }
        // 1.1 获取客户列表
        Map<Long, CustomerDO> customerMap = customerService.getCustomerMap(convertSet(contractList, ContractDO::getCustomerId));
        // 1.2 获取创建人、负责人列表
        Map<Long, AdminUserRespDTO> userMap = adminUserApi.getUserMap(convertListByFlatMap(contractList, contact -> Stream.of(NumberUtils.parseLong(contact.getCreator()), contact.getOwnerUserId())));
        Map<Long, DeptRespDTO> deptMap = deptApi.getDeptMap(convertSet(userMap.values(), AdminUserRespDTO::getDeptId));
        // 1.3 获取联系人
        Map<Long, ContactDO> contactMap = convertMap(contactService.getContactList(convertSet(contractList, ContractDO::getSignContactId)), ContactDO::getId);
        // 1.4 获取商机
        Map<Long, BusinessDO> businessMap = businessService.getBusinessMap(convertSet(contractList, ContractDO::getBusinessId));
        // 1.5 获得已回款金额
        Map<Long, BigDecimal> receivablePriceMap = receivableService.getReceivablePriceMapByContractId(convertSet(contractList, ContractDO::getId));
        // 2. 拼接数据
        return BeanUtils.toBean(contractList, ContractRespVO.class, contractVO -> {
            // 2.1 设置客户信息
            findAndThen(customerMap, contractVO.getCustomerId(), customer -> contractVO.setCustomerName(customer.getName()));
            // 2.2 设置用户信息
            findAndThen(userMap, Long.parseLong(contractVO.getCreator()), user -> contractVO.setCreatorName(user.getNickname()));
            findAndThen(userMap, contractVO.getOwnerUserId(), user -> {
                contractVO.setOwnerUserName(user.getNickname());
                findAndThen(deptMap, user.getDeptId(), dept -> contractVO.setOwnerUserDeptName(dept.getName()));
            });
            findAndThen(userMap, contractVO.getSignUserId(), user -> contractVO.setSignUserName(user.getNickname()));
            // 2.3 设置联系人信息
            findAndThen(contactMap, contractVO.getSignContactId(), contact -> contractVO.setSignContactName(contact.getName()));
            // 2.4 设置商机信息
            findAndThen(businessMap, contractVO.getBusinessId(), business -> contractVO.setBusinessName(business.getName()));
            // 2.5 设置已回款金额
            contractVO.setTotalReceivablePrice(receivablePriceMap.getOrDefault(contractVO.getId(), BigDecimal.ZERO));
        });
    }
}
