package com.frank.cloud.module.infra.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.infra.entity.InfraFileConfigDO;
import com.frank.cloud.module.infra.entity.vo.InfraFileConfigPageReqVO;
import com.frank.cloud.module.infra.entity.vo.InfraFileConfigSaveReqVO;
import com.frank.cloud.module.infra.framework.file.core.client.FileClient;

import javax.validation.Valid;
import java.util.List;

public interface InfraFileConfigService {

    /**
     * 创建文件配置
     *
     * @param createReqVO 创建文件配置请求
     * @return 文件配置
     */
    Long createFileConfig(@Valid InfraFileConfigSaveReqVO createReqVO);

    /**
     * 更新文件配置
     *
     * @param updateReqVO 更新文件配置请求
     */
    void updateFileConfig(@Valid InfraFileConfigSaveReqVO updateReqVO);

    /**
     * 更新文件配置为 Master
     *
     * @param id 文件配置 Id
     */
    void updateFileConfigMaster(Long id);

    /**
     * 删除文件配置
     *
     * @param id 文件配置 Id
     */
    void deleteFileConfig(Long id);

    /**
     * 批量删除文件配置
     *
     * @param ids 文件配置 Ids
     */
    void deleteFileConfigList(List<Long> ids);

    /**
     * 获取文件配置
     *
     * @param id 文件配置 Id
     * @return 文件配置
     */
    InfraFileConfigDO getFileConfig(Long id);

    /**
     * 获取文件配置分页列表
     *
     * @param pageReqVO 文件配置分页请求
     * @return 文件配置分页列表
     */
    PageResult<InfraFileConfigDO> getFileConfigPage(InfraFileConfigPageReqVO pageReqVO);

    /**
     * 测试文件配置是否正确
     *
     * @param id 文件配置 Id
     * @return 文件路径 URL
     * @throws Exception 异常
     */
    String testFileConfig(Long id) throws Exception;

    /**
     * 获取 Master 文件客户端
     *
     * @return Master 文件客户端
     */
    FileClient getMasterFileClient();

    /**
     * 根据 Id 获取文件客户端
     *
     * @param id 文件配置 Id
     * @return 文件客户端
     */
    FileClient getFileClient(Long id);
}
