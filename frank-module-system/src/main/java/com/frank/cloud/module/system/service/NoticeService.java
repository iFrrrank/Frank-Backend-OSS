package com.frank.cloud.module.system.service;

import com.frank.cloud.module.system.entity.vo.NoticeSaveReqVO;

public interface NoticeService {

    /**
     * 创建通知公告
     *
     * @param createReqVO 创建通知公告请求
     * @return 通知公告 Id
     */
    Long createNotice(NoticeSaveReqVO createReqVO);
}
