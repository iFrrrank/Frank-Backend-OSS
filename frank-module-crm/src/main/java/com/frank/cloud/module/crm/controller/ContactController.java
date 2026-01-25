package com.frank.cloud.module.crm.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.lang.Assert;
import com.frank.cloud.framework.apilog.core.annotation.ApiAccessLog;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.number.NumberUtils;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.framework.excel.core.util.ExcelUtils;
import com.frank.cloud.framework.ip.utils.AreaUtils;
import com.frank.cloud.module.api.AdminUserApi;
import com.frank.cloud.module.api.DeptApi;
import com.frank.cloud.module.api.dto.AdminUserRespDTO;
import com.frank.cloud.module.api.dto.DeptRespDTO;
import com.frank.cloud.module.crm.entity.ContactDO;
import com.frank.cloud.module.crm.entity.CustomerDO;
import com.frank.cloud.module.crm.entity.vo.ContactBusiness2ReqVO;
import com.frank.cloud.module.crm.entity.vo.ContactBusinessReqVO;
import com.frank.cloud.module.crm.entity.vo.ContactPageReqVO;
import com.frank.cloud.module.crm.entity.vo.ContactRespVO;
import com.frank.cloud.module.crm.entity.vo.ContactSaveReqVO;
import com.frank.cloud.module.crm.entity.vo.ContactTransferReqVO;
import com.frank.cloud.module.crm.service.ContactBusinessService;
import com.frank.cloud.module.crm.service.ContactService;
import com.frank.cloud.module.crm.service.CustomerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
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
import static java.util.Collections.singletonList;

@Tag(name = "管理后台 - CRM 联系人")
@RestController
@RequestMapping("/crm/contact")
@Validated
@Slf4j
public class ContactController {

    @Resource
    private ContactService contactService;

    @Resource
    private CustomerService customerService;

    @Resource
    private ContactBusinessService contactBusinessLinkService;

    @Resource
    private AdminUserApi adminUserApi;

    @Resource
    private DeptApi deptApi;

    /**
     * 创建联系人
     *
     * @param createReqVO 创建联系人请求
     * @return 联系人 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建联系人")
    @PreAuthorize("@ss.hasPermission('crm:contact:create')")
    public CommonResult<Long> createContact(@Valid @RequestBody ContactSaveReqVO createReqVO) {
        return success(contactService.createContact(createReqVO, getLoginUserId()));
    }

    /**
     * 更新联系人
     *
     * @param updateReqVO 更新联系人请求
     * @return 更新联系人是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新联系人")
    @PreAuthorize("@ss.hasPermission('crm:contact:update')")
    public CommonResult<Boolean> updateContact(@Valid @RequestBody ContactSaveReqVO updateReqVO) {
        contactService.updateContact(updateReqVO);
        return success(true);
    }

    /**
     * 删除联系人
     *
     * @param id 联系人 Id
     * @return 删除联系人是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除联系人")
    @Parameter(name = "id", description = "联系人 Id", required = true)
    @PreAuthorize("@ss.hasPermission('crm:contact:delete')")
    public CommonResult<Boolean> deleteContact(@RequestParam("id") Long id) {
        contactService.deleteContact(id);
        return success(true);
    }

    /**
     * 获取联系人
     *
     * @param id 联系人 Id
     * @return 联系人
     */
    @GetMapping("/get")
    @Operation(summary = "获取联系人")
    @Parameter(name = "id", description = "联系人 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('crm:contact:query')")
    public CommonResult<ContactRespVO> getContact(@RequestParam("id") Long id) {
        ContactDO contact = contactService.getContact(id);
        return success(buildContactDetail(contact));
    }

    /**
     * 获取联系人精简列表
     *
     * @return 联系人精简列表
     */
    @GetMapping("/simple-all-list")
    @Operation(summary = "获取联系人的精简列表")
    @PreAuthorize("@ss.hasPermission('crm:contact:query')")
    public CommonResult<List<ContactRespVO>> getSimpleContactList() {
        List<ContactDO> list = contactService.getContactList(getLoginUserId());
        // 只返回 id、name 字段
        return success(convertList(list, contact -> new ContactRespVO().setId(contact.getId()).setName(contact.getName()).setCustomerId(contact.getCustomerId())));
    }

