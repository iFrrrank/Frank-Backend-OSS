package com.frank.cloud.module.promotion.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.promotion.entity.PromotionDiyTemplateDO;
import com.frank.cloud.module.promotion.entity.vo.PromotionDiyTemplateCreateReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionDiyTemplatePageReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionDiyTemplatePropertyUpdateRequestVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionDiyTemplateUpdateReqVO;

import javax.validation.Valid;

public interface PromotionDiyTemplateService {

    /**
     * 创建装修模板
     *
     * @param createReqVO 创建装修模板请求
     * @return 装修模板 Id
     */
    Long createDiyTemplate(@Valid PromotionDiyTemplateCreateReqVO createReqVO);

    /**
     * 更新装修模板
     *
     * @param updateReqVO 更新装修模板请求
     */
    void updateDiyTemplate(@Valid PromotionDiyTemplateUpdateReqVO updateReqVO);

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
    PromotionDiyTemplateDO getDiyTemplate(Long id);

    /**
     * 获取装修模板分页列表
     *
     * @param pageVO 装修模板分页请求
     * @return 装修模板分页列表
     */
    PageResult<PromotionDiyTemplateDO> getDiyTemplatePage(@Valid PromotionDiyTemplatePageReqVO pageVO);

    /**
     * 更新装修模板属性
     *
     * @param updateReqVO 更新装修模板属性请求
     */
    void updateDiyTemplateProperty(@Valid PromotionDiyTemplatePropertyUpdateRequestVO updateReqVO);
}
