package com.frank.cloud.module.system.service.impl;

import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.system.entity.MailAccountDO;
import com.frank.cloud.module.system.entity.vo.MailAccountSaveReqVO;
import com.frank.cloud.module.system.mapper.MailAccountMapper;
import com.frank.cloud.module.system.service.MailAccountService;
import com.frank.cloud.module.system.utils.RedisKeyConstants;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.MAIL_ACCOUNT_NOT_EXISTS;

@Service
public class MailAccountServiceImpl implements MailAccountService {

    @Resource
    private MailAccountMapper mailAccountMapper;

    /**
     * 创建邮箱账号
     *
     * @param createReqVO 创建邮箱账号请求
     * @return 邮箱账号
     */
    @Override
    public Long createMailAccount(MailAccountSaveReqVO createReqVO) {
        MailAccountDO account = BeanUtils.toBean(createReqVO, MailAccountDO.class);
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
    public void updateMailAccount(MailAccountSaveReqVO updateReqVO) {
        // 校验邮箱账号是否存在
        validateMailAccountExists(updateReqVO.getId());

        // 更新
        MailAccountDO updateObj = BeanUtils.toBean(updateReqVO, MailAccountDO.class);
        mailAccountMapper.updateById(updateObj);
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
