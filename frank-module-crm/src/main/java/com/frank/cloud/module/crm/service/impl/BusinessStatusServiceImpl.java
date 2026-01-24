package com.frank.cloud.module.crm.service.impl;

import com.frank.cloud.module.crm.entity.BusinessStatusDO;
import com.frank.cloud.module.crm.mapper.BusinessStatusMapper;
import com.frank.cloud.module.crm.mapper.BusinessStatusTypeMapper;
import com.frank.cloud.module.crm.service.BusinessService;
import com.frank.cloud.module.crm.service.BusinessStatusService;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Comparator;
import java.util.List;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.BUSINESS_STATUS_NOT_EXISTS;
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
