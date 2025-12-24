package com.frank.cloud.module.system.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.system.entity.DictDataDO;
import com.frank.cloud.module.system.entity.vo.DictDataPageReqVO;
import com.frank.cloud.module.system.entity.vo.DictDataSaveReqVO;
import org.springframework.lang.Nullable;

import java.util.List;

public interface DictDataService {

    /**
     * 创建字典数据
     *
     * @param createReqVO 字典数据信息
     * @return 字典数据编号
     */
    Long createDictData(DictDataSaveReqVO createReqVO);

    /**
     * 修改字典数据
     *
     * @param updateReqVO 修改字典数据请求
     */
    void updateDictData(DictDataSaveReqVO updateReqVO);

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
    List<DictDataDO> getDictDataList(@Nullable Integer status, @Nullable String dictType);

    /**
     * 获取字典数据分页列表
     *
     * @param pageReqVO 分页请求
     * @return 字典数据分页列表
     */
    PageResult<DictDataDO> getDictDataPage(DictDataPageReqVO pageReqVO);

    /**
     * 获取字典数据详情
     *
     * @param id 字典数据 Id
     * @return 字典数据详情
     */
    DictDataDO getDictData(Long id);

    /**
     * 获取指定字典类型的数据数量
     *
     * @param dictType 字典类型
     * @return 数据数量
     */
    long getDictDataCountByDictType(String dictType);
}
