package com.frank.cloud.module.hrm.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.hrm.entity.HrmInsuranceMonthRecordDO;
import com.frank.cloud.module.hrm.entity.vo.HrmInsuranceMonthRecordCreateReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmInsuranceMonthRecordRespVO;
import com.frank.cloud.module.hrm.service.HrmInsuranceMonthRecordService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.List;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - HRM 月度社保表")
@RestController
@RequestMapping("/hrm/insurance/month-record")
@Validated
public class HrmInsuranceMonthRecordController {

    @Resource
    private HrmInsuranceMonthRecordService insuranceMonthRecordService;

    /**
     * 创建首月社保表
     *
     * @param reqVO 创建首月社保表请求
     * @return 社保表 Id
     */
    @PostMapping("/create-first")
    @Operation(summary = "创建首月社保表")
    @PreAuthorize("@ss.hasPermission('hrm:insurance:month-record:create')")
    public CommonResult<Long> createFirstMonthRecord(@Valid @RequestBody HrmInsuranceMonthRecordCreateReqVO reqVO) {
        return success(insuranceMonthRecordService.createFirstMonthRecord(reqVO));
    }

    /**
     * 创建下月社保表
     *
     * @return 社保表 Id
     */
    @PostMapping("/create-next")
    @Operation(summary = "创建下月社保表")
    @PreAuthorize("@ss.hasPermission('hrm:insurance:month-record:create')")
    public CommonResult<Long> createNextMonthRecord() {
        return success(insuranceMonthRecordService.createNextMonthRecord());
    }

    /**
     * 删除月度社保表
     *
     * @param id 社保表 Id
     * @return 删除是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除月度社保表")
    @Parameter(name = "id", description = "社保表 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:insurance:month-record:delete')")
    public CommonResult<Boolean> deleteMonthRecord(@RequestParam("id") Long id) {
        insuranceMonthRecordService.deleteMonthRecord(id);
        return success(true);
    }

    /**
     * 获取月度社保表
     *
     * @param id 月度社保表 Id
     * @return 月度社保表
     */
    @GetMapping("/get")
    @Operation(summary = "获取月度社保表")
    @Parameter(name = "id", description = "月度社保表 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:insurance:month-record:query')")
    public CommonResult<HrmInsuranceMonthRecordRespVO> getMonthRecord(@RequestParam("id") Long id) {
        HrmInsuranceMonthRecordDO monthRecord = insuranceMonthRecordService.getMonthRecord(id);
        return success(BeanUtils.toBean(monthRecord, HrmInsuranceMonthRecordRespVO.class));
    }

    /**
     * 获取最近月度社保表
     *
     * @return 最近月度社保表
     */
    @GetMapping("/last")
    @Operation(summary = "获取最近月度社保表")
    @PreAuthorize("@ss.hasPermission('hrm:insurance:month-record:query')")
    public CommonResult<HrmInsuranceMonthRecordRespVO> getLastMonthRecord() {
        HrmInsuranceMonthRecordDO monthRecord = insuranceMonthRecordService.getLastMonthRecord();
        return success(BeanUtils.toBean(monthRecord, HrmInsuranceMonthRecordRespVO.class));
    }

    /**
     * 获取月度社保表列表
     *
     * @param year 年份
     * @return 月度社保表列表
     */
    @GetMapping("/list")
    @Operation(summary = "获取月度社保表列表")
    @Parameter(name = "year", description = "年份", example = "2026")
    @PreAuthorize("@ss.hasPermission('hrm:insurance:month-record:query')")
    public CommonResult<List<HrmInsuranceMonthRecordRespVO>> getMonthRecordList(@RequestParam(value = "year", required = false) Integer year) {
        List<HrmInsuranceMonthRecordDO> monthRecords = insuranceMonthRecordService.getMonthRecordList(year);
        return success(BeanUtils.toBean(monthRecords, HrmInsuranceMonthRecordRespVO.class));
    }
}
