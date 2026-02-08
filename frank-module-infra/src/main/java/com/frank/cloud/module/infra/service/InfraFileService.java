package com.frank.cloud.module.infra.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.infra.entity.InfraFileDO;
import com.frank.cloud.module.infra.entity.vo.InfraFileCreateReqVO;
import com.frank.cloud.module.infra.entity.vo.InfraFilePageReqVO;
import com.frank.cloud.module.infra.entity.vo.InfraFilePresignedUrlRespVO;

import javax.validation.constraints.NotEmpty;
import java.util.List;

public interface InfraFileService {

    /**
     * 上传文件，并返回文件的访问路径
     *
     * @param content   文件内容
     * @param name      文件名称，允许空
     * @param directory 目录，允许空
     * @param type      文件的 MIME 类型，允许空
     * @return 文件路径
     */
    String createFile(@NotEmpty(message = "文件内容不能为空") byte[] content, String name, String directory, String type);

    /**
     * 创建文件
     *
     * @param createReqVO 创建文件请求
     * @return 文件 Id
     */
    Long createFile(InfraFileCreateReqVO createReqVO);

    /**
     * 生成文件预签名地址，用于上传
     *
     * @param name      文件名
     * @param directory 文件目录
     * @return 文件预签名地址
     */
    InfraFilePresignedUrlRespVO presignPutUrl(@NotEmpty(message = "文件名不能为空") String name, String directory);

    /**
     * 删除文件
     *
     * @param id 文件 Id
     * @throws Exception 删除文件异常
     */
    void deleteFile(Long id) throws Exception;

    /**
     * 批量删除文件
     *
     * @param ids 文件 Id 列表
     * @throws Exception 批量删除文件异常
     */
    void deleteFileList(List<Long> ids) throws Exception;

    /**
     * 获取文件内容
     *
     * @param configId 文件配置 Id
     * @param path     文件路径
     * @return 文件内容
     * @throws Exception 获取文件内容异常
     */
    byte[] getFileContent(Long configId, String path) throws Exception;

    /**
     * 获取文件分页列表
     *
     * @param pageReqVO 文件分页请求
     * @return 文件分页列表
     */
    PageResult<InfraFileDO> getFilePage(InfraFilePageReqVO pageReqVO);
}
