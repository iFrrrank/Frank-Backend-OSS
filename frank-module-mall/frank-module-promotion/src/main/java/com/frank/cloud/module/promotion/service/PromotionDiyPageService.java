package com.frank.cloud.module.promotion.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.promotion.entity.PromotionDiyPageDO;
import com.frank.cloud.module.promotion.entity.vo.PromotionDiyPageCreateReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionDiyPagePageReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionDiyPagePropertyUpdateRequestVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionDiyPageUpdateReqVO;

import javax.validation.Valid;
import java.util.Collection;
import java.util.List;

public interface PromotionDiyPageService {

    /**
     * 创建装修页面
     *
     * @param createReqVO 创建装修页面请求
     * @return 装修页面 Id
     */
    Long createDiyPage(@Valid PromotionDiyPageCreateReqVO createReqVO);

    /**
     * 更新装修页面
     *
     * @param updateReqVO 更新装修页面请求
     */
    void updateDiyPage(@Valid PromotionDiyPageUpdateReqVO updateReqVO);

    /**
     * 删除装修页面
     *
     * @param id 装修页面 Id
     */
    void deleteDiyPage(Long id);

    /**
     * 获取装修页面
     *
     * @param id 装修页面 Id
     * @return 装修页面
     */
    PromotionDiyPageDO getDiyPage(Long id);

    /**
     * 获取装修页面列表
     *
     * @param ids 装修页面 Ids
     * @return 装修页面列表
     */
    List<PromotionDiyPageDO> getDiyPageList(Collection<Long> ids);

    /**
     * 获取装修页面分页列表
     *
     * @param pageVO 装修页面分页请求
     * @return 装修页面分页列表
     */
    PageResult<PromotionDiyPageDO> getDiyPagePage(@Valid PromotionDiyPagePageReqVO pageVO);

    /**
     * 更新装修页面属性
     *
     * @param updateReqVO 更新装修页面属性请求
     */
    void updateDiyPageProperty(@Valid PromotionDiyPagePropertyUpdateRequestVO updateReqVO);

    /**
     * 获取模板所属的页面列表
     *
     * @param templateId 装修模板 Id
     * @return 装修页面列表
     */
    List<PromotionDiyPageDO> getDiyPageByTemplateId(Long templateId);
}
