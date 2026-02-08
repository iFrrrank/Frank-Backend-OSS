package com.frank.cloud.module.infra.framework.file.core.client.db;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.extra.spring.SpringUtil;
import com.frank.cloud.module.infra.entity.InfraFileContentDO;
import com.frank.cloud.module.infra.framework.file.core.client.AbstractFileClient;
import com.frank.cloud.module.infra.mapper.InfraFileContentMapper;

import java.util.Comparator;
import java.util.List;

/**
 * 基于 DB 存储的文件客户端的配置类
 */
public class DBFileClient extends AbstractFileClient<DBFileClientConfig> {

    private InfraFileContentMapper fileContentMapper;

    public DBFileClient(Long id, DBFileClientConfig config) {
        super(id, config);
    }

    @Override
    protected void doInit() {
        fileContentMapper = SpringUtil.getBean(InfraFileContentMapper.class);
    }

    @Override
    public String upload(byte[] content, String path, String type) {
        InfraFileContentDO contentDO = new InfraFileContentDO().setConfigId(getId()).setPath(path).setContent(content);
        fileContentMapper.insert(contentDO);
        // 拼接返回路径
        return super.formatFileUrl(config.getDomain(), path);
    }

    @Override
    public void delete(String path) {
        fileContentMapper.deleteByConfigIdAndPath(getId(), path);
    }

    @Override
    public byte[] getContent(String path) {
        List<InfraFileContentDO> list = fileContentMapper.selectListByConfigIdAndPath(getId(), path);
        if (CollUtil.isEmpty(list)) {
            return null;
        }
        // 排序后，拿 id 最大的，即最后上传的
        list.sort(Comparator.comparing(InfraFileContentDO::getId));
        return CollUtil.getLast(list).getContent();
    }
}
