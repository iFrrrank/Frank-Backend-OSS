package com.frank.cloud.module.member.service.impl;

import com.frank.cloud.framework.common.util.collection.CollectionUtils;
import com.frank.cloud.module.member.entity.MemberConfigDO;
import com.frank.cloud.module.member.entity.convert.MemberConfigConvert;
import com.frank.cloud.module.member.entity.vo.MemberConfigSaveReqVO;
import com.frank.cloud.module.member.mapper.MemberConfigMapper;
import com.frank.cloud.module.member.service.MemberConfigService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service
public class MemberConfigServiceImpl implements MemberConfigService {

    @Resource
    private MemberConfigMapper memberConfigMapper;

    /**
     * 保存会员配置
     *
     * @param saveReqVO 保存会员配置请求
     */
    @Override
    public void saveConfig(MemberConfigSaveReqVO saveReqVO) {
        // 存在，则进行更新
        MemberConfigDO dbConfig = getConfig();
        if (dbConfig != null) {
            memberConfigMapper.updateById(MemberConfigConvert.INSTANCE.convert(saveReqVO).setId(dbConfig.getId()));
            return;
        }
        // 不存在，则进行插入
        memberConfigMapper.insert(MemberConfigConvert.INSTANCE.convert(saveReqVO));
    }

    /**
     * 获取会员配置
     *
     * @return 会员配置
     */
    @Override
    public MemberConfigDO getConfig() {
        List<MemberConfigDO> list = memberConfigMapper.selectList();
        return CollectionUtils.getFirst(list);
    }
}
