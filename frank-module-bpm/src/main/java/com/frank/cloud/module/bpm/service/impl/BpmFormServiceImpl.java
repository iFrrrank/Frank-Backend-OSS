package com.frank.cloud.module.bpm.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.lang.Assert;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.json.JsonUtils;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.bpm.entity.BpmFormDO;
import com.frank.cloud.module.bpm.entity.dto.BpmFormFieldRespDTO;
import com.frank.cloud.module.bpm.entity.vo.BpmFormPageReqVO;
import com.frank.cloud.module.bpm.entity.vo.BpmFormSaveReqVO;
import com.frank.cloud.module.bpm.mapper.BpmFormMapper;
import com.frank.cloud.module.bpm.service.BpmFormService;
import com.frank.cloud.module.constants.ErrorCodeConstants;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;

@Service
public class BpmFormServiceImpl implements BpmFormService {

    @Resource
    private BpmFormMapper formMapper;

    /**
     * 创建动态表单
     *
     * @param createReqVO 创建动态表单请求
     * @return 动态表单 Id
     */
    @Override
    public Long createForm(BpmFormSaveReqVO createReqVO) {
        validateFields(createReqVO.getFields());
        // 插入
        BpmFormDO form = BeanUtils.toBean(createReqVO, BpmFormDO.class);
        formMapper.insert(form);
        // 返回
        return form.getId();
    }

    /**
     * 更新动态表单
     *
     * @param updateReqVO 更新动态表单请求
     */
    @Override
    public void updateForm(BpmFormSaveReqVO updateReqVO) {
        validateFields(updateReqVO.getFields());
        // 校验表单是否存在
        validateFormExists(updateReqVO.getId());
        // 更新
        BpmFormDO updateObj = BeanUtils.toBean(updateReqVO, BpmFormDO.class);
        formMapper.updateById(updateObj);
    }

    /**
     * 删除动态表单
     *
     * @param id 动态表单 Id
     */
    @Override
    public void deleteForm(Long id) {
        // 校验表单是否存在
        validateFormExists(id);
        // 删除
        formMapper.deleteById(id);
    }

    /**
     * 获取动态表单
     *
     * @param id 动态表单 Id
     * @return 动态表单
     */
    @Override
    public BpmFormDO getForm(Long id) {
        return formMapper.selectById(id);
    }

    /**
     * 获取动态表单的精简列表
     *
     * @return 动态表单的精简列表
     */
    @Override
    public List<BpmFormDO> getFormList() {
        return formMapper.selectList();
    }

    /**
     * 获取动态表单列表
     *
     * @param ids 动态表单 Ids
     * @return 动态表单列表
     */
    @Override
    public List<BpmFormDO> getFormList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return Collections.emptyList();
        }
        return formMapper.selectByIds(ids);
    }

    /**
     * 获取动态表单分页列表
     *
     * @param pageVO 动态表单分页请求
     * @return 动态表单分页列表
     */
    @Override
    public PageResult<BpmFormDO> getFormPage(BpmFormPageReqVO pageVO) {
        return formMapper.selectPage(pageVO);
    }

    /**
     * 校验表单项 Field，避免 Field 重复
     *
     * @param fields 表单项数组
     */
    private void validateFields(List<String> fields) {
        Map<String, String> fieldMap = new HashMap<>(); // key 是 vModel，value 是 label
        for (String field : fields) {
            BpmFormFieldRespDTO fieldDTO = JsonUtils.parseObject(field, BpmFormFieldRespDTO.class);
            Assert.notNull(fieldDTO);
            assert fieldDTO != null;
            String oldLabel = fieldMap.put(fieldDTO.getVModel(), fieldDTO.getLabel());
            // 如果不存在，则直接返回
            if (oldLabel == null) {
                continue;
            }
            // 如果存在，则报错
            throw exception(ErrorCodeConstants.FORM_FIELD_REPEAT, oldLabel, fieldDTO.getLabel(), fieldDTO.getVModel());
        }
    }

    /**
     * 校验表单是否存在
     *
     * @param id 表单 Id
     */
    private void validateFormExists(Long id) {
        if (formMapper.selectById(id) == null) {
            throw exception(ErrorCodeConstants.FORM_NOT_EXISTS);
        }
    }
}
