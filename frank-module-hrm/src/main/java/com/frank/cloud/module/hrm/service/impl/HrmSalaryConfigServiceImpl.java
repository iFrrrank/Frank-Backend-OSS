package com.frank.cloud.module.hrm.service.impl;

import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.hrm.entity.HrmSalaryConfigDO;
import com.frank.cloud.module.hrm.entity.vo.HrmSalaryConfigCreateReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmSalaryConfigUpdateReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmSalaryMonthRecordCreateReqVO;
import com.frank.cloud.module.hrm.mapper.HrmSalaryConfigMapper;
import com.frank.cloud.module.hrm.service.HrmSalaryConfigService;
import com.frank.cloud.module.hrm.service.HrmSalaryMonthRecordService;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.service.impl.DiffParseFunction;
import com.mzt.logapi.starter.annotation.LogRecord;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SALARY_CONFIG_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SALARY_CONFIG_NOT_EXISTS;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_SALARY_CONFIG_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_SALARY_CONFIG_UPDATE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_SALARY_CONFIG_UPDATE_SUCCESS;

@Service
@Validated
public class HrmSalaryConfigServiceImpl implements HrmSalaryConfigService {

    @Resource
    private HrmSalaryConfigMapper salaryConfigMapper;

    @Resource
    @Lazy
    private HrmSalaryMonthRecordService salaryMonthRecordService;

    /**
     * 创建薪资配置
     *
     * @param createReqVO 创建薪资配置请求
     * @return 薪资配置 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createSalaryConfig(HrmSalaryConfigCreateReqVO createReqVO) {
        // 1. 校验计薪配置不存在
        validateSalaryConfigNotExists();

        // 2. 创建计薪配置，结束日由开始日推导
        HrmSalaryConfigDO config = BeanUtils.toBean(createReqVO, HrmSalaryConfigDO.class);
        config.setCycleEndDay(config.getCycleStartDay() == 1 ? 31 : config.getCycleStartDay() - 1);
        salaryConfigMapper.insert(config);

        // 3. 创建启用月份的工资表
        HrmSalaryMonthRecordCreateReqVO monthRecordCreateReqVO = new HrmSalaryMonthRecordCreateReqVO().setYear(config.getStartYear()).setMonth(config.getStartMonth());
        salaryMonthRecordService.createMonthRecord(monthRecordCreateReqVO);
        return config.getId();
    }

    /**
     * 更新薪资配置
     *
     * @param updateReqVO 更新薪资配置请求
     */
    @Override
    @LogRecord(type = HRM_SALARY_CONFIG_TYPE, subType = HRM_SALARY_CONFIG_UPDATE_SUB_TYPE, bizNo = "{{#salaryConfig.id}}", success = HRM_SALARY_CONFIG_UPDATE_SUCCESS)
    public void updateSalaryConfig(HrmSalaryConfigUpdateReqVO updateReqVO) {
        // 1. 校验计薪配置存在
        HrmSalaryConfigDO config = validateSalaryConfigExists();

        // 2. 更新计薪配置
        salaryConfigMapper.updateById(new HrmSalaryConfigDO().setId(config.getId())
                .setSocialSecurityMonthType(updateReqVO.getSocialSecurityMonthType()));

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("salaryConfig", config);
        LogRecordContext.putVariable(DiffParseFunction.OLD_OBJECT, BeanUtils.toBean(config, HrmSalaryConfigUpdateReqVO.class));
    }

    /**
     * 获取薪资配置
     *
     * @return 薪资配置详情
     */
    @Override
    public HrmSalaryConfigDO getSalaryConfig() {
        return salaryConfigMapper.selectFirst();
    }

    /**
     * 校验计薪配置不存在
     */
    private void validateSalaryConfigNotExists() {
        if (salaryConfigMapper.selectFirst() != null) {
            throw exception(SALARY_CONFIG_EXISTS);
        }
    }

    /**
     * 校验计薪配置存在
     *
     * @return 计薪配置
     */
    private HrmSalaryConfigDO validateSalaryConfigExists() {
        HrmSalaryConfigDO config = salaryConfigMapper.selectFirst();
        if (config == null) {
            throw exception(SALARY_CONFIG_NOT_EXISTS);
        }
        return config;
    }
}
