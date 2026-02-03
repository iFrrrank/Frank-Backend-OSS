package com.frank.cloud.module.erp.service.impl;

import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.erp.entity.ErpAccountDO;
import com.frank.cloud.module.erp.entity.vo.ErpAccountPageReqVO;
import com.frank.cloud.module.erp.entity.vo.ErpAccountSaveReqVO;
import com.frank.cloud.module.erp.mapper.ErpAccountMapper;
import com.frank.cloud.module.erp.service.ErpAccountService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collection;
import java.util.List;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.ACCOUNT_NOT_ENABLE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.ACCOUNT_NOT_EXISTS;

@Service
public class ErpAccountServiceImpl implements ErpAccountService {

    @Resource
    private ErpAccountMapper accountMapper;

    /**
     * 创建结算账户
     *
     * @param createReqVO 创建结算账户请求
     * @return 结算账户 Id
     */
    @Override
    public Long createAccount(ErpAccountSaveReqVO createReqVO) {
        // 插入
        ErpAccountDO account = BeanUtils.toBean(createReqVO, ErpAccountDO.class);
        accountMapper.insert(account);
        // 返回
        return account.getId();
    }

    /**
     * 更新结算账户
     *
     * @param updateReqVO 更新结算账户请求
     */
    @Override
    public void updateAccount(ErpAccountSaveReqVO updateReqVO) {
        // 校验结算账户是否存在
        validateAccountExists(updateReqVO.getId());
        // 更新
        ErpAccountDO updateObj = BeanUtils.toBean(updateReqVO, ErpAccountDO.class);
        accountMapper.updateById(updateObj);
    }

    /**
     * 更新结算账户默认状态
     *
     * @param id            账户 Id
     * @param defaultStatus 默认状态
     */
    @Override
    public void updateAccountDefaultStatus(Long id, Boolean defaultStatus) {
        // 1. 校验结算账户是否存在
        validateAccountExists(id);

        // 2.1 如果开启，则需要关闭所有其它的默认
        if (defaultStatus) {
            ErpAccountDO account = accountMapper.selectByDefaultStatus();
            if (account != null) {
                accountMapper.updateById(new ErpAccountDO().setId(account.getId()).setDefaultStatus(false));
            }
        }
        // 2.2 更新对应的默认状态
        accountMapper.updateById(new ErpAccountDO().setId(id).setDefaultStatus(defaultStatus));
    }

    /**
     * 删除结算账户
     *
     * @param id 账户 Id
     */
    @Override
    public void deleteAccount(Long id) {
        // 校验结算账户是否存在
        validateAccountExists(id);
        // 删除
        accountMapper.deleteById(id);
    }

    /**
     * 获取结算账户
     *
     * @param id 账户 Id
     * @return 结算账户
     */
    @Override
    public ErpAccountDO getAccount(Long id) {
        return accountMapper.selectById(id);
    }

    /**
     * 获取指定状态的结算账户列表
     *
     * @param status 状态
     * @return 结算账户
     */
    @Override
    public List<ErpAccountDO> getAccountListByStatus(Integer status) {
        return accountMapper.selectListByStatus(status);
    }

    /**
     * 获取结算账户分页列表
     *
     * @param pageReqVO 结算账户分页请求
     * @return 结算账户分页列表
     */
    @Override
    public PageResult<ErpAccountDO> getAccountPage(ErpAccountPageReqVO pageReqVO) {
        return accountMapper.selectPage(pageReqVO);
    }

    /**
     * 校验结算账户
     *
     * @param id 账户 Id
     * @return 结算账户
     */
    @Override
    public ErpAccountDO validateAccount(Long id) {
        ErpAccountDO account = accountMapper.selectById(id);
        if (account == null) {
            throw exception(ACCOUNT_NOT_EXISTS);
        }
        if (CommonStatusEnum.isDisable(account.getStatus())) {
            throw exception(ACCOUNT_NOT_ENABLE, account.getName());
        }
        return account;
    }

    /**
     * 获取结算账户列表
     *
     * @param ids 结算账户 Ids
     * @return 结算账户列表
     */
    @Override
    public List<ErpAccountDO> getAccountList(Collection<Long> ids) {
        return accountMapper.selectByIds(ids);
    }

    /**
     * 校验结算账户是否存在
     *
     * @param id 结算账户 Id
     */
    private void validateAccountExists(Long id) {
        if (accountMapper.selectById(id) == null) {
            throw exception(ACCOUNT_NOT_EXISTS);
        }
    }
}
