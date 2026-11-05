package com.frank.cloud.module.hrm.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.BooleanUtil;
import cn.hutool.core.util.ObjectUtil;
import com.frank.cloud.framework.common.util.json.JsonUtils;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.enums.HrmConfigTypeEnum;
import com.frank.cloud.module.enums.HrmEmployeeArchiveFieldEnum;
import com.frank.cloud.module.enums.HrmEmployeeCreateFieldEnum;
import com.frank.cloud.module.enums.HrmEmployeeEntryStatusEnum;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeArchiveFieldConfigSaveReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeCreateFieldConfigSaveReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeFieldConfigRespVO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeFieldConfigSaveReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeFieldConfigValueVO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeSaveReqVO;
import com.frank.cloud.module.hrm.service.HrmConfigService;
import com.frank.cloud.module.hrm.service.HrmEmployeeFieldConfigService;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.service.impl.DiffParseFunction;
import com.mzt.logapi.starter.annotation.LogRecord;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSet;
import static com.frank.cloud.module.constants.ErrorCodeConstants.EMPLOYEE_FIELD_CONFIG_INVALID;
import static com.frank.cloud.module.constants.ErrorCodeConstants.EMPLOYEE_FIELD_NOT_VISIBLE;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_EMPLOYEE_ARCHIVE_FIELD_CONFIG_UPDATE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_EMPLOYEE_ARCHIVE_FIELD_CONFIG_UPDATE_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_EMPLOYEE_CONFIG_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_EMPLOYEE_CREATE_FIELD_CONFIG_UPDATE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_EMPLOYEE_CREATE_FIELD_CONFIG_UPDATE_SUCCESS;

@Service
@Validated
public class HrmEmployeeFieldConfigServiceImpl implements HrmEmployeeFieldConfigService {

    @Resource
    private HrmConfigService configService;

    /**
     * 获取新建员工字段配置列表
     *
     * @param entryStatus 员工入职状态
     * @return 新建员工字段配置列表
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
     * 保存新建员工字段配置
     *
     * @param reqVO 保存新建员工字段配置请求
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = HRM_EMPLOYEE_CONFIG_TYPE, subType = HRM_EMPLOYEE_CREATE_FIELD_CONFIG_UPDATE_SUB_TYPE, bizNo = "{{#configType}}", success = HRM_EMPLOYEE_CREATE_FIELD_CONFIG_UPDATE_SUCCESS)
    public void saveEmployeeCreateFieldConfig(HrmEmployeeCreateFieldConfigSaveReqVO reqVO) {
        // 1. 校验字段配置
        Integer configType = getCreateFieldConfigType(reqVO.getEntryStatus());
        Map<String, HrmEmployeeFieldConfigSaveReqVO> fieldConfigMap = validateFieldConfigList(reqVO.getFields());
        for (String name : fieldConfigMap.keySet()) {
            if (HrmEmployeeCreateFieldEnum.valueOfName(name) == null) {
                throw exception(EMPLOYEE_FIELD_CONFIG_INVALID, name);
            }
        }
        HrmEmployeeCreateFieldConfigSaveReqVO oldConfig = new HrmEmployeeCreateFieldConfigSaveReqVO()
                .setEntryStatus(reqVO.getEntryStatus())
                .setFields(BeanUtils.toBean(getEmployeeCreateFieldConfigList(reqVO.getEntryStatus()), HrmEmployeeFieldConfigSaveReqVO.class));

        // 2. 保存字段配置
        List<String> configValues = convertList(HrmEmployeeCreateFieldEnum.values(), field -> {
            HrmEmployeeFieldConfigSaveReqVO fieldConfig = fieldConfigMap.get(field.getName());
            boolean visible = (Boolean.TRUE.equals(field.getVisibleLocked(reqVO.getEntryStatus())) || fieldConfig == null)
                    ? field.getDefaultVisible(reqVO.getEntryStatus()) : Boolean.TRUE.equals(fieldConfig.getVisible());
            return JsonUtils.toJsonString(new HrmEmployeeFieldConfigValueVO(field.getName(), visible, null));
        });
        configService.replaceConfigValueList(configType, configValues);

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("configType", configType);
        LogRecordContext.putVariable("configGroupName", HrmEmployeeEntryStatusEnum.valueOf(reqVO.getEntryStatus()).getName() + "员工新建字段配置");
        LogRecordContext.putVariable(DiffParseFunction.OLD_OBJECT, oldConfig);
    }

    /**
     * 获取员工档案字段配置列表
     *
     * @return 员工档案字段配置列表
     */
    @Override
    @SuppressWarnings("DuplicatedCode")
    public List<HrmEmployeeFieldConfigRespVO> getEmployeeArchiveFieldConfigList() {
        Map<String, HrmEmployeeFieldConfigValueVO> configMap = getFieldConfigMap(HrmConfigTypeEnum.EMPLOYEE_ARCHIVE_FIELD.getType());
        return convertList(HrmEmployeeArchiveFieldEnum.values(), field -> {
            HrmEmployeeFieldConfigValueVO config = configMap.get(field.getName());
            boolean visible = config == null ? field.getDefaultVisible() : Boolean.TRUE.equals(config.getVisible());
            boolean editable = config == null ? field.getDefaultEditable() : Boolean.TRUE.equals(config.getEditable());
            if (BooleanUtil.isFalse(visible) || Boolean.TRUE.equals(field.getEditableLocked())) {
                editable = false;
            }
            return buildFieldConfigRespVO(field.getName(), field.getTitle(), field.getGroupName(), visible)
                    .setEditable(editable).setEditableLocked(field.getEditableLocked());
        });
    }

