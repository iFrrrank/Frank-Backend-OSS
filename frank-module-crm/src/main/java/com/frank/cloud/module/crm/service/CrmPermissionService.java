package com.frank.cloud.module.crm.service;

import com.frank.cloud.module.crm.entity.CrmPermissionDO;
import com.frank.cloud.module.crm.entity.bo.CrmPermissionCreateReqBO;
import com.frank.cloud.module.crm.entity.bo.CrmPermissionTransferReqBO;
import com.frank.cloud.module.crm.entity.vo.CrmPermissionSaveReqVO;
import com.frank.cloud.module.crm.entity.vo.CrmPermissionUpdateReqVO;
import com.frank.cloud.module.enums.CrmBizTypeEnum;
import com.frank.cloud.module.enums.CrmPermissionLevelEnum;

import javax.validation.Valid;
import java.util.Collection;
import java.util.List;

public interface CrmPermissionService {

    /**
     * 创建数据权限
     *
     * @param createReqBO 创建数据权限请求
     * @return 数据权限 Id
     */
    Long createPermission(@Valid CrmPermissionCreateReqBO createReqBO);

    /**
     * 创建数据权限
     *
     * @param reqVO  创建数据权限请求
     * @param userId 用户 Id
     */
    void createPermission(CrmPermissionSaveReqVO reqVO, Long userId);

    /**
     * 批量创建数据权限
     *
     * @param createReqBOs 创建数据权限请求
     */
    void createPermissionBatch(@Valid List<CrmPermissionCreateReqBO> createReqBOs);

    /**
     * 更新数据权限
     *
     * @param updateReqVO 更新数据权限请求
     */
    void updatePermission(@Valid CrmPermissionUpdateReqVO updateReqVO);

    /**
     * 删除数据权限
     *
     * @param bizType 数据类型，关联 {@link CrmBizTypeEnum}
     * @param bizId   数据 Id，关联 {@link CrmBizTypeEnum} 对应模块 DO#getId()
     */
    void deletePermission(Integer bizType, Long bizId);

    /**
     * 删除数据权限
     *
     * @param bizType 数据类型，关联 {@link CrmBizTypeEnum}
     * @param bizId   数据 Id，关联 {@link CrmBizTypeEnum} 对应模块 DO#getId()
     * @param level   数据权限级别，关联 {@link CrmPermissionLevelEnum}
     */
    void deletePermission(Integer bizType, Long bizId, Integer level);

    /**
     * 批量删除数据权限
     *
     * @param ids    数据权限 Ids
     * @param userId 用户 Id
     */
    void deletePermissionBatch(Collection<Long> ids, Long userId);

    /**
     * 删除自己的数据权限
     *
     * @param id     数据权限 Id
     * @param userId 用户 Id
     */
    void deleteSelfPermission(Long id, Long userId);

    /**
     * 通过数据类型获取数据权限列表
     *
     * @param bizType 数据类型，关联 {@link CrmBizTypeEnum}
     * @param bizId   数据 Id，关联 {@link CrmBizTypeEnum} 对应模块 DO#getId()
     * @return Crm 数据权限列表
     */
    List<CrmPermissionDO> getPermissionListByBiz(Integer bizType, Long bizId);

    /**
     * 通过数据类型获取数据权限列表
     *
     * @param bizType 数据类型，关联 {@link CrmBizTypeEnum}
     * @param bizIds  数据 Id，关联 {@link CrmBizTypeEnum} 对应模块 DO#getId()
     * @return Crm 数据权限列表
     */
    List<CrmPermissionDO> getPermissionListByBiz(Integer bizType, Collection<Long> bizIds);

    /**
     * 数据权限转移
     *
     * @param permissionTransferReqBO 数据权限转移请求
     */
    void transferPermission(CrmPermissionTransferReqBO permissionTransferReqBO);

    /**
     * 校验是否有指定数据的操作权限
     *
     * @param bizType 数据类型，关联 {@link CrmBizTypeEnum}
     * @param bizId   数据 Id，关联 {@link CrmBizTypeEnum} 对应模块 DO#getId()
     * @param userId  用户 Id
     * @param level   权限级别
     * @return 是否有权限
     */
    boolean hasPermission(Integer bizType, Long bizId, Long userId, CrmPermissionLevelEnum level);
}
