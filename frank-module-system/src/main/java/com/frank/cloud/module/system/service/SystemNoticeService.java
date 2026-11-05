package com.frank.cloud.module.system.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.system.entity.SystemNoticeDO;
import com.frank.cloud.module.system.entity.vo.SystemNoticePageReqVO;
import com.frank.cloud.module.system.entity.vo.SystemNoticeSaveReqVO;

import java.util.List;

public interface SystemNoticeService {

    /**
     * 创建通知公告
     *
     * @param createReqVO 创建通知公告请求
     * @return 通知公告 Id
     */
    Long createNotice(SystemNoticeSaveReqVO createReqVO);

    /**
     * 修改通知公告
     *
     * @param updateReqVO 修改通知公告请求
     */
    void updateNotice(SystemNoticeSaveReqVO updateReqVO);

    /**
     * 删除通知公告
     *
     * @param id 通知公告 Id
     */
    void deleteNotice(Long id);

    /**
     * 批量删除通知公告
     *
     * @param ids 通知公告 Ids
     */
    void deleteNoticeList(List<Long> ids);

    /**
     * 获取通知公告分页列表
     *
     * @param pageReqVO 通知公告分页请求
     * @return 通知公告分页列表
     */
    PageResult<SystemNoticeDO> getNoticePage(SystemNoticePageReqVO pageReqVO);

    /**
     * 获取通知公告
     *
     * @param id 通知公告 Id
     * @return 通知公告
     */
    SystemNoticeDO getNotice(Long id);
}
