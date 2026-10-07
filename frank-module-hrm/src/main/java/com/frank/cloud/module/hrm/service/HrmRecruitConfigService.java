package com.frank.cloud.module.hrm.service;


import com.frank.cloud.module.hrm.entity.vo.HrmRecruitEliminateReasonSaveReqVO;

import javax.validation.Valid;
import java.util.List;

public interface HrmRecruitConfigService {

    /**
     * 保存招聘淘汰原因
     *
     * @param saveReqVO 招聘淘汰原因保存请求
     */
    void saveRecruitEliminateReason(@Valid HrmRecruitEliminateReasonSaveReqVO saveReqVO);

    /**
     * 获取招聘淘汰原因列表
     *
     * @return 招聘淘汰原因列表
     */
    List<String> getRecruitEliminateReasonList();
}
