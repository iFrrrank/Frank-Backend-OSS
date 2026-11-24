package com.frank.cloud.module.fms.service;

import com.frank.cloud.module.fms.entity.vo.FmsClosingTemplateRespVO;
import com.frank.cloud.module.fms.entity.vo.FmsClosingTemplateSaveReqVO;

import java.util.Collection;
import java.util.List;

public interface FmsClosingTemplateService {

    /**
     * 初始化账套结账模板
     *
     * @param accountSetId 账套 Id
     * @param userId       用户 Id
     */
    void initializeClosingTemplates(Long accountSetId, Long userId);

    /**
     * 获取结账模板列表
     *
     * @param accountSetId 账套 Id
     * @param userId       用户 Id
     * @return 结账模板列表
     */
    List<FmsClosingTemplateRespVO> getClosingTemplateList(Long accountSetId, Long userId);

    /**
     * 获取引用指定科目的结账模板数量
     *
     * @param accountSetId 账套 Id
     * @param subjectIds   科目 Id 集合
     * @return 结账模板数量
     */
    Long getClosingTemplateCountBySubjectIds(Long accountSetId, Collection<Long> subjectIds);

    /**
     * 创建结账模板
     *
     * @param createReqVO 创建结账模板请求
     * @param userId      用户 Id
     * @return 模板 Id
     */
    Long createClosingTemplate(FmsClosingTemplateSaveReqVO createReqVO, Long userId);

    /**
     * 更新结账模板
     *
     * @param updateReqVO 更新结账模板请求
     * @param userId      用户 Id
     */
    void updateClosingTemplate(FmsClosingTemplateSaveReqVO updateReqVO, Long userId);

    /**
     * 删除结账模板
     *
     * @param accountSetId 账套 Id
     * @param id           模板Id
     * @param userId       用户 Id
     */
    void deleteClosingTemplate(Long accountSetId, Long id, Long userId);
}
