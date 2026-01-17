package com.frank.cloud.module.bpm.service.impl;

import cn.hutool.core.lang.Assert;
import com.frank.cloud.framework.common.util.json.JsonUtils;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.bpm.entity.FormDO;
import com.frank.cloud.module.bpm.entity.dto.BpmFormFieldRespDTO;
import com.frank.cloud.module.bpm.entity.vo.FormSaveReqVO;
import com.frank.cloud.module.bpm.mapper.FormMapper;
import com.frank.cloud.module.bpm.service.FormService;
import com.frank.cloud.module.constants.ErrorCodeConstants;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;

@Service
public class FormServiceImpl implements FormService {

    @Resource
    private FormMapper formMapper;

    @Override
    public Long createForm(FormSaveReqVO createReqVO) {
        validateFields(createReqVO.getFields());
        // 插入
        FormDO form = BeanUtils.toBean(createReqVO, FormDO.class);
        formMapper.insert(form);
        // 返回
        return form.getId();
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
}
