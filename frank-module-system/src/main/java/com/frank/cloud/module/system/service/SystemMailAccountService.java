package com.frank.cloud.module.system.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.system.entity.SystemMailAccountDO;
import com.frank.cloud.module.system.entity.vo.SystemMailAccountPageReqVO;
import com.frank.cloud.module.system.entity.vo.SystemMailAccountSaveReqVO;

import javax.validation.Valid;
import java.util.List;

public interface SystemMailAccountService {

    /**
     * 创建邮箱账号
     *
     * @param createReqVO 创建邮箱账号请求
     * @return 邮箱账号 Id
     */
    Long createMailAccount(SystemMailAccountSaveReqVO createReqVO);

    /**
     * 修改邮箱账号
     *
     * @param updateReqVO 修改邮箱账号请求
     */
    void updateMailAccount(@Valid SystemMailAccountSaveReqVO updateReqVO);

    /**
     * 删除邮箱账号
     *
     * @param id 邮箱账号 Id
     */
    void deleteMailAccount(Long id);

    /**
     * 批量删除邮箱账号
     *
     * @param ids 邮箱账号编号列表
     */
    void deleteMailAccountList(List<Long> ids);

    /**
     * 获取邮箱账号
     *
     * @param id 邮箱账号 Id
     * @return 邮箱账号
     */
    SystemMailAccountDO getMailAccount(Long id);

    /**
     * 获取邮箱账号分页列表
     *
     * @param pageReqVO 分页请求
     * @return 邮箱账号分页列表
     */
    PageResult<SystemMailAccountDO> getMailAccountPage(SystemMailAccountPageReqVO pageReqVO);

    /**
     * 获取邮箱账号精简列表
     *
     * @return 邮箱账号精简列表
     */
    List<SystemMailAccountDO> getMailAccountList();

    /**
     * 从缓存中获取邮箱账号
     *
     * @param id 邮箱账号 Id
     * @return 邮箱账号
     */
    SystemMailAccountDO getMailAccountFromCache(Long id);
}
