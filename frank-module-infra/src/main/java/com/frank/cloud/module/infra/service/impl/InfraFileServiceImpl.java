package com.frank.cloud.module.infra.service.impl;

import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.lang.Assert;
import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.digest.DigestUtil;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.http.HttpUtils;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.infra.entity.InfraFileDO;
import com.frank.cloud.module.infra.entity.vo.InfraFileCreateReqVO;
import com.frank.cloud.module.infra.entity.vo.InfraFilePageReqVO;
import com.frank.cloud.module.infra.entity.vo.InfraFilePresignedUrlRespVO;
import com.frank.cloud.module.infra.framework.file.core.client.FileClient;
import com.frank.cloud.module.infra.framework.file.core.utils.FileTypeUtils;
import com.frank.cloud.module.infra.mapper.InfraFileMapper;
import com.frank.cloud.module.infra.service.InfraFileConfigService;
import com.frank.cloud.module.infra.service.InfraFileService;
import com.google.common.annotations.VisibleForTesting;
import lombok.SneakyThrows;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

import static cn.hutool.core.date.DatePattern.PURE_DATE_PATTERN;
import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.FILE_NOT_EXISTS;

@Service
public class InfraFileServiceImpl implements InfraFileService {

    /**
     * 上传文件的前缀，是否包含日期（yyyyMMdd）
     * 目的：按照日期，进行分目录
     */
    static boolean PATH_PREFIX_DATE_ENABLE = true;

    /**
     * 上传文件的后缀，是否包含时间戳
     * 目的：保证文件的唯一性，避免覆盖
     * 定制：可按需调整成 UUID、或者其他方式
     */
    static boolean PATH_SUFFIX_TIMESTAMP_ENABLE = true;

    @Resource
    private InfraFileMapper fileMapper;

    @Resource
    private InfraFileConfigService fileConfigService;

    /**
     * 上传文件，并返回文件的访问路径
     *
     * @param content   文件内容
     * @param name      文件名称，允许空
     * @param directory 目录，允许空
     * @param type      文件的 MIME 类型，允许空
     * @return 文件路径
     */
    @Override
    @SneakyThrows
    public String createFile(byte[] content, String name, String directory, String type) {
        // 1.1 处理 type 为空的情况
        if (StrUtil.isEmpty(type)) {
            type = FileTypeUtils.getMineType(content, name);
        }
        // 1.2 处理 name 为空的情况
        if (StrUtil.isEmpty(name)) {
            name = DigestUtil.sha256Hex(content);
        }
        if (StrUtil.isEmpty(FileUtil.extName(name))) {
            // 如果 name 没有后缀 type，则补充后缀
            String extension = FileTypeUtils.getExtension(type);
            if (StrUtil.isNotEmpty(extension)) {
                name = name + extension;
            }
        }

        // 2.1 生成上传的 path，需要保证唯一
        String path = generateUploadPath(name, directory);
        // 2.2 上传到文件存储器
        FileClient client = fileConfigService.getMasterFileClient();
        Assert.notNull(client, "客户端(master)不能为空");
        String url = client.upload(content, path, type);

        // 3. 保存到数据库
        fileMapper.insert(new InfraFileDO().setConfigId(client.getId()).setName(name).setPath(path).setUrl(url).setType(type).setSize(content.length));
        return url;
    }

    /**
     * 创建文件
     *
     * @param createReqVO 创建文件请求
     * @return 文件 Id
     */
    @Override
    public Long createFile(InfraFileCreateReqVO createReqVO) {
        // 目的：移除私有桶情况下，URL 的签名参数
        createReqVO.setUrl(HttpUtils.removeUrlQuery(createReqVO.getUrl()));
        InfraFileDO file = BeanUtils.toBean(createReqVO, InfraFileDO.class);
        fileMapper.insert(file);
        return file.getId();
    }

