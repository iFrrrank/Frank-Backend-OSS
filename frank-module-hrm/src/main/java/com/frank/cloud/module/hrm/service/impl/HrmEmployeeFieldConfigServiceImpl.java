package com.frank.cloud.module.hrm.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ObjectUtil;
import com.frank.cloud.framework.common.util.json.JsonUtils;
import com.frank.cloud.module.enums.HrmConfigTypeEnum;
import com.frank.cloud.module.enums.HrmEmployeeCreateFieldEnum;
import com.frank.cloud.module.enums.HrmEmployeeEntryStatusEnum;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeFieldConfigRespVO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeFieldConfigValueVO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeSaveReqVO;
import com.frank.cloud.module.hrm.service.HrmConfigService;
import com.frank.cloud.module.hrm.service.HrmEmployeeFieldConfigService;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;
import static com.frank.cloud.module.constants.ErrorCodeConstants.EMPLOYEE_FIELD_CONFIG_INVALID;
import static com.frank.cloud.module.constants.ErrorCodeConstants.EMPLOYEE_FIELD_NOT_VISIBLE;

@Service
@Validated
public class HrmEmployeeFieldConfigServiceImpl implements HrmEmployeeFieldConfigService {

    @Resource
    private HrmConfigService configService;

    /**
     * 获取新建员工字段配置
     *
     * @param entryStatus 入职状态
     * @return 字段配置列表
     */
    @Override
    public List<HrmEmployeeFieldConfigRespVO> getEmployeeCreateFieldConfigList(Integer entryStatus) {
        Integer configType = getCreateFieldConfigType(entryStatus);
        Map<String, HrmEmployeeFieldConfigValueVO> configMap = getFieldConfigMap(configType);
        return convertList(HrmEmployeeCreateFieldEnum.values(), field -> {
            HrmEmployeeFieldConfigValueVO config = configMap.get(field.getName());
            boolean visibleLocked = Boolean.TRUE.equals(field.getVisibleLocked(entryStatus));
            boolean visible = (visibleLocked || config == null) ? field.getDefaultVisible(entryStatus) : Boolean.TRUE.equals(config.getVisible());
            return buildFieldConfigRespVO(field.getName(), field.getTitle(), field.getGroupName(), visible).setVisibleLocked(visibleLocked);
        });
    }

    /**
     * 获取新建员工字段类型
     *
     * @param entryStatus 状态
     * @return 字段类型
     */
    private Integer getCreateFieldConfigType(Integer entryStatus) {
        if (HrmEmployeeEntryStatusEnum.ACTIVE.getStatus().equals(entryStatus)) {
            return HrmConfigTypeEnum.EMPLOYEE_CREATE_ACTIVE_FIELD.getType();
        }
        if (HrmEmployeeEntryStatusEnum.PENDING_ENTRY.getStatus().equals(entryStatus)) {
            return HrmConfigTypeEnum.EMPLOYEE_CREATE_PENDING_FIELD.getType();
        }
        throw exception(EMPLOYEE_FIELD_CONFIG_INVALID, "entryStatus");
    }

    /**
     * 校验新建员工请求只包含当前配置可见的字段
     *
     * @param reqVO       员工保存请求
     * @param entryStatus 目标入职状态
     */
    @Override
    public void validateEmployeeCreateFields(HrmEmployeeSaveReqVO reqVO, Integer entryStatus) {
        for (HrmEmployeeFieldConfigRespVO field : getEmployeeCreateFieldConfigList(entryStatus)) {
            if (Boolean.TRUE.equals(field.getVisible()) || HrmEmployeeCreateFieldEnum.CANDIDATE_ID.getName().equals(field.getName())) {
                continue;
            }
            if (ObjectUtil.isNotEmpty(BeanUtil.getFieldValue(reqVO, field.getName()))) {
                throw exception(EMPLOYEE_FIELD_NOT_VISIBLE, field.getTitle());
            }
        }
    }

    /**
     * 获取字段配置 Map
     *
     * @param configType 配置类型
     * @return 字段配置 Map
     */
    private Map<String, HrmEmployeeFieldConfigValueVO> getFieldConfigMap(Integer configType) {
        Map<String, HrmEmployeeFieldConfigValueVO> configMap = new HashMap<>();
        for (String configValue : configService.getConfigValueList(configType)) {
            HrmEmployeeFieldConfigValueVO value = JsonUtils.parseObject(configValue, HrmEmployeeFieldConfigValueVO.class);
            if (value != null && value.getName() != null) {
                configMap.put(value.getName(), value);
            }
        }
        return configMap;
    }

    /**
     * 构建字段配置响应
     *
     * @param name      字段名称
     * @param title     字段标题
     * @param groupName 字段分组名称
     * @param visible   是否显示
     * @return 员工字段配置响应
     */
    private HrmEmployeeFieldConfigRespVO buildFieldConfigRespVO(String name, String title, String groupName, Boolean visible) {
        return new HrmEmployeeFieldConfigRespVO().setName(name).setTitle(title).setGroupName(groupName)
                .setVisible(visible).setVisibleLocked(false).setEditableLocked(false);
    }
}