    /**
     * 获取联系人分页列表
     *
     * @param pageVO 联系人分页请求
     * @return 联系人分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取联系人分页列表")
    @PreAuthorize("@ss.hasPermission('crm:contact:query')")
    public CommonResult<PageResult<ContactRespVO>> getContactPage(@Valid ContactPageReqVO pageVO) {
        PageResult<ContactDO> pageResult = contactService.getContactPage(pageVO, getLoginUserId());
        return success(new PageResult<>(buildContactDetailList(pageResult.getList()), pageResult.getTotal()));
    }

    /**
     * 通过客户获取联系人分页列表
     *
     * @param pageVO 联系人分页请求
     * @return 联系人分页列表
     */
    @GetMapping("/page-by-customer")
    @Operation(summary = "通过客户获取联系人分页列表")
    public CommonResult<PageResult<ContactRespVO>> getContactPageByCustomer(@Valid ContactPageReqVO pageVO) {
        Assert.notNull(pageVO.getCustomerId(), "客户 Id 不能为空");
        PageResult<ContactDO> pageResult = contactService.getContactPageByCustomerId(pageVO);
        return success(new PageResult<>(buildContactDetailList(pageResult.getList()), pageResult.getTotal()));
    }

    /**
     * 通过商机获取联系人分页列表
     *
     * @param pageVO 联系人分页请求
     * @return 联系人分页列表
     */
    @GetMapping("/page-by-business")
    @Operation(summary = "通过商机获取联系人分页列表")
    public CommonResult<PageResult<ContactRespVO>> getContactPageByBusiness(@Valid ContactPageReqVO pageVO) {
        Assert.notNull(pageVO.getBusinessId(), "商机 Id 不能为空");
        PageResult<ContactDO> pageResult = contactService.getContactPageByBusinessId(pageVO);
        return success(new PageResult<>(buildContactDetailList(pageResult.getList()), pageResult.getTotal()));
    }

    /**
     * 导出联系人 Excel
     *
     * @param exportReqVO 导出联系人请求
     * @param response    导出联系人响应
     * @throws IOException 导出联系人异常
     */
    @GetMapping("/export-excel")
    @Operation(summary = "导出联系人 Excel")
    @PreAuthorize("@ss.hasPermission('crm:contact:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportContactExcel(@Valid ContactPageReqVO exportReqVO, HttpServletResponse response) throws IOException {
        exportReqVO.setPageNo(PAGE_SIZE_NONE);
        List<ContactDO> list = contactService.getContactPage(exportReqVO, getLoginUserId()).getList();
        ExcelUtils.write(response, "联系人.xls", "数据", ContactRespVO.class, buildContactDetailList(list));
    }

    /**
     * 联系人转移
     *
     * @param reqVO 联系人转移请求
     * @return 联系人转移是否成功
     */
    @PutMapping("/transfer")
    @Operation(summary = "联系人转移")
    @PreAuthorize("@ss.hasPermission('crm:contact:update')")
    public CommonResult<Boolean> transferContact(@Valid @RequestBody ContactTransferReqVO reqVO) {
        contactService.transferContact(reqVO, getLoginUserId());
        return success(true);
    }

    /**
     * 创建联系人与商机的关联
     *
     * @param createReqVO 创建联系人与商机的关联请求
     * @return 创建联系人与商机的关联是否成功
     */
    @PostMapping("/create-business-list")
    @Operation(summary = "创建联系人与商机的关联")
    @PreAuthorize("@ss.hasPermission('crm:contact:create-business')")
    public CommonResult<Boolean> createContactBusinessList(@Valid @RequestBody ContactBusinessReqVO createReqVO) {
        contactBusinessLinkService.createContactBusinessList(createReqVO);
        return success(true);
    }

