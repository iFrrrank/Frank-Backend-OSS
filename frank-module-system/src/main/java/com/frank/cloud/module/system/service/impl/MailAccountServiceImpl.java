package com.frank.cloud.module.system.service.impl;

import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.system.entity.MailAccountDO;
import com.frank.cloud.module.system.entity.vo.MailAccountSaveReqVO;
import com.frank.cloud.module.system.mapper.MailAccountMapper;
import com.frank.cloud.module.system.service.MailAccountService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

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
}
