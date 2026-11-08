package com.frank.cloud.module.fms.service;

import com.frank.cloud.module.fms.entity.FmsFinanceParameterDO;
import com.frank.cloud.module.fms.entity.vo.FmsAccountSetInitializeReqVO;
import com.frank.cloud.module.fms.entity.vo.FmsFinanceParameterUpdateReqVO;

public interface FmsFinanceParameterService {

    /**
     * 初始化财务参数
     *
     * @param accountSetId    账套 Id
     * @param initializeReqVO 账套初始化信息
     */
    void initializeFinanceParameter(Long accountSetId, FmsAccountSetInitializeReqVO initializeReqVO);

    /**
     * 获取财务参数
     *
     * @param accountSetId 账套 Id
     * @param userId       用户 Id
     * @return 财务参数
     */
    FmsFinanceParameterDO getFinanceParameter(Long accountSetId, Long userId);

    /**
     * 获取财务参数
     *
     * @param accountSetId 账套 Id
     * @return 财务参数
     */
    FmsFinanceParameterDO getFinanceParameter(Long accountSetId);

    /**
     * 将标准科目编码转换为账套实际科目编码
     *
     * @param standardCode    标准科目编码
     * @param subjectCodeRule 科目编码规则
     * @return 账套实际科目编码
     */
    String convertStandardSubjectCode(String standardCode, String subjectCodeRule);

    /**
     * 更新财务参数
     *
     * @param updateReqVO 更新财务参数请求
     * @param userId      用户 Id
     */
    void updateFinanceParameter(FmsFinanceParameterUpdateReqVO updateReqVO, Long userId);
}
