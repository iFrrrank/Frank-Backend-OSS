package com.frank.cloud.module.member.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.member.entity.MemberSignInRecordDO;
import com.frank.cloud.module.member.entity.vo.MemberSignInRecordPageReqVO;

public interface MemberSignInRecordService {

    /**
     * 获取签到记录分页列表
     *
     * @param pageReqVO 签到记录分页请求
     * @return 签到记录分页列表
     */
    PageResult<MemberSignInRecordDO> getSignInRecordPage(MemberSignInRecordPageReqVO pageReqVO);
}
