package com.frank.cloud.module.crm.service;

import com.frank.cloud.framework.common.pojo.PageParam;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.crm.entity.BusinessStatusDO;
import com.frank.cloud.module.crm.entity.BusinessStatusTypeDO;
import com.frank.cloud.module.crm.entity.vo.BusinessStatusSaveReqVO;

import javax.validation.Valid;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;

public interface BusinessStatusService {

    /**
     * 创建商机状态
     *
     * @param createReqVO 创建商机状态请求
     * @return 商机状态 Id
     */
    Long createBusinessStatus(@Valid BusinessStatusSaveReqVO createReqVO);

    /**
     * 更新商机状态
     *
     * @param updateReqVO 更新商机状态请求
     */
    void updateBusinessStatus(@Valid BusinessStatusSaveReqVO updateReqVO);

    /**
     * 删除商机状态
     *
     * @param id 商机状态 Id
     */
    void deleteBusinessStatusType(Long id);

    /**
     * 获取商机状态
     *
     * @param id 商机状态 Id
     * @return 商机状态
     */
    BusinessStatusTypeDO getBusinessStatusType(Long id);

    /**
     * 获取商机状态分页列表
     *
     * @param pageReqVO 商机状态分页请求
     * @return 商机状态分页列表
     */
    PageResult<BusinessStatusTypeDO> getBusinessStatusTypePage(@Valid PageParam pageReqVO);

    /**
     * 获取指定类型的商机状态列表
     *
     * @param typeId 商机状态组 Id
     * @return 商机状态列表
     */
    List<BusinessStatusDO> getBusinessStatusListByTypeId(Long typeId);

    /**
     * 校验商机状态组
     *
     * @param id 商机状态组 Id
     */
    void validateBusinessStatusType(Long id);

    /**
     * 校验商机状态
     *
     * @param statusTypeId 商机状态组 Id
     * @param statusId     商机状态 Id
     * @return 商机状态
     */
    BusinessStatusDO validateBusinessStatus(Long statusTypeId, Long statusId);

    /**
     * 获取商机状态
     *
     * @param id 商机状态 Id
     * @return 商机状态
     */
    BusinessStatusDO getBusinessStatus(Long id);

    /**
     * 获取商机状态组 Map
     *
     * @param ids 商机状态组 Ids
     * @return 商机状态组 Map
     */
    default Map<Long, BusinessStatusTypeDO> getBusinessStatusTypeMap(Collection<Long> ids) {
        return convertMap(getBusinessStatusTypeList(ids), BusinessStatusTypeDO::getId);
    }

    /**
     * 获取商机状态组列表
     *
     * @param ids 商机状态组 Ids
     * @return 商机状态组列表
     */
    List<BusinessStatusTypeDO> getBusinessStatusTypeList(Collection<Long> ids);

    /**
     * 获取商机状态组列表
     *
     * @return 商机状态组列表
     */
    List<BusinessStatusTypeDO> getBusinessStatusTypeList();

    /**
     * 获取商机状态 Map
     *
     * @param ids 商机状态 Ids
     * @return 商机状态 Map
     */
    default Map<Long, BusinessStatusDO> getBusinessStatusMap(Collection<Long> ids) {
        return convertMap(getBusinessStatusList(ids), BusinessStatusDO::getId);
    }

    /**
     * 获取商机状态列表
     *
     * @param ids 商机状态 Ids
     * @return 商机状态列表
     */
    List<BusinessStatusDO> getBusinessStatusList(Collection<Long> ids);
}
