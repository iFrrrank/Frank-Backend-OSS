package com.frank.cloud.module.member.service;

import com.frank.cloud.module.member.entity.MemberConfigDO;
import com.frank.cloud.module.member.entity.vo.MemberConfigSaveReqVO;

import javax.validation.Valid;

public interface MemberConfigService {

    /**
     * 保存会员配置
     *
     * @param saveReqVO 保存会员配置请求
     */
    void saveConfig(@Valid MemberConfigSaveReqVO saveReqVO);

    /**
     * 获取会员配置
     *
     * @return 会员配置
     */
    MemberConfigDO getConfig();
}
