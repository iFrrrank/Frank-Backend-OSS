package com.frank.cloud.module.hrm.service.impl;

import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.hrm.entity.HrmEmployeeQuitInfoDO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeQuitInfoSaveReqVO;
import com.frank.cloud.module.hrm.mapper.HrmEmployeeQuitInfoMapper;
import com.frank.cloud.module.hrm.service.HrmEmployeeQuitInfoService;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;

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
}
