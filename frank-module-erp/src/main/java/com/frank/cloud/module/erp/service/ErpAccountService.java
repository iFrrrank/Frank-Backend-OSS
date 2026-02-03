package com.frank.cloud.module.erp.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.erp.entity.ErpAccountDO;
import com.frank.cloud.module.erp.entity.vo.ErpAccountPageReqVO;
import com.frank.cloud.module.erp.entity.vo.ErpAccountSaveReqVO;

import javax.validation.Valid;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;

public interface ErpAccountService {

    /**
     * 创建结算账户
     *
     * @param createReqVO 创建结算账户请求
     * @return 结算账户 Id
     */
    Long createAccount(@Valid ErpAccountSaveReqVO createReqVO);

    /**
     * 更新结算账户
     *
     * @param updateReqVO 更新结算账户请求
     */
    void updateAccount(@Valid ErpAccountSaveReqVO updateReqVO);

    /**
     * 更新结算账户默认状态
     *
     * @param id            账户 Id
     * @param defaultStatus 默认状态
     */
    void updateAccountDefaultStatus(Long id, Boolean defaultStatus);

    /**
     * 删除结算账户
     *
     * @param id 账户 Id
     */
    void deleteAccount(Long id);

    /**
     * 获取结算账户
     *
     * @param id 账户 Id
     * @return 结算账户
     */
    ErpAccountDO getAccount(Long id);

    /**
     * 获取指定状态的结算账户列表
     *
     * @param status 状态
     * @return 结算账户
     */
    List<ErpAccountDO> getAccountListByStatus(Integer status);

    /**
     * 获取结算账户分页列表
     *
     * @param pageReqVO 结算账户分页请求
     * @return 结算账户分页列表
     */
    PageResult<ErpAccountDO> getAccountPage(@Valid ErpAccountPageReqVO pageReqVO);

    /**
     * 校验结算账户
     *
     * @param id 账户 Id
     * @return 结算账户
     */
    ErpAccountDO validateAccount(Long id);

    /**
     * 获取结算账户 Map
     *
     * @param ids 结算账户 Ids
     * @return 结算账户 Map
     */
    default Map<Long, ErpAccountDO> getAccountMap(Collection<Long> ids) {
        return convertMap(getAccountList(ids), ErpAccountDO::getId);
    }

    /**
     * 获取结算账户列表
     *
     * @param ids 结算账户 Ids
     * @return 结算账户列表
     */
    List<ErpAccountDO> getAccountList(Collection<Long> ids);
}
