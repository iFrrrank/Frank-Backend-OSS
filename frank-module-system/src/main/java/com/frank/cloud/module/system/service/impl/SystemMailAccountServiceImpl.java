package com.frank.cloud.module.system.service.impl;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.system.utils.RedisKeyConstants;
import com.frank.cloud.module.system.entity.SystemMailAccountDO;
import com.frank.cloud.module.system.entity.vo.SystemMailAccountPageReqVO;
import com.frank.cloud.module.system.entity.vo.SystemMailAccountSaveReqVO;
import com.frank.cloud.module.system.mapper.SystemMailAccountMapper;
import com.frank.cloud.module.system.service.SystemMailAccountService;
import com.frank.cloud.module.system.service.SystemMailTemplateService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.List;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.MAIL_ACCOUNT_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.MAIL_ACCOUNT_RELATE_TEMPLATE_EXISTS;

@Service
@Validated
@Slf4j
public class SystemMailAccountServiceImpl implements SystemMailAccountService {

    @Resource
    private SystemMailAccountMapper mailAccountMapper;

    @Resource
    private SystemMailTemplateService mailTemplateService;

    /**
     * 创建邮箱账号
     *
     * @param createReqVO 创建邮箱账号请求
     * @return 邮箱账号 Id
     */
    @Override
    public Long createMailAccount(SystemMailAccountSaveReqVO createReqVO) {
        SystemMailAccountDO account = BeanUtils.toBean(createReqVO, SystemMailAccountDO.class);
        mailAccountMapper.insert(account);
        return account.getId();
    }

    /**
     * 修改邮箱账号
     *
     * @param updateReqVO 修改邮箱账号请求
     */
    @Override
    @CacheEvict(value = RedisKeyConstants.MAIL_ACCOUNT, key = "#updateReqVO.id")
    public void updateMailAccount(SystemMailAccountSaveReqVO updateReqVO) {
        // 校验邮箱账号是否存在
        validateMailAccountExists(updateReqVO.getId());

        // 更新
        SystemMailAccountDO updateObj = BeanUtils.toBean(updateReqVO, SystemMailAccountDO.class);
        mailAccountMapper.updateById(updateObj);
    }

    /**
     * 删除邮箱账号
     *
     * @param id 邮箱账号 Id
     */
    @Override
    @CacheEvict(value = RedisKeyConstants.MAIL_ACCOUNT, key = "#id")
    public void deleteMailAccount(Long id) {
        // 校验是否存在账号
        validateMailAccountExists(id);
        // 校验是否存在关联模版
        if (mailTemplateService.getMailTemplateCountByAccountId(id) > 0) {
            throw exception(MAIL_ACCOUNT_RELATE_TEMPLATE_EXISTS);
        }
        // 删除
        mailAccountMapper.deleteById(id);
    }

    /**
     * 批量删除邮箱账号
     *
     * @param ids 邮箱账号编号列表
     */
    @Override
    @CacheEvict(value = RedisKeyConstants.MAIL_ACCOUNT,
            allEntries = true)
    public void deleteMailAccountList(List<Long> ids) {
        // 1. 校验是否存在关联模版
        for (Long id : ids) {
            if (mailTemplateService.getMailTemplateCountByAccountId(id) > 0) {
                throw exception(MAIL_ACCOUNT_RELATE_TEMPLATE_EXISTS);
            }
        }

        // 2. 批量删除
        mailAccountMapper.deleteByIds(ids);
    }

    /**
     * 获取邮箱账号
     *
     * @param id 邮箱账号 Id
     * @return 邮箱账号
     */
    @Override
    public SystemMailAccountDO getMailAccount(Long id) {
        return mailAccountMapper.selectById(id);
    }

    /**
     * 获取邮箱账号分页列表
     *
     * @param pageReqVO 分页请求
     * @return 邮箱账号分页列表
     */
    @Override
    public PageResult<SystemMailAccountDO> getMailAccountPage(SystemMailAccountPageReqVO pageReqVO) {
        return mailAccountMapper.selectPage(pageReqVO);
    }

    /**
     * 获取邮箱账号精简列表
     *
     * @return 邮箱账号精简列表
     */
    @Override
    public List<SystemMailAccountDO> getMailAccountList() {
        return mailAccountMapper.selectList();
    }

    /**
     * 从缓存中获取邮箱账号
     *
     * @param id 邮箱账号 Id
     * @return 邮箱账号
     */
    @Override
    @Cacheable(value = RedisKeyConstants.MAIL_ACCOUNT, key = "#id", unless = "#result == null")
    public SystemMailAccountDO getMailAccountFromCache(Long id) {
        return getMailAccount(id);
    }

    /**
     * 校验邮箱账号是否存在
     *
     * @param id 邮箱账号 Id
     */
    private void validateMailAccountExists(Long id) {
        if (mailAccountMapper.selectById(id) == null) {
            throw exception(MAIL_ACCOUNT_NOT_EXISTS);
        }
    }
}
