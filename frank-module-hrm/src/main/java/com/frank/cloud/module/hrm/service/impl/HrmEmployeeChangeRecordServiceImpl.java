package com.frank.cloud.module.hrm.service.impl;

import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.enums.HrmEmployeeChangeTypeEnum;
import com.frank.cloud.module.hrm.entity.HrmEmployeeChangeRecordDO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeChangeRecordCreateReqVO;
import com.frank.cloud.module.hrm.mapper.HrmEmployeeChangeRecordMapper;
import com.frank.cloud.module.hrm.service.HrmEmployeeChangeRecordService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.List;

import static com.frank.cloud.framework.common.util.date.LocalDateTimeUtils.getDayBeginTime;

@Service
public class HrmEmployeeChangeRecordServiceImpl implements HrmEmployeeChangeRecordService {

    @Resource
    private HrmEmployeeChangeRecordMapper changeRecordMapper;

    /**
     * 创建员工异动记录
     *
     * @param createReqVO 创建异动记录请求
     * @return 异动记录
     */
    @Override
    public HrmEmployeeChangeRecordDO createEmployeeChangeRecord(HrmEmployeeChangeRecordCreateReqVO createReqVO) {
        boolean pendingEffect = HrmEmployeeChangeTypeEnum.PENDING_EFFECT_TYPES.contains(createReqVO.getType());
        // 转正、调岗、晋升、降级和转全职按自然日生效；再入职保留实际入职时间
        if (pendingEffect) {
            createReqVO.setEffectTime(getDayBeginTime(createReqVO.getEffectTime()));
        }
        HrmEmployeeChangeRecordDO changeRecord = BeanUtils.toBean(createReqVO, HrmEmployeeChangeRecordDO.class);
        // 非预约生效的再入职记录创建时即视为已生效
        if (!pendingEffect) {
            changeRecord.setAppliedTime(LocalDateTime.now());
        }
        changeRecordMapper.insert(changeRecord);
        return changeRecord;
    }

    /**
     * 更新员工异动记录的实际生效时间
     *
     * @param id          异动记录 Id
     * @param appliedTime 实际生效时间
     */
    @Override
    public void updateEmployeeChangeRecordAppliedTime(Long id, LocalDateTime appliedTime) {
        changeRecordMapper.updateById(new HrmEmployeeChangeRecordDO().setId(id).setAppliedTime(appliedTime));
    }

    /**
     * 获取员工异动记录列表
     *
     * @param employeeId 员工 Id
     * @return 员工异动记录列表
     */
    @Override
    public List<HrmEmployeeChangeRecordDO> getEmployeeChangeRecordListByEmployeeId(Long employeeId) {
        return changeRecordMapper.selectListByEmployeeId(employeeId);
    }
}