    /**
     * 生成文件预签名地址，用于上传
     *
     * @param name      文件名
     * @param directory 文件目录
     * @return 文件预签名地址
     */
    @Override
    @SneakyThrows
    public InfraFilePresignedUrlRespVO presignPutUrl(String name, String directory) {
        // 1. 生成上传的 path，需要保证唯一
        String path = generateUploadPath(name, directory);

        // 2. 获取文件预签名地址
        FileClient fileClient = fileConfigService.getMasterFileClient();
        String uploadUrl = fileClient.presignPutUrl(path);
        String visitUrl = fileClient.presignGetUrl(path, null);
        return new InfraFilePresignedUrlRespVO().setConfigId(fileClient.getId()).setPath(path).setUploadUrl(uploadUrl).setUrl(visitUrl);
    }

    /**
     * 删除文件
     *
     * @param id 文件 Id
     * @throws Exception 删除文件异常
     */
    @Override
    public void deleteFile(Long id) throws Exception {
        // 校验存在
        InfraFileDO file = validateFileExists(id);

        // 从文件存储器中删除
        FileClient client = fileConfigService.getFileClient(file.getConfigId());
        Assert.notNull(client, "客户端({})不能为空", file.getConfigId());
        client.delete(file.getPath());

        // 删除记录
        fileMapper.deleteById(id);
    }

    /**
     * 批量删除文件
     *
     * @param ids 文件 Id 列表
     */
    @Override
    @SneakyThrows
    public void deleteFileList(List<Long> ids) {
        // 删除文件
        List<InfraFileDO> files = fileMapper.selectByIds(ids);
        for (InfraFileDO file : files) {
            // 获取客户端
            FileClient client = fileConfigService.getFileClient(file.getConfigId());
            Assert.notNull(client, "客户端({})不能为空", file.getPath());
            // 删除文件
            client.delete(file.getPath());
        }
        // 删除记录
        fileMapper.deleteByIds(ids);
    }

    /**
     * 获取文件内容
     *
     * @param configId 文件配置 Id
     * @param path     文件路径
     * @return 文件内容
     * @throws Exception 获取文件内容异常
     */
    @Override
    public byte[] getFileContent(Long configId, String path) throws Exception {
        FileClient client = fileConfigService.getFileClient(configId);
        Assert.notNull(client, "客户端({})不能为空", configId);
        return client.getContent(path);
    }

    /**
     * 获取文件分页列表
     *
     * @param pageReqVO 文件分页请求
     * @return 文件分页列表
     */
    @Override
    public PageResult<InfraFileDO> getFilePage(InfraFilePageReqVO pageReqVO) {
        return fileMapper.selectPage(pageReqVO);
    }

    /**
     * 生成文件的上传路径
     *
     * @param name      文件名
     * @param directory 文件目录
     * @return 文件路径
     */
    @VisibleForTesting
    String generateUploadPath(String name, String directory) {
        // 1. 生成前缀、后缀
        String prefix = null;
        if (PATH_PREFIX_DATE_ENABLE) {
            prefix = LocalDateTimeUtil.format(LocalDateTimeUtil.now(), PURE_DATE_PATTERN);
        }
        String suffix = null;
        if (PATH_SUFFIX_TIMESTAMP_ENABLE) {
            suffix = String.valueOf(System.currentTimeMillis());
        }

        // 2.1 先拼接 suffix 后缀
        if (StrUtil.isNotEmpty(suffix)) {
            String ext = FileUtil.extName(name);
            if (StrUtil.isNotEmpty(ext)) {
                name = FileUtil.mainName(name) + StrUtil.C_UNDERLINE + suffix + StrUtil.DOT + ext;
            } else {
                name = name + StrUtil.C_UNDERLINE + suffix;
            }
        }
        // 2.2 再拼接 prefix 前缀
        if (StrUtil.isNotEmpty(prefix)) {
            name = prefix + StrUtil.SLASH + name;
        }
        // 2.3 最后拼接 directory 目录
        if (StrUtil.isNotEmpty(directory)) {
            name = directory + StrUtil.SLASH + name;
        }
        return name;
    }

    /**
     * 校验文件是否存在
     *
     * @param id 文件 Id
     * @return 文件
     */
    private InfraFileDO validateFileExists(Long id) {
        InfraFileDO fileDO = fileMapper.selectById(id);
        if (fileDO == null) {
            throw exception(FILE_NOT_EXISTS);
        }
        return fileDO;
    }
}