    /**
     * 保存员工档案字段配置
     *
     * @param reqVO 保存员工档案字段配置请求
     */
    @Override
    @SuppressWarnings("DuplicatedCode")
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = HRM_EMPLOYEE_CONFIG_TYPE, subType = HRM_EMPLOYEE_ARCHIVE_FIELD_CONFIG_UPDATE_SUB_TYPE, bizNo = "{{#configType}}", success = HRM_EMPLOYEE_ARCHIVE_FIELD_CONFIG_UPDATE_SUCCESS)
    public void saveEmployeeArchiveFieldConfig(HrmEmployeeArchiveFieldConfigSaveReqVO reqVO) {
        // 1. 校验字段配置
        Map<String, HrmEmployeeFieldConfigSaveReqVO> fieldConfigMap = validateFieldConfigList(reqVO.getFields());
        for (String name : fieldConfigMap.keySet()) {
            if (HrmEmployeeArchiveFieldEnum.valueOfName(name) == null) {
                throw exception(EMPLOYEE_FIELD_CONFIG_INVALID, name);
            }
        }
        HrmEmployeeArchiveFieldConfigSaveReqVO oldConfig = new HrmEmployeeArchiveFieldConfigSaveReqVO()
                .setFields(BeanUtils.toBean(getEmployeeArchiveFieldConfigList(), HrmEmployeeFieldConfigSaveReqVO.class));

        // 2. 保存字段配置
        List<String> configValues = convertList(HrmEmployeeArchiveFieldEnum.values(), field -> {
            HrmEmployeeFieldConfigSaveReqVO fieldConfig = fieldConfigMap.get(field.getName());
            boolean visible = fieldConfig == null ? field.getDefaultVisible() : Boolean.TRUE.equals(fieldConfig.getVisible());
            boolean editable = fieldConfig == null ? field.getDefaultEditable() : Boolean.TRUE.equals(fieldConfig.getEditable());
            if (BooleanUtil.isFalse(visible) || Boolean.TRUE.equals(field.getEditableLocked())) {
                editable = false;
            }
            return JsonUtils.toJsonString(new HrmEmployeeFieldConfigValueVO(field.getName(), visible, editable));
        });
        configService.replaceConfigValueList(HrmConfigTypeEnum.EMPLOYEE_ARCHIVE_FIELD.getType(), configValues);

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("configType", HrmConfigTypeEnum.EMPLOYEE_ARCHIVE_FIELD.getType());
        LogRecordContext.putVariable(DiffParseFunction.OLD_OBJECT, oldConfig);
    }

    /**
     * 获取员工端可见的档案字段名
     *
     * @return 字段名集合
     */
    @Override
    public Set<String> getVisibleArchiveFieldNames() {
        return convertSet(getEmployeeArchiveFieldConfigList(), HrmEmployeeFieldConfigRespVO::getName, field -> Boolean.TRUE.equals(field.getVisible()));
    }

    /**
     * 获取允许员工编辑的档案字段名
     *
     * @return 字段名集合
     */
    @Override
    public Set<String> getEditableArchiveFieldNames() {
        return convertSet(getEmployeeArchiveFieldConfigList(), HrmEmployeeFieldConfigRespVO::getName, field -> Boolean.TRUE.equals(field.getEditable()));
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

    /**
     * 校验字段配置
     *
     * @param fieldConfigs 字段配置列表
     * @return 字段配置 Map
     */
    private Map<String, HrmEmployeeFieldConfigSaveReqVO> validateFieldConfigList(List<HrmEmployeeFieldConfigSaveReqVO> fieldConfigs) {
        Map<String, HrmEmployeeFieldConfigSaveReqVO> fieldConfigMap = new LinkedHashMap<>();
        for (HrmEmployeeFieldConfigSaveReqVO fieldConfig : fieldConfigs) {
            if (fieldConfigMap.put(fieldConfig.getName(), fieldConfig) != null) {
                throw exception(EMPLOYEE_FIELD_CONFIG_INVALID, fieldConfig.getName());
            }
        }
        return fieldConfigMap;
    }
}
