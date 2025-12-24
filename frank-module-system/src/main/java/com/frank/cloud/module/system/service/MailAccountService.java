package com.frank.cloud.module.system.service;

import com.frank.cloud.module.system.entity.vo.MailAccountSaveReqVO;

public interface MailAccountService {

    /**
     * 创建邮箱账号
     *
     * @param createReqVO 创建邮箱账号请求
     * @return 邮箱账号 Id
     */
    Long createMailAccount(MailAccountSaveReqVO createReqVO);
}
