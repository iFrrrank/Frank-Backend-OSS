package com.frank.cloud.module.member.service;

import com.frank.cloud.module.member.entity.MemberSignInConfigDO;
import com.frank.cloud.module.member.entity.vo.MemberSignInConfigCreateReqVO;
import com.frank.cloud.module.member.entity.vo.MemberSignInConfigUpdateReqVO;

import javax.validation.Valid;
import java.util.List;

public interface MemberSignInConfigService {

    /**
     * 创建签到规则
     *
     * @param createReqVO 创建签到规则请求
     * @return 签到规则 Id
     */
    Long createSignInConfig(@Valid MemberSignInConfigCreateReqVO createReqVO);

    /**
     * 更新签到规则
     *
     * @param updateReqVO 更新签到规则请求
     */
    void updateSignInConfig(@Valid MemberSignInConfigUpdateReqVO updateReqVO);

    /**
     * 删除签到规则
     *
     * @param id 签到规则 Id
     */
    void deleteSignInConfig(Long id);

    /**
     * 获取签到规则
     *
     * @param id 签到规则 Id
     * @return 签到规则
     */
    MemberSignInConfigDO getSignInConfig(Long id);

    /**
     * 获取签到规则列表
     *
     * @return 签到规则列表
     */
    List<MemberSignInConfigDO> getSignInConfigList();
}
