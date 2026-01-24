package com.frank.cloud.module.crm.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.crm.entity.BusinessStatusDO;
import com.frank.cloud.module.crm.entity.BusinessStatusTypeDO;
import com.frank.cloud.module.crm.entity.vo.BusinessStatusSaveReqVO;
import com.frank.cloud.module.crm.mapper.BusinessStatusMapper;
import com.frank.cloud.module.crm.mapper.BusinessStatusTypeMapper;
import com.frank.cloud.module.crm.service.BusinessService;
import com.frank.cloud.module.crm.service.BusinessStatusService;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.BUSINESS_STATUS_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.BUSINESS_STATUS_TYPE_NAME_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.BUSINESS_STATUS_TYPE_NOT_EXISTS;

@Service
public class BusinessStatusServiceImpl implements BusinessStatusService {

    @Resource
    private BusinessStatusTypeMapper businessStatusTypeMapper;

    @Resource
    private BusinessStatusMapper businessStatusMapper;

    @Resource
    @Lazy
    private BusinessService businessService;

    /**
     * 创建商机状态
     *
     * @param createReqVO 创建商机状态请求
     * @return 商机状态 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createBusinessStatus(BusinessStatusSaveReqVO createReqVO) {
        // 1.1 校验商机状态类型名称是否唯一
        validateBusinessStatusTypeNameUnique(createReqVO.getName(), null);
        // 1.2 设置状态的排序
        int sort = 0;
        for (BusinessStatusSaveReqVO.Status status : createReqVO.getStatuses()) {
            status.setSort(sort++);
        }

        // 2.1 插入类型
        BusinessStatusTypeDO statusType = BeanUtils.toBean(createReqVO, BusinessStatusTypeDO.class);
        businessStatusTypeMapper.insert(statusType);
        // 2.2 插入状态
        List<BusinessStatusDO> statuses = BeanUtils.toBean(createReqVO.getStatuses(), BusinessStatusDO.class, status -> status.setTypeId(statusType.getId()));
        businessStatusMapper.insertBatch(statuses);
        return statusType.getId();
    }

    /**
     * 获取指定类型的商机状态列表
     *
     * @param typeId 商机状态组 Id
     * @return 商机状态列表
     */
    @Override
    public List<BusinessStatusDO> getBusinessStatusListByTypeId(Long typeId) {
        List<BusinessStatusDO> list = businessStatusMapper.selectListByTypeId(typeId);
        list.sort(Comparator.comparingInt(BusinessStatusDO::getSort));
        return list;
    }

    /**
     * 校验商机状态组
     *
     * @param id 商机状态组 Id
     */
    @Override
    public void validateBusinessStatusType(Long id) {
        validateBusinessStatusTypeExists(id);
    }

    /**
     * 校验商机状态
     *
     * @param statusTypeId 商机状态组 Id
     * @param statusId     商机状态 Id
     * @return 商机状态
     */
    @Override
    public BusinessStatusDO validateBusinessStatus(Long statusTypeId, Long statusId) {
        BusinessStatusDO status = businessStatusMapper.selectByTypeIdAndId(statusTypeId, statusId);
        if (status == null) {
            throw exception(BUSINESS_STATUS_NOT_EXISTS);
        }
        return status;
    }

    /**
     * 获取商机状态
     *
     * @param id 商机状态 Id
     * @return 商机状态
     */
    @Override
    public BusinessStatusDO getBusinessStatus(Long id) {
        return businessStatusMapper.selectById(id);
    }

    /**
     * 获取商机状态组列表
     *
     * @param ids 商机状态组 Ids
     * @return 商机状态组列表
     */
    @Override
    public List<BusinessStatusTypeDO> getBusinessStatusTypeList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return Collections.emptyList();
        }
        return businessStatusTypeMapper.selectByIds(ids);
    }

    /**
     * 获取商机状态列表
     *
     * @param ids 商机状态 Ids
     * @return 商机状态列表
     */
    @Override
    public List<BusinessStatusDO> getBusinessStatusList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return Collections.emptyList();
        }
        return businessStatusMapper.selectByIds(ids);
    }

    /**
     * 校验商机状态类型名称是否唯一
     *
     * @param name 商机状态类型名称
     * @param id   商机状态 Id
     */
    private void validateBusinessStatusTypeNameUnique(String name, Long id) {
        BusinessStatusTypeDO statusType = businessStatusTypeMapper.selectByName(name);
        if (statusType == null
                || statusType.getId().equals(id)) {
            return;
        }
        throw exception(BUSINESS_STATUS_TYPE_NAME_EXISTS);
    }

    /**
     * 校验商机状态组是否存在
     *
     * @param id 商机状态组 Id
     */
    private void validateBusinessStatusTypeExists(Long id) {
        if (businessStatusTypeMapper.selectById(id) == null) {
            throw exception(BUSINESS_STATUS_TYPE_NOT_EXISTS);
        }
    }
}
