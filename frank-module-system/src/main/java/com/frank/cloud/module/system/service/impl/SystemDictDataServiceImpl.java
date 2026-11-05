package com.frank.cloud.module.system.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.collection.CollectionUtils;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.system.entity.SystemDictDataDO;
import com.frank.cloud.module.system.entity.SystemDictTypeDO;
import com.frank.cloud.module.system.entity.vo.SystemDictDataPageReqVO;
import com.frank.cloud.module.system.entity.vo.SystemDictDataSaveReqVO;
import com.frank.cloud.module.system.mapper.SystemDictDataMapper;
import com.frank.cloud.module.system.service.SystemDictDataService;
import com.frank.cloud.module.system.service.SystemDictTypeService;
import com.google.common.annotations.VisibleForTesting;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.DICT_DATA_NOT_ENABLE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.DICT_DATA_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.DICT_DATA_VALUE_DUPLICATE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.DICT_TYPE_NOT_ENABLE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.DICT_TYPE_NOT_EXISTS;

@Service
public class SystemDictDataServiceImpl implements SystemDictDataService {

    /**
     * 排序 dictType > sort
     */
    private static final Comparator<SystemDictDataDO> COMPARATOR_TYPE_AND_SORT = Comparator
            .comparing(SystemDictDataDO::getDictType).thenComparingInt(SystemDictDataDO::getSort);
    @Resource
    private SystemDictTypeService dictTypeService;

    @Resource
    private SystemDictDataMapper dictDataMapper;

    /**
     * 新增字典数据
     *
     * @param createReqVO 新增字典数据请求
     * @return 字典数据 Id
     */
    @Override
    public Long createDictData(SystemDictDataSaveReqVO createReqVO) {
        // 校验字典类型是否有效
        validateDictTypeExists(createReqVO.getDictType());
        // 校验字典数据的值是否唯一
        validateDictDataValueUnique(null, createReqVO.getDictType(), createReqVO.getValue());

        // 插入字典类型
        SystemDictDataDO dictData = BeanUtils.toBean(createReqVO, SystemDictDataDO.class);
        dictDataMapper.insert(dictData);
        return dictData.getId();
    }

    /**
     * 修改字典数据
     *
     * @param updateReqVO 修改字典数据请求
     */
    @Override
    public void updateDictData(SystemDictDataSaveReqVO updateReqVO) {
        // 校验自己存在
        validateDictDataExists(updateReqVO.getId());
        // 校验字典类型有效
        validateDictTypeExists(updateReqVO.getDictType());
        // 校验字典数据的值的唯一性
        validateDictDataValueUnique(updateReqVO.getId(), updateReqVO.getDictType(), updateReqVO.getValue());

        // 更新字典类型
        SystemDictDataDO updateObj = BeanUtils.toBean(updateReqVO, SystemDictDataDO.class);
        dictDataMapper.updateById(updateObj);
    }

    /**
     * 删除字典数据
     *
     * @param id 字典数据 Id
     */
    @Override
    public void deleteDictData(Long id) {
        // 校验是否存在
        validateDictDataExists(id);
        // 删除字典数据
        dictDataMapper.deleteById(id);
    }

    /**
     * 批量删除字典数据
     *
     * @param ids 字典数据 Ids
     */
    @Override
    public void deleteDictDataList(List<Long> ids) {
        dictDataMapper.deleteByIds(ids);
    }

    /**
     * 获取字典数据列表
     *
     * @param status   字典数据状态
     * @param dictType 字典数据类型
     * @return 字典数据列表
     */
    @Override
    public List<SystemDictDataDO> getDictDataList(Integer status, String dictType) {
        List<SystemDictDataDO> list = dictDataMapper.selectListByStatusAndDictType(status, dictType);
        list.sort(COMPARATOR_TYPE_AND_SORT);
        return list;
    }

    /**
     * 获取字典数据分页列表
     *
     * @param pageReqVO 字典数据分页请求
     * @return 字典数据分页列表
     */
    @Override
    public PageResult<SystemDictDataDO> getDictDataPage(SystemDictDataPageReqVO pageReqVO) {
        return dictDataMapper.selectPage(pageReqVO);
    }

