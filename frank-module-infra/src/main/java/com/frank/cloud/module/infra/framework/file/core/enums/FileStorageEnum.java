package com.frank.cloud.module.infra.framework.file.core.enums;

import cn.hutool.core.util.ArrayUtil;
import com.frank.cloud.module.infra.framework.file.core.client.FileClient;
import com.frank.cloud.module.infra.framework.file.core.client.FileClientConfig;
import com.frank.cloud.module.infra.framework.file.core.client.db.DBFileClient;
import com.frank.cloud.module.infra.framework.file.core.client.db.DBFileClientConfig;
import com.frank.cloud.module.infra.framework.file.core.client.ftp.FtpFileClient;
import com.frank.cloud.module.infra.framework.file.core.client.ftp.FtpFileClientConfig;
import com.frank.cloud.module.infra.framework.file.core.client.local.LocalFileClient;
import com.frank.cloud.module.infra.framework.file.core.client.local.LocalFileClientConfig;
import com.frank.cloud.module.infra.framework.file.core.client.s3.S3FileClient;
import com.frank.cloud.module.infra.framework.file.core.client.s3.S3FileClientConfig;
import com.frank.cloud.module.infra.framework.file.core.client.sftp.SftpFileClient;
import com.frank.cloud.module.infra.framework.file.core.client.sftp.SftpFileClientConfig;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 文件存储器枚举
 */
@AllArgsConstructor
@Getter
public enum FileStorageEnum {

    /**
     * 数据库
     */
    DB(1, DBFileClientConfig.class, DBFileClient.class),

    /**
     * 本地文件
     */
    LOCAL(10, LocalFileClientConfig.class, LocalFileClient.class),

    /**
     * FTP
     */
    FTP(11, FtpFileClientConfig.class, FtpFileClient.class),

    /**
     * SFTP
     */
    SFTP(12, SftpFileClientConfig.class, SftpFileClient.class),

    /**
     * S3
     */
    S3(20, S3FileClientConfig.class, S3FileClient.class);

    /**
     * 存储器
     */
    private final Integer storage;

    /**
     * 配置类
     */
    private final Class<? extends FileClientConfig> configClass;

    /**
     * 客户端类
     */
    private final Class<? extends FileClient> clientClass;

    public static FileStorageEnum getByStorage(Integer storage) {
        return ArrayUtil.firstMatch(o -> o.getStorage().equals(storage), values());
    }
}
