package com.frank.cloud.module.promotion.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.promotion.entity.DiyPageDO;
import com.frank.cloud.module.promotion.entity.vo.DiyPageCreateReqVO;
import com.frank.cloud.module.promotion.entity.vo.DiyPagePageReqVO;
import com.frank.cloud.module.promotion.entity.vo.DiyPagePropertyUpdateRequestVO;
import com.frank.cloud.module.promotion.entity.vo.DiyPageUpdateReqVO;

import javax.validation.Valid;
import java.util.Collection;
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
     * 更新装修页面
     *
     * @param updateReqVO 更新装修页面请求
     */
    void updateDiyPage(@Valid DiyPageUpdateReqVO updateReqVO);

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
    DiyPageDO getDiyPage(Long id);

    /**
     * 获取装修页面列表
     *
     * @param ids 装修页面 Ids
     * @return 装修页面列表
     */
    List<DiyPageDO> getDiyPageList(Collection<Long> ids);

    /**
     * 获取装修页面分页列表
     *
     * @param pageVO 装修页面分页请求
     * @return 装修页面分页列表
     */
    PageResult<DiyPageDO> getDiyPagePage(@Valid DiyPagePageReqVO pageVO);

    /**
     * 更新装修页面属性
     *
     * @param updateReqVO 更新装修页面属性请求
     */
    void updateDiyPageProperty(@Valid DiyPagePropertyUpdateRequestVO updateReqVO);

    /**
     * 获取模板所属的页面列表
     *
     * @param templateId 装修模板 Id
     * @return 装修页面列表
     */
    List<DiyPageDO> getDiyPageByTemplateId(Long templateId);
}
