package com.frank.cloud.module.hrm.service.impl;

import com.frank.cloud.module.enums.HrmConfigTypeEnum;
import com.frank.cloud.module.hrm.entity.vo.HrmRecruitEliminateReasonSaveReqVO;
import com.frank.cloud.module.hrm.service.HrmConfigService;
import com.frank.cloud.module.hrm.service.HrmRecruitConfigService;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.service.impl.DiffParseFunction;
import com.mzt.logapi.starter.annotation.LogRecord;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertLinkedSet;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_RECRUIT_CONFIG_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_RECRUIT_ELIMINATE_REASON_UPDATE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_RECRUIT_ELIMINATE_REASON_UPDATE_SUCCESS;

@Service
@Validated
public class HrmRecruitConfigServiceImpl implements HrmRecruitConfigService {

    @Resource
    private HrmConfigService configService;

    /**
     * 保存招聘淘汰原因
     *
     * @param saveReqVO 招聘淘汰原因保存请求
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = HRM_RECRUIT_CONFIG_TYPE, subType = HRM_RECRUIT_ELIMINATE_REASON_UPDATE_SUB_TYPE, bizNo = "{{#configType}}", success = HRM_RECRUIT_ELIMINATE_REASON_UPDATE_SUCCESS)
    public void saveRecruitEliminateReason(HrmRecruitEliminateReasonSaveReqVO saveReqVO) {
        // 1. 过滤并去重淘汰原因
        List<String> reasons = new ArrayList<>(convertLinkedSet(saveReqVO.getReasons(), String::trim, StringUtils::hasText));
        HrmRecruitEliminateReasonSaveReqVO oldConfig = new HrmRecruitEliminateReasonSaveReqVO().setReasons(getRecruitEliminateReasonList());
        saveReqVO.setReasons(reasons);

        // 2. 保存淘汰原因
        configService.replaceConfigValueList(HrmConfigTypeEnum.RECRUIT_ELIMINATE.getType(), reasons);

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("configType", HrmConfigTypeEnum.RECRUIT_ELIMINATE.getType());
        LogRecordContext.putVariable(DiffParseFunction.OLD_OBJECT, oldConfig);
    }

    /**
     * 获取招聘淘汰原因列表
     *
     * @return 招聘淘汰原因列表
     */
    @Override
    public List<String> getRecruitEliminateReasonList() {
        return configService.getConfigValueList(HrmConfigTypeEnum.RECRUIT_ELIMINATE.getType());
    }
}
