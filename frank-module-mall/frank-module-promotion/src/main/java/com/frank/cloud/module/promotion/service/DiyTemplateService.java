package com.frank.cloud.module.promotion.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.promotion.entity.DiyTemplateDO;
import com.frank.cloud.module.promotion.entity.vo.DiyTemplateCreateReqVO;
import com.frank.cloud.module.promotion.entity.vo.DiyTemplatePageReqVO;
import com.frank.cloud.module.promotion.entity.vo.DiyTemplatePropertyUpdateRequestVO;
import com.frank.cloud.module.promotion.entity.vo.DiyTemplateUpdateReqVO;

import javax.validation.Valid;

public interface DiyTemplateService {

    /**
     * 创建装修模板
     *
     * @param createReqVO 创建装修模板请求
     * @return 装修模板 Id
     */
    Long createDiyTemplate(@Valid DiyTemplateCreateReqVO createReqVO);

    /**
     * 更新装修模板
     *
     * @param updateReqVO 更新装修模板请求
     */
    void updateDiyTemplate(@Valid DiyTemplateUpdateReqVO updateReqVO);

    /**
     * 使用装修模板
     *
     * @param id 装修模板 Id
     */
    void useDiyTemplate(Long id);

    /**
     * 删除装修模板
     *
     * @param id 装修模板 Id
     */
    void deleteDiyTemplate(Long id);

    /**
     * 获取装修模板
     *
     * @param id 装修模板 Id
     * @return 装修模板
     */
    DiyTemplateDO getDiyTemplate(Long id);

    /**
     * 获取装修模板分页列表
     *
     * @param pageVO 装修模板分页请求
     * @return 装修模板分页列表
     */
    PageResult<DiyTemplateDO> getDiyTemplatePage(@Valid DiyTemplatePageReqVO pageVO);

    /**
     * 更新装修模板属性
     *
     * @param updateReqVO 更新装修模板属性请求
     */
    void updateDiyTemplateProperty(@Valid DiyTemplatePropertyUpdateRequestVO updateReqVO);
}
