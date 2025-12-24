package com.frank.cloud.module.system.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.system.entity.MailAccountDO;
import com.frank.cloud.module.system.entity.vo.MailAccountPageReqVO;
import com.frank.cloud.module.system.entity.vo.MailAccountSaveReqVO;

import javax.validation.Valid;
import java.util.List;

public interface MailAccountService {

    /**
     * 创建邮箱账号
     *
     * @param createReqVO 创建邮箱账号请求
     * @return 邮箱账号 Id
     */
    Long createMailAccount(MailAccountSaveReqVO createReqVO);

    /**
     * 修改邮箱账号
     *
     * @param updateReqVO 修改邮箱账号请求
     */
    void updateMailAccount(@Valid MailAccountSaveReqVO updateReqVO);

    /**
     * 删除邮箱账号
     *
     * @param id 邮箱账号 Id
     */
    void deleteMailAccount(Long id);

    /**
     * 获取邮箱账号
     *
     * @param id 邮箱账号 Id
     * @return 邮箱账号
     */
    MailAccountDO getMailAccount(Long id);

    /**
     * 获取邮箱账号分页列表
     *
     * @param pageReqVO 分页请求
     * @return 邮箱账号分页列表
     */
    PageResult<MailAccountDO> getMailAccountPage(MailAccountPageReqVO pageReqVO);

    /**
     * 获取邮箱账号精简列表
     *
     * @return 邮箱账号精简列表
     */
    List<MailAccountDO> getMailAccountList();

    /**
     * 从缓存中获取邮箱账号
     *
     * @param id 邮箱账号 Id
     * @return 邮箱账号
     */
    MailAccountDO getMailAccountFromCache(Long id);
}
