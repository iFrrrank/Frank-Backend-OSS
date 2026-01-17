package com.frank.cloud.module.bpm.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.collection.CollectionUtils;
import com.frank.cloud.module.bpm.entity.FormDO;
import com.frank.cloud.module.bpm.entity.vo.FormPageReqVO;
import com.frank.cloud.module.bpm.entity.vo.FormSaveReqVO;

import javax.validation.Valid;
import java.util.Collection;
import java.util.List;
import java.util.Map;

public interface FormService {

    /**
     * 创建动态表单
     *
     * @param createReqVO 创建动态表单请求
     * @return 动态表单 Id
     */
    Long createForm(@Valid FormSaveReqVO createReqVO);

    /**
     * 更新动态表单
     *
     * @param updateReqVO 更新动态表单请求
     */
    void updateForm(@Valid FormSaveReqVO updateReqVO);

    /**
     * 删除动态表单
     *
     * @param id 动态表单 Id
     */
    void deleteForm(Long id);

    /**
     * 获取动态表单
     *
     * @param id 动态表单 Id
     * @return 动态表单
     */
    FormDO getForm(Long id);

    /**
     * 获取动态表单的精简列表
     *
     * @return 动态表单的精简列表
     */
    List<FormDO> getFormList();

    /**
     * 获取动态表单列表
     *
     * @param ids 动态表单 Ids
     * @return 动态表单列表
     */
    List<FormDO> getFormList(Collection<Long> ids);

    /**
     * 获取动态表单分页列表
     *
     * @param pageVO 动态表单分页请求
     * @return 动态表单分页列表
     */
    PageResult<FormDO> getFormPage(@Valid FormPageReqVO pageVO);

    /**
     * 获取动态表单 Map
     *
     * @param ids 动态表单 Ids
     * @return 动态表单 Map
     */
    default Map<Long, FormDO> getFormMap(Collection<Long> ids) {
        return CollectionUtils.convertMap(this.getFormList(ids), FormDO::getId);
    }
}
