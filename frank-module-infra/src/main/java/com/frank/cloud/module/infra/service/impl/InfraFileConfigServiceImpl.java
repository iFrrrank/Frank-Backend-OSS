package com.frank.cloud.module.infra.service.impl;

import cn.hutool.core.io.resource.ResourceUtil;
import cn.hutool.core.util.IdUtil;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.json.JsonUtils;
import com.frank.cloud.framework.common.util.validation.ValidationUtils;
import com.frank.cloud.module.infra.entity.InfraFileConfigDO;
import com.frank.cloud.module.infra.entity.convert.InfraFileConfigConvert;
import com.frank.cloud.module.infra.entity.vo.InfraFileConfigPageReqVO;
import com.frank.cloud.module.infra.entity.vo.InfraFileConfigSaveReqVO;
import com.frank.cloud.module.infra.framework.file.core.client.FileClient;
import com.frank.cloud.module.infra.framework.file.core.client.FileClientConfig;
import com.frank.cloud.module.infra.framework.file.core.client.FileClientFactory;
import com.frank.cloud.module.infra.framework.file.core.enums.FileStorageEnum;
import com.frank.cloud.module.infra.mapper.InfraFileConfigMapper;
import com.frank.cloud.module.infra.service.InfraFileConfigService;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
import lombok.Getter;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import javax.validation.Validator;
import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.framework.common.util.cache.CacheUtils.buildAsyncReloadingCache;
import static com.frank.cloud.module.constants.ErrorCodeConstants.FILE_CONFIG_DELETE_FAIL_MASTER;
import static com.frank.cloud.module.constants.ErrorCodeConstants.FILE_CONFIG_NOT_EXISTS;

@Service
public class InfraFileConfigServiceImpl implements InfraFileConfigService {

    private static final Long CACHE_MASTER_ID = 0L;

    @Resource
    private InfraFileConfigMapper fileConfigMapper;

    @Resource
    private FileClientFactory fileClientFactory;
    /**
     * {@link FileClient} 缓存，通过它异步刷新 fileClientFactory
     */
    @Getter
    private final LoadingCache<Long, FileClient> clientCache = buildAsyncReloadingCache(Duration.ofSeconds(10L), new CacheLoader<Long, FileClient>() {

        @Override
        public FileClient load(Long id) {
            InfraFileConfigDO config = Objects.equals(CACHE_MASTER_ID, id) ? fileConfigMapper.selectByMaster() : fileConfigMapper.selectById(id);
            if (config != null) {
                fileClientFactory.createOrUpdateFileClient(config.getId(), config.getStorage(), config.getConfig());
            }
            return fileClientFactory.getFileClient(null == config ? id : config.getId());
        }
    });
    @Resource
    private Validator validator;

    /**
     * 创建文件配置
     *
     * @param createReqVO 创建文件配置请求
     * @return 文件配置
     */
    @Override
    public Long createFileConfig(InfraFileConfigSaveReqVO createReqVO) {
        InfraFileConfigDO fileConfig = InfraFileConfigConvert.INSTANCE.convert(createReqVO)
                .setConfig(parseClientConfig(createReqVO.getStorage(), createReqVO.getConfig())).setMaster(false); // 默认非 master
        fileConfigMapper.insert(fileConfig);
        return fileConfig.getId();
    }

    /**
     * 获取 Master 文件客户端
     *
     * @return 文件客户端
     */
    @Override
    public FileClient getMasterFileClient() {
        return clientCache.getUnchecked(CACHE_MASTER_ID);
    }

    /**
     * 根据 Id 获取文件客户端
     *
     * @param id 文件配置 Id
     * @return 文件客户端
     */
    @Override
    public FileClient getFileClient(Long id) {
        return clientCache.getUnchecked(id);
    }

    /**
     * 更新文件配置
     *
     * @param updateReqVO 更新文件配置请求
     */
    @Override
    public void updateFileConfig(InfraFileConfigSaveReqVO updateReqVO) {
        // 校验存在
        InfraFileConfigDO config = validateFileConfigExists(updateReqVO.getId());
        // 更新
        InfraFileConfigDO updateObj = InfraFileConfigConvert.INSTANCE.convert(updateReqVO).setConfig(parseClientConfig(config.getStorage(), updateReqVO.getConfig()));
        fileConfigMapper.updateById(updateObj);

        // 清空缓存
        clearCache(config.getId(), null);
    }

