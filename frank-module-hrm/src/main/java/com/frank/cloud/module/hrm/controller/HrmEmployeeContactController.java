package com.frank.cloud.module.hrm.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.hrm.entity.HrmEmployeeContactDO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeContactRespVO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeContactSaveReqVO;
import com.frank.cloud.module.hrm.service.HrmEmployeeContactService;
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

@Tag(name = "管理后台 - HRM 员工联系人")
@RestController
@RequestMapping("/hrm/employee/contact")
@Validated
public class HrmEmployeeContactController {

    @Resource
    private HrmEmployeeContactService contactService;

    /**
     * 创建员工联系人
     *
     * @param reqVO 创建员工联系人请求
     * @return 员工联系人 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建员工联系人")
    @PreAuthorize("@ss.hasPermission('hrm:employee:update')")
    public CommonResult<Long> createContact(@Valid @RequestBody HrmEmployeeContactSaveReqVO reqVO) {
        return success(contactService.createContact(reqVO));
    }

    /**
     * 更新员工联系人
     *
     * @param reqVO 更新员工联系人请求
     * @return 更新员工联系人是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新员工联系人")
    @PreAuthorize("@ss.hasPermission('hrm:employee:update')")
    public CommonResult<Boolean> updateContact(@Valid @RequestBody HrmEmployeeContactSaveReqVO reqVO) {
        contactService.updateContact(reqVO);
        return success(true);
    }

    /**
     * 删除员工联系人
     *
     * @param id 联系人 Id
     * @return 删除员工联系人是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除员工联系人")
    @Parameter(name = "id", description = "联系人 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:employee:delete')")
    public CommonResult<Boolean> deleteContact(@RequestParam("id") Long id) {
        contactService.deleteContact(id);
        return success(true);
    }

    /**
     * 获取员工联系人列表
     *
     * @param employeeId 员工 Id
     * @return 联系人列表
     */
    @GetMapping("/list")
    @Operation(summary = "获取员工联系人列表")
    @Parameter(name = "employeeId", description = "员工 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:employee:query')")
    public CommonResult<List<HrmEmployeeContactRespVO>> getContactList(@RequestParam("employeeId") Long employeeId) {
        List<HrmEmployeeContactDO> contacts = contactService.getContactListByEmployeeId(employeeId);
        return success(BeanUtils.toBean(contacts, HrmEmployeeContactRespVO.class));
    }
}
