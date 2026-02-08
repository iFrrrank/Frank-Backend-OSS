package com.frank.cloud.module.infra.framework.file.core.client;

import com.frank.cloud.module.infra.framework.file.core.enums.FileStorageEnum;

public interface FileClientFactory {

    /**
     * 获得文件客户端
     *
     * @param configId 配置 Id
     * @return 文件客户端
     */
    FileClient getFileClient(Long configId);

    /**
     * 创建文件客户端
     *
     * @param configId 配置 Id
     * @param storage  存储器的枚举 {@link FileStorageEnum}
     * @param config   文件配置
     */
    <T extends FileClientConfig> void createOrUpdateFileClient(Long configId, Integer storage, T config);
}
