package com.frank.cloud.module.crm.service;

import com.frank.cloud.module.crm.entity.FollowUpRecordDO;
import com.frank.cloud.module.crm.entity.bo.FollowUpCreateReqBO;
import com.frank.cloud.module.crm.entity.vo.FollowUpRecordSaveReqVO;

import javax.validation.Valid;
import java.util.Collection;
import java.util.List;

public interface FollowUpRecordService {

    /**
     * 创建跟进记录
     *
     * @param createReqVO 创建跟进记录请求
     * @return 跟进记录 Id
     */
    Long createFollowUpRecord(@Valid FollowUpRecordSaveReqVO createReqVO);

    /**
     * 删除跟进记录
     *
     * @param id     跟进记录 Id
     * @param userId 用户 Id
     */
    void deleteFollowUpRecord(Long id, Long userId);

    /**
     * 删除跟进
     *
     * @param bizType 模块类型
     * @param bizId   模块数据 Id
     */
    void deleteFollowUpRecordByBiz(Integer bizType, Long bizId);

    /**
     * 获取跟进记录
     *
     * @param id 跟进记录 Id
     * @return 跟进记录
     */
    FollowUpRecordDO getFollowUpRecord(Long id);

    /**
     * 获取跟进记录
     *
     * @param bizType 模块类型
     * @param bizIds  模块数据 Id
     * @return 跟进列表
     */
    List<FollowUpRecordDO> getFollowUpRecordByBiz(Integer bizType, Collection<Long> bizIds);

    /**
     * 创建更进
     *
     * @param list 创建更进请求
     */
    void createFollowUpRecordBatch(List<FollowUpCreateReqBO> list);
}
