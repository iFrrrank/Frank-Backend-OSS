package com.frank.cloud.module.crm.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.crm.entity.CrmClueDO;
import com.frank.cloud.module.crm.entity.vo.CrmCluePageReqVO;
import com.frank.cloud.module.crm.entity.vo.CrmClueSaveReqVO;
import com.frank.cloud.module.crm.entity.vo.CrmClueTransferReqVO;

import javax.validation.Valid;
import java.time.LocalDateTime;

public interface CrmClueService {

    /**
     * 创建线索
     *
     * @param createReqVO 创建线索请求
     * @return 线索 Id
     */
    Long createClue(@Valid CrmClueSaveReqVO createReqVO);

    /**
     * 更新线索
     *
     * @param updateReqVO 更新线索请求
     */
    void updateClue(@Valid CrmClueSaveReqVO updateReqVO);

    /**
     * 删除线索
     *
     * @param id 线索 Id
     */
    void deleteClue(Long id);

    /**
     * 获取线索
     *
     * @param id 线索 Id
     * @return 线索
     */
    CrmClueDO getClue(Long id);

    /**
     * 获取线索分页列表
     *
     * @param pageVO 线索分页请求
     * @param userId 用户 Id
     * @return 线索分页列表
     */
    PageResult<CrmClueDO> getCluePage(@Valid CrmCluePageReqVO pageVO, Long userId);

    /**
     * 线索转移
     *
     * @param reqVO  线索转移请求
     * @param userId 用户 Id
     */
    void transferClue(@Valid CrmClueTransferReqVO reqVO, Long userId);

    /**
     * 线索转化为客户
     *
     * @param id     线索 Id
     * @param userId 用户 Id
     */
    void transformClue(Long id, Long userId);

    /**
     * 获取分配给我的、待跟进的线索数量
     *
     * @param userId 用户 Id
     * @return 线索数量
     */
    Long getFollowClueCount(Long userId);

    /**
     * 更新线索相关的跟进信息
     *
     * @param id                 线索 Id
     * @param contactNextTime    下次联系时间
     * @param contactLastContent 最后联系内容
     */
    void updateClueFollowUp(Long id, LocalDateTime contactNextTime, String contactLastContent);
}