    /**
     * 更新文件配置为 Master
     *
     * @param id 文件配置 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateFileConfigMaster(Long id) {
        // 校验存在
        validateFileConfigExists(id);
        // 更新其它为非 master
        fileConfigMapper.updateBatch(new InfraFileConfigDO().setMaster(false));
        // 更新
        fileConfigMapper.updateById(new InfraFileConfigDO().setId(id).setMaster(true));

        // 清空缓存
        clearCache(null, true);
    }

    /**
     * 删除文件配置
     *
     * @param id 文件配置 Id
     */
    @Override
    public void deleteFileConfig(Long id) {
        // 校验存在
        InfraFileConfigDO config = validateFileConfigExists(id);
        if (Boolean.TRUE.equals(config.getMaster())) {
            throw exception(FILE_CONFIG_DELETE_FAIL_MASTER);
        }
        // 删除
        fileConfigMapper.deleteById(id);

        // 清空缓存
        clearCache(id, null);
    }

    /**
     * 批量删除文件配置
     *
     * @param ids 文件配置 Ids
     */
    @Override
    public void deleteFileConfigList(List<Long> ids) {
        // 校验是否有主配置
        List<InfraFileConfigDO> configs = fileConfigMapper.selectByIds(ids);
        for (InfraFileConfigDO config : configs) {
            if (Boolean.TRUE.equals(config.getMaster())) {
                throw exception(FILE_CONFIG_DELETE_FAIL_MASTER);
            }
        }

        // 批量删除
        fileConfigMapper.deleteByIds(ids);

        // 清空缓存
        ids.forEach(id -> clearCache(id, null));
    }

    /**
     * 获取文件配置
     *
     * @param id 文件配置 Id
     * @return 文件配置
     */
    @Override
    public InfraFileConfigDO getFileConfig(Long id) {
        return fileConfigMapper.selectById(id);
    }

    /**
     * 获取文件配置分页列表
     *
     * @param pageReqVO 文件配置分页请求
     * @return 文件配置分页列表
     */
    @Override
    public PageResult<InfraFileConfigDO> getFileConfigPage(InfraFileConfigPageReqVO pageReqVO) {
        return fileConfigMapper.selectPage(pageReqVO);
    }

    /**
     * 测试文件配置是否正确
     *
     * @param id 文件配置 Id
     * @return 文件路径 URL
     * @throws Exception 异常
     */
    @Override
    public String testFileConfig(Long id) throws Exception {
        // 校验存在
        validateFileConfigExists(id);
        // 上传文件
        byte[] content = ResourceUtil.readBytes("file/erweima.jpg");
        return getFileClient(id).upload(content, IdUtil.fastSimpleUUID() + ".jpg", "image/jpeg");
    }

    /**
     * 根据参数转换文件客户端配置
     *
     * @param storage 文件存储器
     * @param config  文件配置
     * @return 文件客户端配置
     */
    private FileClientConfig parseClientConfig(Integer storage, Map<String, Object> config) {
        // 获取配置类
        Class<? extends FileClientConfig> configClass = FileStorageEnum.getByStorage(storage).getConfigClass();
        FileClientConfig clientConfig = JsonUtils.parseObject2(JsonUtils.toJsonString(config), configClass);
        // 参数校验
        ValidationUtils.validate(validator, clientConfig);
        // 设置参数
        return clientConfig;
    }

    /**
     * 校验文件配置是否存在
     *
     * @param id 文件配置 Id
     * @return 文件配置
     */
    private InfraFileConfigDO validateFileConfigExists(Long id) {
        InfraFileConfigDO config = fileConfigMapper.selectById(id);
        if (config == null) {
            throw exception(FILE_CONFIG_NOT_EXISTS);
        }
        return config;
    }

    /**
     * 清空指定文件配置缓存
     *
     * @param id     文件配置 Id
     * @param master 是否主配置
     */
    private void clearCache(Long id, Boolean master) {
        if (id != null) {
            clientCache.invalidate(id);
        }
        if (Boolean.TRUE.equals(master)) {
            clientCache.invalidate(CACHE_MASTER_ID);
        }
    }
}
