package com.frank.cloud.module.system.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.system.entity.SystemDictDataDO;
import com.frank.cloud.module.system.entity.vo.SystemDictDataPageReqVO;
import com.frank.cloud.module.system.entity.vo.SystemDictDataSaveReqVO;
import org.springframework.lang.Nullable;

import java.util.Collection;
import java.util.List;

public interface SystemDictDataService {

    /**
     * 新增字典数据
     *
     * @param createReqVO 新增字典数据请求
     * @return 字典数据 Id
     */
    Long createDictData(SystemDictDataSaveReqVO createReqVO);

    /**
     * 修改字典数据
     *
     * @param updateReqVO 修改字典数据请求
     */
    void updateDictData(SystemDictDataSaveReqVO updateReqVO);

    /**
     * 删除字典数据
     *
     * @param id 字典数据 Id
     */
    void deleteDictData(Long id);

    /**
     * 批量删除字典数据
     *
     * @param ids 字典数据 Ids
     */
    void deleteDictDataList(List<Long> ids);

    /**
     * 获取字典数据列表
     *
     * @param status   字典数据状态
     * @param dictType 字典数据类型
     * @return 字典数据列表
     */
    List<SystemDictDataDO> getDictDataList(@Nullable Integer status, @Nullable String dictType);

    /**
     * 获取字典数据分页列表
     *
     * @param pageReqVO 字典数据分页请求
     * @return 字典数据分页列表
     */
    PageResult<SystemDictDataDO> getDictDataPage(SystemDictDataPageReqVO pageReqVO);

    /**
     * 获取字典数据详情
     *
     * @param id 字典数据 Id
     * @return 字典数据详情
     */
    SystemDictDataDO getDictData(Long id);

    /**
     * 获取指定字典类型的数据数量
     *
     * @param dictType 字典类型
     * @return 数据数量
     */
    long getDictDataCountByDictType(String dictType);

    /**
     * 校验字典数据是否有效。如下情况，视为无效：
     * 1. 字典数据不存在
     * 2. 字典数据被禁用
     *
     * @param dictType 字典类型
     * @param values   字典数据值的数组
     */
    void validateDictDataList(String dictType, Collection<String> values);

    /**
     * 获取指定的字典数据
     *
     * @param dictType 字典类型
     * @param value    字典数据值
     * @return 字典数据
     */
    SystemDictDataDO getDictData(String dictType, String value);

    /**
     * 解析获取指定的字典数据，从缓存中
     *
     * @param dictType 字典类型
     * @param label    字典数据标签
     * @return 字典数据
     */
    SystemDictDataDO parseDictData(String dictType, String label);

    /**
     * 获取指定数据类型的字典数据列表
     *
     * @param dictType 字典类型
     * @return 字典数据列表
     */
    List<SystemDictDataDO> getDictDataListByDictType(String dictType);
}
