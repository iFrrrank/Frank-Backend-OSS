package com.frank.cloud.module.infra.service;

import com.frank.cloud.module.infra.entity.DataSourceConfigDO;
import com.frank.cloud.module.infra.entity.vo.DataSourceConfigSaveReqVO;

import javax.validation.Valid;
import java.util.List;

public interface DataSourceConfigService {

    /**
     * 创建数据源配置
     *
     * @param createReqVO 创建数据源配置请求
     * @return 数据源配置 Id
     */
    Long createDataSourceConfig(@Valid DataSourceConfigSaveReqVO createReqVO);

    /**
     * 更新数据源配置
     *
     * @param updateReqVO 更新数据源配置请求
     */
    void updateDataSourceConfig(@Valid DataSourceConfigSaveReqVO updateReqVO);

    /**
     * 删除数据源配置
     *
     * @param id 数据源配置 Id
     */
    void deleteDataSourceConfig(Long id);

    /**
     * 批量删除数据源配置
     *
     * @param ids 数据源配置 Id 列表
     */
    void deleteDataSourceConfigList(List<Long> ids);

    /**
     * 获取数据源配置
     *
     * @param id 数据源配置 Id
     * @return 数据源配置
     */
    DataSourceConfigDO getDataSourceConfig(Long id);

    /**
     * 获取数据源配置列表
     *
     * @return 数据源配置列表
     */
    List<DataSourceConfigDO> getDataSourceConfigList();
}
