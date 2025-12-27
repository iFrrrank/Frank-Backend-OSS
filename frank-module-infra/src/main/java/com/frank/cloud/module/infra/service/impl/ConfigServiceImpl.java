package com.frank.cloud.module.infra.service.impl;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.enums.ConfigTypeEnum;
import com.frank.cloud.module.infra.entity.ConfigDO;
import com.frank.cloud.module.infra.entity.convert.ConfigConvert;
import com.frank.cloud.module.infra.entity.vo.ConfigPageReqVO;
import com.frank.cloud.module.infra.entity.vo.ConfigSaveReqVO;
import com.frank.cloud.module.infra.mapper.ConfigMapper;
import com.frank.cloud.module.infra.service.ConfigService;
import com.google.common.annotations.VisibleForTesting;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CONFIG_CAN_NOT_DELETE_SYSTEM_TYPE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CONFIG_KEY_DUPLICATE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CONFIG_NOT_EXISTS;

@Service
public class ConfigServiceImpl implements ConfigService {

    @Resource
    private ConfigMapper configMapper;

    /**
     * 创建参数配置
     *
     * @param createReqVO 创建参数配置请求
     * @return 参数配置 Id
     */
    @Override
    public Long createConfig(ConfigSaveReqVO createReqVO) {
        // 校验参数配置 key 的唯一性
        validateConfigKeyUnique(null, createReqVO.getKey());

        // 插入参数配置
        ConfigDO config = ConfigConvert.INSTANCE.convert(createReqVO);
        config.setType(ConfigTypeEnum.CUSTOM.getType());
        configMapper.insert(config);
        return config.getId();
    }

    /**
     * 修改参数配置
     *
     * @param updateReqVO 修改参数配置请求
     */
    @Override
    public void updateConfig(ConfigSaveReqVO updateReqVO) {
        // 校验自己存在
        validateConfigExists(updateReqVO.getId());
        // 校验参数配置 key 的唯一性
        validateConfigKeyUnique(updateReqVO.getId(), updateReqVO.getKey());
        // 更新参数配置
        ConfigDO updateObj = ConfigConvert.INSTANCE.convert(updateReqVO);
        configMapper.updateById(updateObj);
    }

    /**
     * 删除参数配置
     *
     * @param id 参数配置 Id
     */
    @Override
    public void deleteConfig(Long id) {
        // 校验配置存在
        ConfigDO config = validateConfigExists(id);
        // 内置配置，不允许删除
        if (ConfigTypeEnum.SYSTEM.getType().equals(config.getType())) {
            throw exception(CONFIG_CAN_NOT_DELETE_SYSTEM_TYPE);
        }
        // 删除
        configMapper.deleteById(id);
    }

    /**
     * 批量删除参数配置
     *
     * @param ids 配置编号列表
     */
    @Override
    public void deleteConfigList(List<Long> ids) {
        // 校验是否有内置配置
        List<ConfigDO> configs = configMapper.selectByIds(ids);
        configs.forEach(config -> {
            if (ConfigTypeEnum.SYSTEM.getType().equals(config.getType())) {
                throw exception(CONFIG_CAN_NOT_DELETE_SYSTEM_TYPE);
            }
        });
        // 批量删除
        configMapper.deleteByIds(ids);
    }

    /**
     * 获取参数配置
     *
     * @param id 参数配置 Id
     * @return 参数配置
     */
    @Override
    public ConfigDO getConfig(Long id) {
        return configMapper.selectById(id);
    }

    /**
     * 根据参数键名查询参数值
     *
     * @param key 参数名
     * @return 参数值
     */
    @Override
    public ConfigDO getConfigByKey(String key) {
        return configMapper.selectByKey(key);
    }

    /**
     * 获取参数配置分页列表
     *
     * @param pageReqVO 参数配置分页请求
     * @return 参数配置分页列表
     */
    @Override
    public PageResult<ConfigDO> getConfigPage(ConfigPageReqVO pageReqVO) {
        return configMapper.selectPage(pageReqVO);
    }

    /**
     * 校验参数配置 key 的唯一性
     *
     * @param id  参数配置 Id
     * @param key 参数配置 Key
     */
    @VisibleForTesting
    public void validateConfigKeyUnique(Long id, String key) {
        ConfigDO config = configMapper.selectByKey(key);
        if (config == null) {
            return;
        }
        // 如果 id 为空，说明不用比较是否为相同 id 的参数配置
        if (id == null) {
            throw exception(CONFIG_KEY_DUPLICATE);
        }
        if (!config.getId().equals(id)) {
            throw exception(CONFIG_KEY_DUPLICATE);
        }
    }

    /**
     * 校验参数配置是否存在
     *
     * @param id 参数配置 Id
     * @return 参数配置
     */
    @VisibleForTesting
    public ConfigDO validateConfigExists(Long id) {
        if (id == null) {
            return null;
        }
        ConfigDO config = configMapper.selectById(id);
        if (config == null) {
            throw exception(CONFIG_NOT_EXISTS);
        }
        return config;
    }
}
