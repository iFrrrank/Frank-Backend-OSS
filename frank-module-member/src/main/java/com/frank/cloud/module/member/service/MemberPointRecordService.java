package com.frank.cloud.module.member.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.member.entity.MemberPointRecordDO;
import com.frank.cloud.module.member.entity.vo.MemberPointRecordPageReqVO;

import javax.validation.Valid;

public interface MemberPointRecordService {

    /**
     * 获取用户积分记录分页列表
     *
     * @param pageVO 用户积分记录分页请求
     * @return 用户积分记录分页列表
     */
    PageResult<MemberPointRecordDO> getPointRecordPage(@Valid MemberPointRecordPageReqVO pageVO);
}
