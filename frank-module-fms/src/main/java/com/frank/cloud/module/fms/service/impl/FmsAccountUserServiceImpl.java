package com.frank.cloud.module.fms.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjUtil;
import com.frank.cloud.module.api.AdminUserApi;
import com.frank.cloud.module.enums.FmsAccountUserLevelEnum;
import com.frank.cloud.module.fms.entity.FmsAccountSetDO;
import com.frank.cloud.module.fms.entity.FmsAccountUserDO;
import com.frank.cloud.module.fms.entity.vo.FmsAccountUserUpdateReqVO;
import com.frank.cloud.module.fms.mapper.FmsAccountUserMapper;
import com.frank.cloud.module.fms.service.FmsAccountSetService;
import com.frank.cloud.module.fms.service.FmsAccountUserService;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.starter.annotation.LogRecord;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSet;
import static com.frank.cloud.module.constants.LogRecordConstants.FMS_ACCOUNT_SET_MEMBER_UPDATE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.FMS_ACCOUNT_SET_MEMBER_UPDATE_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.FMS_ACCOUNT_SET_TYPE;

@Service
@Validated
public class FmsAccountUserServiceImpl implements FmsAccountUserService {

    @Resource
    private FmsAccountUserMapper accountUserMapper;

    @Resource
    @Lazy // 延迟加载，避免与账套 Service 循环依赖
    private FmsAccountSetService accountSetService;

    @Resource
    private AdminUserApi adminUserApi;

    /**
     * 创建账套主管关系
     *
     * @param accountSetId 账套 Id
     * @param userId       用户 Id
     */
    @Override
    public void createAccountOwner(Long accountSetId, Long userId) {
        boolean defaultStatus = accountUserMapper.selectCountByUserId(userId) == 0;
        FmsAccountUserDO accountUser = new FmsAccountUserDO().setAccountSetId(accountSetId).setUserId(userId)
                .setDefaultStatus(defaultStatus).setFounder(true).setLevel(FmsAccountUserLevelEnum.OWNER.getLevel());
        accountUserMapper.insert(accountUser);
    }

    /**
     * 获取当前用户的账套关系列表
     *
     * @param userId 用户 Id
     * @return 账套关系列表
     */
    @Override
    public List<FmsAccountUserDO> getAccountUserList(Long userId) {
        return accountUserMapper.selectListByUserId(userId);
    }

    /**
     * 获取账套用户关系
     *
     * @param accountSetId 账套 Id
     * @param userId       用户 Id
     * @return 账套用户关系
     */
    @Override
    public FmsAccountUserDO getAccountUser(Long accountSetId, Long userId) {
        return accountUserMapper.selectByAccountSetIdAndUserId(accountSetId, userId);
    }

    /**
     * 设置当前用户的默认账套
     *
     * @param accountSetId 账套 Id
     * @param userId       用户 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateAccountSetDefaultStatus(Long accountSetId, Long userId) {
        // 1. 校验用户属于目标账套
        accountSetService.validateAccountSetReadPermission(accountSetId, userId);

        // 2. 清除用户原默认账套，再设置目标账套
        accountUserMapper.updateDefaultStatusByUserId(userId);
        accountUserMapper.updateDefaultStatusByAccountSetIdAndUserId(accountSetId, userId);
    }

    /**
     * 获取账套成员列表
     *
     * @param accountSetId 账套 Id
     * @param userId       当前用户 Id
     * @return 账套成员列表
     */
    @Override
    public List<FmsAccountUserDO> getAccountUserList(Long accountSetId, Long userId) {
        // 1. 校验账套读权限
        accountSetService.validateAccountSetReadPermission(accountSetId, userId);

        // 2. 查询账套成员
        return accountUserMapper.selectListByAccountSetId(accountSetId);
    }

    /**
     * 更新账套成员列表
     *
     * @param updateReqVO 更新账套成员请求
     * @param userId      当前用户 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = FMS_ACCOUNT_SET_TYPE, subType = FMS_ACCOUNT_SET_MEMBER_UPDATE_SUB_TYPE, bizNo = "{{#updateReqVO.accountSetId}}", success = FMS_ACCOUNT_SET_MEMBER_UPDATE_SUCCESS)
    public void updateAccountUserList(FmsAccountUserUpdateReqVO updateReqVO, Long userId) {
        // 1.1 校验账套主管权限
        FmsAccountSetDO accountSet = accountSetService.validateAccountSetOwnerPermission(updateReqVO.getAccountSetId(), userId);
        // 1.2 查询现有成员并校验授权成员
        List<FmsAccountUserDO> accountUsers = accountUserMapper.selectListByAccountSetId(accountSet.getId());
        Set<Long> founderUserIds = convertSet(accountUsers, FmsAccountUserDO::getUserId, accountUser -> Boolean.TRUE.equals(accountUser.getFounder()));
        Map<Long, Integer> memberLevelMap = convertMap(updateReqVO.getMembers(), FmsAccountUserUpdateReqVO.Member::getUserId, FmsAccountUserUpdateReqVO.Member::getLevel);
        Set<Long> memberUserIds = new HashSet<>(memberLevelMap.keySet());
        memberUserIds.removeAll(founderUserIds);
        adminUserApi.validateUserList(memberUserIds).checkError();

        // 2.1 移出取消授权的成员
        Set<Long> currentMemberUserIds = convertSet(accountUsers, FmsAccountUserDO::getUserId, accountUser -> Boolean.FALSE.equals(accountUser.getFounder()));
        Set<Long> deleteUserIds = new HashSet<>(currentMemberUserIds);
        deleteUserIds.removeAll(memberUserIds);
        if (CollUtil.isNotEmpty(deleteUserIds)) {
            accountUserMapper.deleteByAccountSetIdAndUserIds(accountSet.getId(), deleteUserIds);
        }

        // 2.2 更新已有成员的权限级别
        List<FmsAccountUserDO> updateAccountUsers = convertList(accountUsers, accountUser -> new FmsAccountUserDO().setId(accountUser.getId())
                .setLevel(memberLevelMap.get(accountUser.getUserId())), accountUser -> Boolean.FALSE.equals(accountUser.getFounder())
                && memberLevelMap.containsKey(accountUser.getUserId()) && ObjUtil.notEqual(accountUser.getLevel(), memberLevelMap.get(accountUser.getUserId())));
        if (CollUtil.isNotEmpty(updateAccountUsers)) {
            accountUserMapper.updateBatch(updateAccountUsers);
        }

        // 2.3 加入新增授权的成员
        Set<Long> createUserIds = new HashSet<>(memberUserIds);
        createUserIds.removeAll(currentMemberUserIds);
        if (CollUtil.isNotEmpty(createUserIds)) {
            accountUserMapper.insertBatch(convertList(createUserIds, memberUserId -> new FmsAccountUserDO().setAccountSetId(accountSet.getId())
                    .setUserId(memberUserId).setDefaultStatus(false).setFounder(false).setLevel(memberLevelMap.get(memberUserId))));
        }

        // 4. 记录操作日志上下文
        LogRecordContext.putVariable("accountSet", accountSet);
    }
}
