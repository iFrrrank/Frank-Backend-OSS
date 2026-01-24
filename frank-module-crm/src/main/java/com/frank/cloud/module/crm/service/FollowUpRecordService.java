package com.frank.cloud.module.crm.service;

public interface FollowUpRecordService {

    /**
     * 删除跟进
     *
     * @param bizType 模块类型
     * @param bizId   模块数据 Id
     */
    void deleteFollowUpRecordByBiz(Integer bizType, Long bizId);
}
