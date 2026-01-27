package com.frank.cloud.module.crm.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.crm.entity.ReceivablePlanDO;
import com.frank.cloud.module.crm.entity.vo.ReceivablePlanPageReqVO;
import com.frank.cloud.module.crm.entity.vo.ReceivablePlanSaveReqVO;

import javax.validation.Valid;

public interface ReceivablePlanService {

    /**
     * 创建回款计划
     *
     * @param createReqVO 创建回款计划请求
     * @return 回款计划 Id
     */
    Long createReceivablePlan(@Valid ReceivablePlanSaveReqVO createReqVO);

    /**
     * 更新回款计划
     *
     * @param updateReqVO 更新回款计划请求
     */
    void updateReceivablePlan(@Valid ReceivablePlanSaveReqVO updateReqVO);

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
    ReceivablePlanDO getReceivablePlan(Long id);

    /**
     * 获取回款计划分页列表
     *
     * @param pageReqVO 回款计划分页请求
     * @param userId    用户 Id
     * @return 回款计划分页列表
     */
    PageResult<ReceivablePlanDO> getReceivablePlanPage(@Valid ReceivablePlanPageReqVO pageReqVO, Long userId);

    /**
     * 基于指定客户获取回款计划分页列表
     *
     * @param pageReqVO 回款计划分页请求
     * @return 回款计划分页列表
     */
    PageResult<ReceivablePlanDO> getReceivablePlanPageByCustomerId(@Valid ReceivablePlanPageReqVO pageReqVO);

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
