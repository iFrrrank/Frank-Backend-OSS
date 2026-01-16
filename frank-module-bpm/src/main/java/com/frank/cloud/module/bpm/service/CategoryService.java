package com.frank.cloud.module.bpm.service;

import com.frank.cloud.module.bpm.entity.vo.CategorySaveReqVO;

import javax.validation.Valid;

public interface CategoryService {

    /**
     * 创建流程分类
     *
     * @param createReqVO 创建流程分类请求
     * @return 流程分类 Id
     */
    Long createCategory(@Valid CategorySaveReqVO createReqVO);

    /**
     * 更新流程分类
     *
     * @param updateReqVO 更新流程分类请求
     */
    void updateCategory(@Valid CategorySaveReqVO updateReqVO);
}