    /**
     * 获取字典数据详情
     *
     * @param id 字典数据 Id
     * @return 字典数据详情
     */
    @Override
    public SystemDictDataDO getDictData(Long id) {
        return dictDataMapper.selectById(id);
    }

    /**
     * 获取指定字典类型的数据数量
     *
     * @param dictType 字典类型
     * @return 数据数量
     */
    @Override
    public long getDictDataCountByDictType(String dictType) {
        return dictDataMapper.selectCountByDictType(dictType);
    }

    /**
     * 校验字典数据是否有效。如下情况，视为无效：
     * 1. 字典数据不存在
     * 2. 字典数据被禁用
     *
     * @param dictType 字典类型
     * @param values   字典数据值的数组
     */
    @Override
    public void validateDictDataList(String dictType, Collection<String> values) {
        if (CollUtil.isEmpty(values)) {
            return;
        }
        Map<String, SystemDictDataDO> dictDataMap = CollectionUtils.convertMap(
                dictDataMapper.selectByDictTypeAndValues(dictType, values), SystemDictDataDO::getValue);
        // 校验
        values.forEach(value -> {
            SystemDictDataDO dictData = dictDataMap.get(value);
            if (dictData == null) {
                throw exception(DICT_DATA_NOT_EXISTS);
            }
            if (!CommonStatusEnum.ENABLE.getStatus().equals(dictData.getStatus())) {
                throw exception(DICT_DATA_NOT_ENABLE, dictData.getLabel());
            }
        });
    }

    /**
     * 获取指定的字典数据
     *
     * @param dictType 字典类型
     * @param value    字典数据值
     * @return 字典数据
     */
    @Override
    public SystemDictDataDO getDictData(String dictType, String value) {
        return dictDataMapper.selectByDictTypeAndValue(dictType, value);
    }

    /**
     * 解析获取指定的字典数据，从缓存中
     *
     * @param dictType 字典类型
     * @param label    字典数据标签
     * @return 字典数据
     */
    @Override
    public SystemDictDataDO parseDictData(String dictType, String label) {
        return dictDataMapper.selectByDictTypeAndLabel(dictType, label);
    }

    /**
     * 获取指定数据类型的字典数据列表
     *
     * @param dictType 字典类型
     * @return 字典数据列表
     */
    @Override
    public List<SystemDictDataDO> getDictDataListByDictType(String dictType) {
        List<SystemDictDataDO> list = dictDataMapper.selectList(SystemDictDataDO::getDictType, dictType);
        list.sort(Comparator.comparing(SystemDictDataDO::getSort));
        return list;
    }

    /**
     * 校验字典类型是否有效
     *
     * @param type 字典类型
     */
    @VisibleForTesting
    public void validateDictTypeExists(String type) {
        SystemDictTypeDO dictType = dictTypeService.getDictType(type);
        if (dictType == null) {
            throw exception(DICT_TYPE_NOT_EXISTS);
        }
        if (!CommonStatusEnum.ENABLE.getStatus().equals(dictType.getStatus())) {
            throw exception(DICT_TYPE_NOT_ENABLE);
        }
    }

    /**
     * 校验字典数据的值是否唯一
     *
     * @param id       字典数据 Id
     * @param dictType 字典数据类型
     * @param value    字典数据的值
     */
    @VisibleForTesting
    public void validateDictDataValueUnique(Long id, String dictType, String value) {
        SystemDictDataDO dictData = dictDataMapper.selectByDictTypeAndValue(dictType, value);
        if (dictData == null) {
            return;
        }
        // 如果 id 为空，说明不用比较是否为相同 id 的字典数据
        if (id == null) {
            throw exception(DICT_DATA_VALUE_DUPLICATE);
        }
        if (!dictData.getId().equals(id)) {
            throw exception(DICT_DATA_VALUE_DUPLICATE);
        }
    }

    /**
     * 校验字典数据是否存在
     *
     * @param id 字典数据 Id
     */
    @VisibleForTesting
    public void validateDictDataExists(Long id) {
        if (id == null) {
            return;
        }
        SystemDictDataDO dictData = dictDataMapper.selectById(id);
        if (dictData == null) {
            throw exception(DICT_DATA_NOT_EXISTS);
        }
    }
}
