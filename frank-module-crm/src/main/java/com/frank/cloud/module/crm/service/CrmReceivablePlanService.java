package com.frank.cloud.module.crm.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.crm.entity.CrmReceivablePlanDO;
import com.frank.cloud.module.crm.entity.vo.CrmReceivablePlanPageReqVO;
import com.frank.cloud.module.crm.entity.vo.CrmReceivablePlanSaveReqVO;

import javax.validation.Valid;

public interface CrmReceivablePlanService {

    /**
     * 创建回款计划
     *
     * @param createReqVO 创建回款计划请求
     * @return 回款计划 Id
     */
    Long createReceivablePlan(@Valid CrmReceivablePlanSaveReqVO createReqVO);

    /**
     * 更新回款计划
     *
     * @param updateReqVO 更新回款计划请求
     */
    void updateReceivablePlan(@Valid CrmReceivablePlanSaveReqVO updateReqVO);

    /**
     * 删除回款计划
     *
     * @param id 回款计划 Id
     */
    void deleteReceivablePlan(Long id);

    /**
     * 获取回款计划
     *
     * @param id 回款计划 Id
     * @return 回款计划
     */
    CrmReceivablePlanDO getReceivablePlan(Long id);

    /**
     * 获取回款计划分页列表
     *
     * @param pageReqVO 回款计划分页请求
     * @param userId    用户 Id
     * @return 回款计划分页列表
     */
    PageResult<CrmReceivablePlanDO> getReceivablePlanPage(@Valid CrmReceivablePlanPageReqVO pageReqVO, Long userId);

    /**
     * 基于指定客户获取回款计划分页列表
     *
     * @param pageReqVO 回款计划分页请求
     * @return 回款计划分页列表
     */
    PageResult<CrmReceivablePlanDO> getReceivablePlanPageByCustomerId(@Valid CrmReceivablePlanPageReqVO pageReqVO);

    /**
     * 获取待回款提醒数量
     *
     * @param userId 用户 Id
     * @return 待回款提醒数量
     */
    Long getReceivablePlanRemindCount(Long userId);

    /**
     * 更新回款计划关联的回款 Id
     *
     * @param id           回款计划 Id
     * @param receivableId 回款 Id
     */
    void updateReceivablePlanReceivableId(Long id, Long receivableId);
}
