package com.frank.cloud.module.hrm.service.impl;

import cn.hutool.core.util.ObjUtil;
import com.frank.cloud.framework.common.util.date.LocalDateTimeUtils;
import com.frank.cloud.module.enums.HrmSalaryChangeRecordStatusEnum;
import com.frank.cloud.module.enums.HrmSalaryChangeRecordTypeEnum;
import com.frank.cloud.module.hrm.entity.HrmSalaryChangeRecordDO;
import com.frank.cloud.module.hrm.mapper.HrmSalaryChangeRecordMapper;
import com.frank.cloud.module.hrm.service.HrmSalaryChangeRecordService;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SALARY_CHANGE_RECORD_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SALARY_CHANGE_RECORD_STATUS_INVALID;

@Service
@Validated
public class HrmSalaryChangeRecordServiceImpl implements HrmSalaryChangeRecordService {

    @Resource
    private HrmSalaryChangeRecordMapper salaryChangeRecordMapper;

    /**
     * 创建定薪/调薪记录
     *
     * @param changeRecord 定薪/调薪记录
     * @return 记录 Id
     */
    @Override
    public Long createSalaryChangeRecord(HrmSalaryChangeRecordDO changeRecord) {
        salaryChangeRecordMapper.insert(changeRecord);
        return changeRecord.getId();
    }

    /**
     * 更新定薪/调薪记录
     *
     * @param changeRecord 定薪/调薪记录
     */
    @Override
    public void updateSalaryChangeRecord(HrmSalaryChangeRecordDO changeRecord) {
        salaryChangeRecordMapper.updateById(changeRecord);
    }

    /**
     * 按原状态更新定薪/调薪记录状态
     *
     * @param id        记录编号
     * @param oldStatus 原状态
     * @param newStatus 新状态
     * @return 更新是否成功
     */
    @Override
    public boolean updateSalaryChangeRecordStatus(Long id, Integer oldStatus, Integer newStatus) {
        return salaryChangeRecordMapper.updateByIdAndStatus(new HrmSalaryChangeRecordDO().setId(id).setStatus(newStatus), oldStatus) > 0;
    }

    /**
     * 校验定薪/调薪记录是否存在
     *
     * @param id 记录编号
     * @return 定薪/调薪记录
     */
    @Override
    public HrmSalaryChangeRecordDO validateSalaryChangeRecordExists(Long id) {
        HrmSalaryChangeRecordDO changeRecord = salaryChangeRecordMapper.selectById(id);
        if (changeRecord == null) {
            throw exception(SALARY_CHANGE_RECORD_NOT_EXISTS);
        }
        return changeRecord;
    }

    /**
     * 判断员工是否存在待生效的定薪/调薪记录
     *
     * @param employeeId 员工 Id
     * @param excludeId  排除的记录编号
     * @return 是否存在
     */
    @Override
    public boolean hasPendingSalaryChangeRecord(Long employeeId, Long excludeId) {
        return salaryChangeRecordMapper.selectCountByEmployeeIdAndStatus(employeeId, HrmSalaryChangeRecordStatusEnum.PENDING.getStatus(), excludeId) > 0;
    }

    /**
     * 判断员工是否存在未取消的调薪记录
     *
     * @param employeeId 员工 Id
     * @return 是否存在
     */
    @Override
    public boolean hasUncancelledSalaryAdjustmentRecord(Long employeeId) {
        return salaryChangeRecordMapper.selectCountByEmployeeIdAndTypeAndStatusNot(
                employeeId, HrmSalaryChangeRecordTypeEnum.SALARY_ADJUSTMENT.getType(),
                HrmSalaryChangeRecordStatusEnum.CANCELLED.getStatus()) > 0;
    }

    /**
     * 获取员工定薪记录
     *
     * @param employeeId 员工 Id
     * @return 定薪记录
     */
    @Override
    public HrmSalaryChangeRecordDO getSalarySetRecordByEmployeeId(Long employeeId) {
        return salaryChangeRecordMapper.selectByEmployeeIdAndType(employeeId, HrmSalaryChangeRecordTypeEnum.SALARY_SET.getType());
    }

    /**
     * 获取定薪/调薪记录
     *
     * @param id 定薪/调薪记录 Id
     * @return 定薪/调薪记录详情
     */
    @Override
    public HrmSalaryChangeRecordDO getSalaryChangeRecord(Long id) {
        return salaryChangeRecordMapper.selectById(id);
    }

    /**
     * 获取定薪/调薪记录列表
     *
     * @param employeeId 员工 Id
     * @return 定薪/调薪记录列表
     */
    @Override
    public List<HrmSalaryChangeRecordDO> getSalaryChangeRecordList(Long employeeId) {
        return salaryChangeRecordMapper.selectListByEmployeeId(employeeId);
    }

    /**
     * 取消定薪/调薪记录
     *
     * @param id 定薪/调薪记录 Id
     */
    @Override
    public void cancelSalaryChangeRecord(Long id) {
        // 1. 校验记录处于待生效状态
        HrmSalaryChangeRecordDO changeRecord = validateSalaryChangeRecordExists(id);
        if (ObjUtil.notEqual(changeRecord.getStatus(), HrmSalaryChangeRecordStatusEnum.PENDING.getStatus())) {
            throw exception(SALARY_CHANGE_RECORD_STATUS_INVALID);
        }

        // 2. 取消定薪/调薪记录
        if (!updateSalaryChangeRecordStatus(id, HrmSalaryChangeRecordStatusEnum.PENDING.getStatus(), HrmSalaryChangeRecordStatusEnum.CANCELLED.getStatus())) {
            throw exception(SALARY_CHANGE_RECORD_STATUS_INVALID);
        }
    }

    /**
     * 删除定薪/调薪记录
     *
     * @param id 定薪/调薪记录 Id
     */
    @Override
    public void deleteSalaryChangeRecord(Long id) {
        // 1. 校验已生效记录不能删除
        HrmSalaryChangeRecordDO changeRecord = validateSalaryChangeRecordExists(id);
        if (ObjUtil.equal(changeRecord.getStatus(), HrmSalaryChangeRecordStatusEnum.EFFECTIVE.getStatus())) {
            throw exception(SALARY_CHANGE_RECORD_STATUS_INVALID);
        }

        // 2. 删除定薪/调薪记录
        salaryChangeRecordMapper.deleteById(id);
    }

    /**
     * 获取指定日期前已到期的调薪记录数量
     *
     * @param targetDate 目标日期
     * @return 到期记录数量
     */
    @Override
    public long getDueSalaryChangeCount(LocalDate targetDate) {
        LocalDate date = targetDate == null ? LocalDate.now() : targetDate;
        LocalDateTime dayEndTime = LocalDateTimeUtils.getDayEndTime(date);
        return salaryChangeRecordMapper.selectCountByStatusAndEffectTimeBeforeOrEqual(HrmSalaryChangeRecordStatusEnum.PENDING.getStatus(), dayEndTime);
    }

    /**
     * 获取指定日期前已到期的调薪记录列表
     *
     * @param targetDate 目标日期
     * @return 到期记录列表
     */
    @Override
    public List<HrmSalaryChangeRecordDO> getDueSalaryChangeRecordList(LocalDate targetDate) {
        LocalDate date = targetDate == null ? LocalDate.now() : targetDate;
        LocalDateTime dayEndTime = LocalDateTimeUtils.getDayEndTime(date);
        return salaryChangeRecordMapper.selectListByStatusAndEffectTimeBeforeOrEqual(HrmSalaryChangeRecordStatusEnum.PENDING.getStatus(), dayEndTime);
    }
}
