package com.frank.cloud.module.system.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.system.entity.SystemDictDataDO;
import com.frank.cloud.module.system.entity.vo.SystemDictDataPageReqVO;
import com.frank.cloud.module.system.entity.vo.SystemDictDataSaveReqVO;
import org.springframework.lang.Nullable;

import java.util.List;

public interface SystemDictDataService {

    /**
     * 创建字典数据
     *
     * @param createReqVO 字典数据信息
     * @return 字典数据编号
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
     * @param pageReqVO 分页请求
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
     * 获取指定数据类型的字典数据列表
     *
     * @param dictType 字典类型
     * @return 字典数据列表
     */
    List<SystemDictDataDO> getDictDataListByDictType(String dictType);
}
