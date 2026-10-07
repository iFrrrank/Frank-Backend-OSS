package com.frank.cloud.module.hrm.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.enums.HrmSalaryChangeRecordTypeEnum;
import com.frank.cloud.module.hrm.entity.HrmSalaryChangeRecordDO;
import com.frank.cloud.module.hrm.entity.vo.HrmSalaryChangeRecordRespVO;
import com.frank.cloud.module.hrm.service.HrmSalaryChangeRecordService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;

@Tag(name = "管理后台 - HRM 定薪/调薪记录")
@RestController
@RequestMapping("/hrm/salary/change-record")
@Validated
public class HrmSalaryChangeRecordController {

    @Resource
    private HrmSalaryChangeRecordService salaryChangeRecordService;

    /**
     * 获取定薪/调薪记录
     *
     * @param id 定薪/调薪记录 Id
     * @return 定薪/调薪记录详情
     */
    @GetMapping("/get")
    @Operation(summary = "获取定薪/调薪记录")
    @Parameter(name = "id", description = "定薪/调薪记录 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:salary:employee-info:query')")
    public CommonResult<HrmSalaryChangeRecordRespVO> getSalaryChangeRecord(@RequestParam("id") Long id) {
        return success(buildSalaryChangeRecordRespVO(salaryChangeRecordService.getSalaryChangeRecord(id)));
    }

    /**
     * 获取定薪/调薪记录列表
     *
     * @param employeeId 员工 Id
     * @return 定薪/调薪记录列表
     */
    @GetMapping("/list")
    @Operation(summary = "获取定薪/调薪记录列表")
    @Parameter(name = "employeeId", description = "员工 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:salary:employee-info:query')")
    public CommonResult<List<HrmSalaryChangeRecordRespVO>> getSalaryChangeRecordList(@RequestParam("employeeId") Long employeeId) {
        return success(convertList(salaryChangeRecordService.getSalaryChangeRecordList(employeeId), this::buildSalaryChangeRecordRespVO));
    }

    /**
     * 取消定薪/调薪记录
     *
     * @param id 定薪/调薪记录 Id
     * @return 取消是否成功
     */
    @PutMapping("/cancel")
    @Operation(summary = "取消定薪/调薪记录")
    @Parameter(name = "id", description = "定薪/调薪记录 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:salary:employee-info:update')")
    public CommonResult<Boolean> cancelSalaryChangeRecord(@RequestParam("id") Long id) {
        salaryChangeRecordService.cancelSalaryChangeRecord(id);
        return success(true);
    }

    /**
     * 删除定薪/调薪记录
     *
     * @param id 定薪/调薪记录 Id
     * @return 删除是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除定薪/调薪记录")
    @Parameter(name = "id", description = "定薪/调薪记录 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:salary:change-record:delete')")
    public CommonResult<Boolean> deleteSalaryChangeRecord(@RequestParam("id") Long id) {
        salaryChangeRecordService.deleteSalaryChangeRecord(id);
        return success(true);
    }

    private HrmSalaryChangeRecordRespVO buildSalaryChangeRecordRespVO(HrmSalaryChangeRecordDO changeRecord) {
        if (changeRecord == null) {
            return null;
        }
        HrmSalaryChangeRecordRespVO respVO = BeanUtils.toBean(changeRecord, HrmSalaryChangeRecordRespVO.class);
        respVO.setRecordType(changeRecord.getType());
        respVO.setChangeReason(changeRecord.getReason());
        HrmSalaryChangeRecordTypeEnum recordType = HrmSalaryChangeRecordTypeEnum.valueOf(changeRecord.getType());
        respVO.setRecordTypeName(recordType == null ? null : recordType.getName());
        return respVO;
    }
}
