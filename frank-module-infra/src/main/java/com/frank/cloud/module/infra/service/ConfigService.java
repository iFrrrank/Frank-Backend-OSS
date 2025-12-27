package com.frank.cloud.module.infra.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.infra.entity.ConfigDO;
import com.frank.cloud.module.infra.entity.vo.ConfigPageReqVO;
import com.frank.cloud.module.infra.entity.vo.ConfigSaveReqVO;

import javax.validation.Valid;
import java.util.List;

public interface ConfigService {

    /**
     * 创建参数配置
     *
     * @param createReqVO 创建参数配置请求
     * @return 参数配置 Id
     */
    Long createConfig(@Valid ConfigSaveReqVO createReqVO);

    /**
     * 修改参数配置
     *
     * @param updateReqVO 修改参数配置请求
     */
    void updateConfig(@Valid ConfigSaveReqVO updateReqVO);

    /**
     * 删除参数配置
     *
     * @param id 参数配置 Id
     */
    void deleteConfig(Long id);

    /**
     * 批量删除参数配置
     *
     * @param ids 配置编号列表
     */
    void deleteConfigList(List<Long> ids);

    /**
     * 获取参数配置
     *
     * @param id 参数配置 Id
     * @return 参数配置
     */
    ConfigDO getConfig(Long id);

    /**
     * 根据参数键名查询参数值
     *
     * @param key 参数名
     * @return 参数值
     */
    ConfigDO getConfigByKey(String key);

    /**
     * 获取参数配置分页列表
     *
     * @param pageReqVO 参数配置分页请求
     * @return 参数配置分页列表
     */
    PageResult<ConfigDO> getConfigPage(@Valid ConfigPageReqVO pageReqVO);
}
