package com.frank.cloud.module.crm.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.frank.cloud.framework.common.pojo.PageParam;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.crm.entity.CrmBusinessStatusDO;
import com.frank.cloud.module.crm.entity.CrmBusinessStatusTypeDO;
import com.frank.cloud.module.crm.entity.vo.CrmBusinessStatusSaveReqVO;
import com.frank.cloud.module.crm.mapper.CrmBusinessStatusMapper;
import com.frank.cloud.module.crm.mapper.CrmBusinessStatusTypeMapper;
import com.frank.cloud.module.crm.service.CrmBusinessService;
import com.frank.cloud.module.crm.service.CrmBusinessStatusService;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSet;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.diffList;
import static com.frank.cloud.module.constants.ErrorCodeConstants.BUSINESS_STATUS_DELETE_FAIL_USED;
import static com.frank.cloud.module.constants.ErrorCodeConstants.BUSINESS_STATUS_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.BUSINESS_STATUS_TYPE_NAME_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.BUSINESS_STATUS_TYPE_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.BUSINESS_STATUS_UPDATE_FAIL_USED;

@Service
public class CrmBusinessStatusServiceImpl implements CrmBusinessStatusService {

    @Resource
    private CrmBusinessStatusTypeMapper businessStatusTypeMapper;

    @Resource
    private CrmBusinessStatusMapper businessStatusMapper;

    @Resource
    @Lazy
    private CrmBusinessService businessService;

    /**
     * 创建商机状态
     *
     * @param createReqVO 创建商机状态请求
     * @return 商机状态 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createBusinessStatus(CrmBusinessStatusSaveReqVO createReqVO) {
        // 1.1 校验商机状态类型名称是否唯一
        validateBusinessStatusTypeNameUnique(createReqVO.getName(), null);
        // 1.2 设置状态的排序
        int sort = 0;
        for (CrmBusinessStatusSaveReqVO.Status status : createReqVO.getStatuses()) {
            status.setSort(sort++);
        }

        // 2.1 插入类型
        CrmBusinessStatusTypeDO statusType = BeanUtils.toBean(createReqVO, CrmBusinessStatusTypeDO.class);
        businessStatusTypeMapper.insert(statusType);
        // 2.2 插入状态
        List<CrmBusinessStatusDO> statuses = BeanUtils.toBean(createReqVO.getStatuses(), CrmBusinessStatusDO.class, status -> status.setTypeId(statusType.getId()));
        businessStatusMapper.insertBatch(statuses);
        return statusType.getId();
    }

    /**
     * 更新商机状态
     *
     * @param updateReqVO 更新商机状态请求
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateBusinessStatus(CrmBusinessStatusSaveReqVO updateReqVO) {
        // 1.1 校验商机状态组是否存在
        validateBusinessStatusTypeExists(updateReqVO.getId());
        // 1.2 校验商机状态类型名称是否唯一
        validateBusinessStatusTypeNameUnique(updateReqVO.getName(), updateReqVO.getId());
        // 1.3 设置状态的排序
        int sort = 0;
        for (CrmBusinessStatusSaveReqVO.Status status : updateReqVO.getStatuses()) {
            status.setSort(sort++);
        }
        // 1.4 已经使用，无法更新
        if (businessService.getBusinessCountByStatusTypeId(updateReqVO.getId()) > 0) {
            throw exception(BUSINESS_STATUS_UPDATE_FAIL_USED);
        }

        // 2.1 更新类型
        CrmBusinessStatusTypeDO updateObj = BeanUtils.toBean(updateReqVO, CrmBusinessStatusTypeDO.class);
        businessStatusTypeMapper.updateById(updateObj);
        // 2.2 更新状态
        updateBusinessStatus(updateReqVO.getId(), BeanUtils.toBean(updateReqVO.getStatuses(), CrmBusinessStatusDO.class));
    }

    /**
     * 更新商机状态
     *
     * @param id      商机 Id
     * @param newList 商机状态列表
     */
    private void updateBusinessStatus(Long id, List<CrmBusinessStatusDO> newList) {
        List<CrmBusinessStatusDO> oldList = businessStatusMapper.selectListByTypeId(id);
        // id 不同，就认为是不同的记录
        List<List<CrmBusinessStatusDO>> diffList = diffList(oldList, newList, (oldVal, newVal) -> oldVal.getId().equals(newVal.getId()));
        if (CollUtil.isNotEmpty(diffList.get(0))) {
            diffList.get(0).forEach(o -> o.setTypeId(id));
            businessStatusMapper.insertBatch(diffList.get(0));
        }
        if (CollUtil.isNotEmpty(diffList.get(1))) {
            businessStatusMapper.updateBatch(diffList.get(1));
        }
        if (CollUtil.isNotEmpty(diffList.get(2))) {
            businessStatusMapper.deleteByIds(convertSet(diffList.get(2), CrmBusinessStatusDO::getId));
        }
    }