    /**
     * 创建联系人与商机的关联
     *
     * @param createReqVO 创建联系人与商机的关联请求
     * @return 创建联系人与商机的关联是否成功
     */
    @PostMapping("/create-business-list2")
    @Operation(summary = "创建联系人与商机的关联")
    @PreAuthorize("@ss.hasPermission('crm:contact:create-business')")
    public CommonResult<Boolean> createContactBusinessList2(@Valid @RequestBody ContactBusiness2ReqVO createReqVO) {
        contactBusinessLinkService.createContactBusinessList2(createReqVO);
        return success(true);
    }

    /**
     * 删除联系人与联系人的关联
     *
     * @param deleteReqVO 删除联系人与联系人的关联请求
     * @return 删除联系人与联系人的关联是否成功
     */
    @DeleteMapping("/delete-business-list")
    @Operation(summary = "删除联系人与联系人的关联")
    @PreAuthorize("@ss.hasPermission('crm:contact:delete-business')")
    public CommonResult<Boolean> deleteContactBusinessList(@Valid @RequestBody ContactBusinessReqVO deleteReqVO) {
        contactBusinessLinkService.deleteContactBusinessList(deleteReqVO);
        return success(true);
    }

    /**
     * 删除联系人与联系人的关联
     *
     * @param deleteReqVO 删除联系人与联系人的关联请求
     * @return 删除联系人与联系人的关联是否成功
     */
    @DeleteMapping("/delete-business-list2")
    @Operation(summary = "删除联系人与联系人的关联")
    @PreAuthorize("@ss.hasPermission('crm:contact:delete-business')")
    public CommonResult<Boolean> deleteContactBusinessList(@Valid @RequestBody ContactBusiness2ReqVO deleteReqVO) {
        contactBusinessLinkService.deleteContactBusinessList2(deleteReqVO);
        return success(true);
    }

    /**
     * 构建联系人详情
     *
     * @param contact 联系人
     * @return 联系人
     */
    private ContactRespVO buildContactDetail(ContactDO contact) {
        if (contact == null) {
            return null;
        }
        return buildContactDetailList(singletonList(contact)).get(0);
    }

    /**
     * 构建联系人详情列表
     *
     * @param contactList 联系人列表
     * @return 联系人详情列表
     */
    private List<ContactRespVO> buildContactDetailList(List<ContactDO> contactList) {
        if (CollUtil.isEmpty(contactList)) {
            return Collections.emptyList();
        }
        // 1.1 获取客户列表
        Map<Long, CustomerDO> customerMap = customerService.getCustomerMap(convertSet(contactList, ContactDO::getCustomerId));
        // 1.2 获取创建人、负责人列表
        Map<Long, AdminUserRespDTO> userMap = adminUserApi.getUserMap(convertListByFlatMap(contactList, contact -> Stream.of(NumberUtils.parseLong(contact.getCreator()), contact.getOwnerUserId())));
        Map<Long, DeptRespDTO> deptMap = deptApi.getDeptMap(convertSet(userMap.values(), AdminUserRespDTO::getDeptId));
        // 1.3 直属上级 Map
        Map<Long, ContactDO> parentContactMap = contactService.getContactMap(convertSet(contactList, ContactDO::getParentId));
        // 2. 转换成 VO
        return BeanUtils.toBean(contactList, ContactRespVO.class, contactVO -> {
            contactVO.setAreaName(AreaUtils.format(contactVO.getAreaId()));
            // 2.1 设置客户名称
            findAndThen(customerMap, contactVO.getCustomerId(), customer -> contactVO.setCustomerName(customer.getName()));
            // 2.2 设置创建人、负责人名称
            findAndThen(userMap, NumberUtils.parseLong(contactVO.getCreator()), user -> contactVO.setCreatorName(user.getNickname()));
            findAndThen(userMap, contactVO.getOwnerUserId(), user -> {
                contactVO.setOwnerUserName(user.getNickname());
                findAndThen(deptMap, user.getDeptId(), dept -> contactVO.setOwnerUserDeptName(dept.getName()));
            });
            // 2.3 设置直属上级名称
            findAndThen(parentContactMap, contactVO.getParentId(), contact -> contactVO.setParentName(contact.getName()));
        });
    }
}
