package com.frank.cloud.module.hrm.service.impl;

import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.hrm.entity.HrmEmployeeQuitInfoDO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeQuitInfoSaveReqVO;
import com.frank.cloud.module.hrm.mapper.HrmEmployeeQuitInfoMapper;
import com.frank.cloud.module.hrm.service.HrmEmployeeQuitInfoService;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.EMPLOYEE_QUIT_INFO_NOT_EXISTS;

@Service
@Validated
public class HrmEmployeeQuitInfoServiceImpl implements HrmEmployeeQuitInfoService {

    @Resource
    private HrmEmployeeQuitInfoMapper quitInfoMapper;

    /**
     *
     * @param employeeId 员工 Id
     */
    @Override
    public void deleteEmployeeQuitInfo(Long employeeId) {
        quitInfoMapper.deleteByEmployeeId(employeeId);
    }

    /**
     * 保存员工离职信息
     *
     * @param saveReqVO 离职信息
     * @return 离职信息 Id
     */
    @Override
    public Long saveEmployeeQuitInfo(HrmEmployeeQuitInfoSaveReqVO saveReqVO) {
        // 1. 校验员工离职信息是否存在
        HrmEmployeeQuitInfoDO quitInfo = BeanUtils.toBean(saveReqVO, HrmEmployeeQuitInfoDO.class);
        HrmEmployeeQuitInfoDO dbQuitInfo = quitInfoMapper.selectByEmployeeId(saveReqVO.getEmployeeId());
        // 2. 保存员工离职信息
        quitInfo.setId(dbQuitInfo == null ? null : dbQuitInfo.getId());
        quitInfoMapper.insertOrUpdate(quitInfo);
        return quitInfo.getId();
    }

    /**
     * 校验员工离职信息是否存在
     *
     * @param employeeId 员工 Id
     * @return 离职信息
     */
    @Override
    public HrmEmployeeQuitInfoDO validateQuitInfoByEmployeeId(Long employeeId) {
        HrmEmployeeQuitInfoDO quitInfo = getQuitInfoByEmployeeId(employeeId);
        if (quitInfo == null) {
            throw exception(EMPLOYEE_QUIT_INFO_NOT_EXISTS);
        }
        return quitInfo;
    }

    /**
     * 获取员工离职信息
     *
     * @param employeeId 员工 Id
     * @return 离职信息
     */
    @Override
    public HrmEmployeeQuitInfoDO getQuitInfoByEmployeeId(Long employeeId) {
        return quitInfoMapper.selectByEmployeeId(employeeId);
    }
}