    /**
     * 删除商机状态
     *
     * @param id 商机状态 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteBusinessStatusType(Long id) {
        // 1.1 校验商机状态组是否存在
        validateBusinessStatusTypeExists(id);
        // 1.2 已经使用，无法更新
        if (businessService.getBusinessCountByStatusTypeId(id) > 0) {
            throw exception(BUSINESS_STATUS_DELETE_FAIL_USED);
        }

        // 2.1 删除类型
        businessStatusTypeMapper.deleteById(id);
        // 2.2 删除状态
        businessStatusMapper.deleteByTypeId(id);
    }

    /**
     * 获取商机状态
     *
     * @param id 商机状态 Id
     * @return 商机状态
     */
    @Override
    public CrmBusinessStatusTypeDO getBusinessStatusType(Long id) {
        return businessStatusTypeMapper.selectById(id);
    }

    /**
     * 获取商机状态分页列表
     *
     * @param pageReqVO 商机状态分页请求
     * @return 商机状态分页列表
     */
    @Override
    public PageResult<CrmBusinessStatusTypeDO> getBusinessStatusTypePage(PageParam pageReqVO) {
        return businessStatusTypeMapper.selectPage(pageReqVO);
    }

    /**
     * 获取指定类型的商机状态列表
     *
     * @param typeId 商机状态组 Id
     * @return 商机状态列表
     */
    @Override
    public List<CrmBusinessStatusDO> getBusinessStatusListByTypeId(Long typeId) {
        List<CrmBusinessStatusDO> list = businessStatusMapper.selectListByTypeId(typeId);
        list.sort(Comparator.comparingInt(CrmBusinessStatusDO::getSort));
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
    public CrmBusinessStatusDO validateBusinessStatus(Long statusTypeId, Long statusId) {
        CrmBusinessStatusDO status = businessStatusMapper.selectByTypeIdAndId(statusTypeId, statusId);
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
    public CrmBusinessStatusDO getBusinessStatus(Long id) {
        return businessStatusMapper.selectById(id);
    }

    /**
     * 获取商机状态组列表
     *
     * @param ids 商机状态组 Ids
     * @return 商机状态组列表
     */
    @Override
    public List<CrmBusinessStatusTypeDO> getBusinessStatusTypeList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return Collections.emptyList();
        }
        return businessStatusTypeMapper.selectByIds(ids);
    }

    /**
     * 获取商机状态组列表
     *
     * @return 商机状态组列表
     */
    @Override
    public List<CrmBusinessStatusTypeDO> getBusinessStatusTypeList() {
        return businessStatusTypeMapper.selectList();
    }

    /**
     * 获取商机状态列表
     *
     * @param ids 商机状态 Ids
     * @return 商机状态列表
     */
    @Override
    public List<CrmBusinessStatusDO> getBusinessStatusList(Collection<Long> ids) {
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
        CrmBusinessStatusTypeDO statusType = businessStatusTypeMapper.selectByName(name);
        if (statusType == null || statusType.getId().equals(id)) {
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
