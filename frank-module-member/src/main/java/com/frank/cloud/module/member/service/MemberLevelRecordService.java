package com.frank.cloud.module.member.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.member.entity.MemberLevelRecordDO;
import com.frank.cloud.module.member.entity.vo.MemberLevelRecordPageReqVO;

import javax.validation.Valid;

public interface MemberLevelRecordService {

    /**
     * 创建会员等级记录
     *
     * @param levelRecord 会员等级记录
     */
    void createLevelRecord(MemberLevelRecordDO levelRecord);

    /**
     * 获取会员等级记录
     *
     * @param id 会员等级记录 Id
     * @return 会员等级记录
     */
    MemberLevelRecordDO getLevelRecord(Long id);

    /**
     * 获取会员等级记录分页列表
     *
     * @param pageVO 会员等级记录分页请求
     * @return 会员等级记录分页列表
     */
    PageResult<MemberLevelRecordDO> getLevelRecordPage(@Valid MemberLevelRecordPageReqVO pageVO);
}
