package com.frank.cloud.module.fms.service;

import com.frank.cloud.module.fms.entity.FmsAccountUserDO;
import com.frank.cloud.module.fms.entity.vo.FmsAccountUserUpdateReqVO;

import java.util.List;

public interface FmsAccountUserService {

    /**
     * 创建账套主管关系
     *
     * @param accountSetId 账套 Id
     * @param userId       用户 Id
     */
    void createAccountOwner(Long accountSetId, Long userId);

    /**
     * 获取当前用户的账套关系列表
     *
     * @param userId 用户 Id
     * @return 账套关系列表
     */
    List<FmsAccountUserDO> getAccountUserList(Long userId);

    /**
     * 获取账套用户关系
     *
     * @param accountSetId 账套 Id
     * @param userId       用户 Id
     * @return 账套用户关系
     */
    FmsAccountUserDO getAccountUser(Long accountSetId, Long userId);

    /**
     * 设置当前用户的默认账套
     *
     * @param accountSetId 账套 Id
     * @param userId       用户 Id
     */
    void updateAccountSetDefaultStatus(Long accountSetId, Long userId);

    /**
     * 获取账套成员列表
     *
     * @param accountSetId 账套 Id
     * @param userId       当前用户 Id
     * @return 账套成员列表
     */
    List<FmsAccountUserDO> getAccountUserList(Long accountSetId, Long userId);

    /**
     * 更新账套成员列表
     *
     * @param updateReqVO 更新账套成员请求
     * @param userId      当前用户 Id
     */
    void updateAccountUserList(FmsAccountUserUpdateReqVO updateReqVO, Long userId);
}
