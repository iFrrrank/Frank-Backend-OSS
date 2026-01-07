package com.frank.cloud.module.promotion.service;

import com.frank.cloud.module.promotion.entity.DiyPageDO;
import com.frank.cloud.module.promotion.entity.vo.DiyPageCreateReqVO;

import javax.validation.Valid;
import java.util.List;

public interface DiyPageService {

    /**
     * 创建装修页面
     *
     * @param createReqVO 创建装修页面请求
     * @return 装修页面 Id
     */
    Long createDiyPage(@Valid DiyPageCreateReqVO createReqVO);

    /**
     * 获取模板所属的页面列表
     *
     * @param templateId 装修模板 Id
     * @return 装修页面列表
     */
    List<DiyPageDO> getDiyPageByTemplateId(Long templateId);
}
