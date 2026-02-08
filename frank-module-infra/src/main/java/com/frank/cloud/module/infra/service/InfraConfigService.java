package com.frank.cloud.module.infra.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.infra.entity.InfraConfigDO;
import com.frank.cloud.module.infra.entity.vo.InfraConfigPageReqVO;
import com.frank.cloud.module.infra.entity.vo.InfraConfigSaveReqVO;

import javax.validation.Valid;
import java.util.List;

public interface InfraConfigService {

    /**
     * 创建参数配置
     *
     * @param createReqVO 创建参数配置请求
     * @return 参数配置 Id
     */
    Long createConfig(@Valid InfraConfigSaveReqVO createReqVO);

    /**
     * 修改参数配置
     *
     * @param updateReqVO 修改参数配置请求
     */
    void updateConfig(@Valid InfraConfigSaveReqVO updateReqVO);

    /**
     * 删除参数配置
     *
     * @param id 参数配置 Id
     */
    void deleteConfig(Long id);

    /**
     * 批量删除参数配置
     *
     * @param ids 参数配置 Ids
     */
    void deleteConfigList(List<Long> ids);

    /**
     * 获取参数配置
     *
     * @param id 参数配置 Id
     * @return 参数配置
     */
    InfraConfigDO getConfig(Long id);

    /**
     * 根据参数键名查询参数值
     *
     * @param key 参数名
     * @return 参数值
     */
    InfraConfigDO getConfigByKey(String key);

    /**
     * 获取参数配置分页列表
     *
     * @param pageReqVO 参数配置分页请求
     * @return 参数配置分页列表
     */
    PageResult<InfraConfigDO> getConfigPage(@Valid InfraConfigPageReqVO pageReqVO);
}
