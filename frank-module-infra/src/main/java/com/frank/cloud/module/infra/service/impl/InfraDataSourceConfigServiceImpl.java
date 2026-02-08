package com.frank.cloud.module.infra.service.impl;

import com.baomidou.dynamic.datasource.creator.DataSourceProperty;
import com.baomidou.dynamic.datasource.spring.boot.autoconfigure.DynamicDataSourceProperties;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.framework.mybatis.core.util.JdbcUtils;
import com.frank.cloud.module.infra.entity.InfraDataSourceConfigDO;
import com.frank.cloud.module.infra.entity.vo.InfraDataSourceConfigSaveReqVO;
import com.frank.cloud.module.infra.mapper.InfraDataSourceConfigMapper;
import com.frank.cloud.module.infra.service.InfraDataSourceConfigService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.Objects;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.DATA_SOURCE_CONFIG_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.DATA_SOURCE_CONFIG_NOT_OK;

@Service
public class InfraDataSourceConfigServiceImpl implements InfraDataSourceConfigService {

    @Resource
    private InfraDataSourceConfigMapper dataSourceConfigMapper;

    @Resource
    private DynamicDataSourceProperties dynamicDataSourceProperties;

    /**
     * 创建数据源配置
     *
     * @param createReqVO 创建数据源配置请求
     * @return 数据源配置 Id
     */
    @Override
    public Long createDataSourceConfig(InfraDataSourceConfigSaveReqVO createReqVO) {
        InfraDataSourceConfigDO config = BeanUtils.toBean(createReqVO, InfraDataSourceConfigDO.class);
        validateConnectionOK(config);
        // 插入
        dataSourceConfigMapper.insert(config);
        // 返回
        return config.getId();
    }

    /**
     * 更新数据源配置
     *
     * @param updateReqVO 更新数据源配置请求
     */
    @Override
    public void updateDataSourceConfig(InfraDataSourceConfigSaveReqVO updateReqVO) {
        // 校验存在
        validateDataSourceConfigExists(updateReqVO.getId());
        InfraDataSourceConfigDO updateObj = BeanUtils.toBean(updateReqVO, InfraDataSourceConfigDO.class);
        validateConnectionOK(updateObj);
        // 更新
        dataSourceConfigMapper.updateById(updateObj);
    }

    /**
     * 删除数据源配置
     *
     * @param id 数据源配置 Id
     */
    @Override
    public void deleteDataSourceConfig(Long id) {
        // 校验存在
        validateDataSourceConfigExists(id);
        // 删除
        dataSourceConfigMapper.deleteById(id);
    }

    /**
     * 批量删除数据源配置
     *
     * @param ids 数据源配置 Id 列表
     */
    @Override
    public void deleteDataSourceConfigList(List<Long> ids) {
        dataSourceConfigMapper.deleteByIds(ids);
    }

    /**
     * 获取数据源配置
     *
     * @param id 数据源配置 Id
     * @return 数据源配置
     */
    @Override
    public InfraDataSourceConfigDO getDataSourceConfig(Long id) {
        // 如果 id 为 0，默认为 master 的数据源
        if (Objects.equals(id, InfraDataSourceConfigDO.ID_MASTER)) {
            return buildMasterDataSourceConfig();
        }
        // 从 DB 中读取
        return dataSourceConfigMapper.selectById(id);
    }

    /**
     * 获取数据源配置列表
     *
     * @return 数据源配置列表
     */
    @Override
    public List<InfraDataSourceConfigDO> getDataSourceConfigList() {
        List<InfraDataSourceConfigDO> result = dataSourceConfigMapper.selectList();
        // 补充 master 数据源
        result.add(0, buildMasterDataSourceConfig());
        return result;
    }

    /**
     * 校验数据源练连接是否成功
     *
     * @param config 数据源配置
     */
    private void validateConnectionOK(InfraDataSourceConfigDO config) {
        boolean success = JdbcUtils.isConnectionOK(config.getUrl(), config.getUsername(), config.getPassword());
        if (!success) {
            throw exception(DATA_SOURCE_CONFIG_NOT_OK);
        }
    }

    /**
     * 校验数据源配置是否存在
     *
     * @param id 数据源配置 Id
     */
    private void validateDataSourceConfigExists(Long id) {
        if (dataSourceConfigMapper.selectById(id) == null) {
            throw exception(DATA_SOURCE_CONFIG_NOT_EXISTS);
        }
    }

    /**
     * 构建 Master 数据源
     *
     * @return 数据源配置
     */
    private InfraDataSourceConfigDO buildMasterDataSourceConfig() {
        String primary = dynamicDataSourceProperties.getPrimary();
        DataSourceProperty dataSourceProperty = dynamicDataSourceProperties.getDatasource().get(primary);
        return new InfraDataSourceConfigDO().setId(InfraDataSourceConfigDO.ID_MASTER).setName(primary)
                .setUrl(dataSourceProperty.getUrl())
                .setUsername(dataSourceProperty.getUsername())
                .setPassword(dataSourceProperty.getPassword());
    }
}
