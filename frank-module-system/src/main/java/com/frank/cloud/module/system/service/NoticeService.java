package com.frank.cloud.module.system.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.system.entity.NoticeDO;
import com.frank.cloud.module.system.entity.vo.NoticePageReqVO;
import com.frank.cloud.module.system.entity.vo.NoticeSaveReqVO;

public interface NoticeService {

    /**
     * 创建通知公告
     *
     * @param createReqVO 创建通知公告请求
     * @return 通知公告 Id
     */
    Long createNotice(NoticeSaveReqVO createReqVO);

    /**
     * 修改通知公告
     *
     * @param updateReqVO 修改通知公告请求
     */
    void updateNotice(NoticeSaveReqVO updateReqVO);

    /**
     * 删除通知公告
     *
     * @param id 通知公告 Id
     */
    void deleteNotice(Long id);

    /**
     * 获取通知公告分页列表
     *
     * @param pageReqVO 通知公告分页请求
     * @return 通知公告分页列表
     */
    PageResult<NoticeDO> getNoticePage(NoticePageReqVO pageReqVO);

    /**
     * 获取通知公告
     *
     * @param id 通知公告 Id
     * @return 通知公告
     */
    NoticeDO getNotice(Long id);
}
