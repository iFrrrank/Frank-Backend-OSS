package com.frank.cloud.module.fms.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjUtil;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.enums.FmsAuxiliaryTypeEnum;
import com.frank.cloud.module.fms.entity.FmsAuxiliaryTypeDO;
import com.frank.cloud.module.fms.entity.vo.FmsAuxiliaryTypeSaveReqVO;
import com.frank.cloud.module.fms.mapper.FmsAuxiliaryTypeMapper;
import com.frank.cloud.module.fms.service.FmsAccountSetService;
import com.frank.cloud.module.fms.service.FmsAuxiliaryItemService;
import com.frank.cloud.module.fms.service.FmsAuxiliaryTypeService;
import com.frank.cloud.module.fms.service.FmsInitialBalanceService;
import com.frank.cloud.module.fms.service.FmsSubjectService;
import com.frank.cloud.module.fms.service.FmsVoucherService;
import com.frank.cloud.module.fms.service.FmsVoucherTemplateService;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.starter.annotation.LogRecord;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;
import static com.frank.cloud.module.constants.ErrorCodeConstants.AUXILIARY_TYPE_HAS_ITEM;
import static com.frank.cloud.module.constants.ErrorCodeConstants.AUXILIARY_TYPE_INITIAL_BALANCE_IN_USE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.AUXILIARY_TYPE_NAME_DUPLICATE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.AUXILIARY_TYPE_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.AUXILIARY_TYPE_SUBJECT_IN_USE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.AUXILIARY_TYPE_SYSTEM_NOT_EDITABLE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.AUXILIARY_TYPE_VOUCHER_IN_USE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.AUXILIARY_TYPE_VOUCHER_TEMPLATE_IN_USE;
import static com.frank.cloud.module.constants.LogRecordConstants.FMS_AUXILIARY_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.FMS_AUXILIARY_TYPE_CREATE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.FMS_AUXILIARY_TYPE_CREATE_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.FMS_AUXILIARY_TYPE_DELETE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.FMS_AUXILIARY_TYPE_DELETE_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.FMS_AUXILIARY_TYPE_UPDATE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.FMS_AUXILIARY_TYPE_UPDATE_SUCCESS;

@Service
@Validated
public class FmsAuxiliaryTypeServiceImpl implements FmsAuxiliaryTypeService {

    @Resource
    private FmsAuxiliaryTypeMapper auxiliaryTypeMapper;

    @Resource
    @Lazy
    private FmsAuxiliaryItemService auxiliaryItemService;

    @Resource
    private FmsAccountSetService accountSetService;

    @Resource
    @Lazy
    private FmsSubjectService subjectService;

    @Resource
    @Lazy
    private FmsVoucherService voucherService;

    @Resource
    @Lazy
    private FmsVoucherTemplateService voucherTemplateService;

    @Resource
    @Lazy
    private FmsInitialBalanceService initialBalanceService;

    /**
     * 初始化系统预置辅助核算类别
     *
     * @param accountSetId 账套 Id
     */
    @Override
    public void initializeDefaultTypes(Long accountSetId) {
        List<FmsAuxiliaryTypeDO> auxiliaryTypes = convertList(FmsAuxiliaryTypeEnum.SYSTEM_PRESET_TYPES,
                type -> new FmsAuxiliaryTypeDO().setName(type.getName()).setSystemPreset(true)
                        .setAccountSetId(accountSetId).setType(type.getType()));
        auxiliaryTypeMapper.insertBatch(auxiliaryTypes);
    }

    /**
     * 创建辅助核算类别
     *
     * @param createReqVO 创建辅助核算类别请求
     * @param userId      当前用户 Id
     * @return 辅助核算类别 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = FMS_AUXILIARY_TYPE, subType = FMS_AUXILIARY_TYPE_CREATE_SUB_TYPE, bizNo = "{{#auxiliaryTypeId}}", success = FMS_AUXILIARY_TYPE_CREATE_SUCCESS)
    public Long createAuxiliaryType(FmsAuxiliaryTypeSaveReqVO createReqVO, Long userId) {
        // 1.1 校验账套写权限
        accountSetService.validateAccountSetWritePermission(createReqVO.getAccountSetId(), userId);
        // 1.2 校验名称唯一
        validateAuxiliaryTypeNameUnique(null, createReqVO.getAccountSetId(), createReqVO.getName());

        // 2. 创建自定义辅助核算类别
        FmsAuxiliaryTypeDO auxiliaryType = BeanUtils.toBean(createReqVO, FmsAuxiliaryTypeDO.class)
                .setId(null).setSystemPreset(false).setType(FmsAuxiliaryTypeEnum.CUSTOM.getType());
        auxiliaryTypeMapper.insert(auxiliaryType);

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("auxiliaryTypeId", auxiliaryType.getId());
        return auxiliaryType.getId();
    }

    /**
     * 更新辅助核算类别
     *
     * @param updateReqVO 更新辅助核算类别请求
     * @param userId      当前用户 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = FMS_AUXILIARY_TYPE, subType = FMS_AUXILIARY_TYPE_UPDATE_SUB_TYPE, bizNo = "{{#updateReqVO.id}}", success = FMS_AUXILIARY_TYPE_UPDATE_SUCCESS)
    public void updateAuxiliaryType(FmsAuxiliaryTypeSaveReqVO updateReqVO, Long userId) {
        // 1.1 校验账套写权限
        accountSetService.validateAccountSetWritePermission(updateReqVO.getAccountSetId(), userId);
        // 1.2 校验辅助核算类别
        FmsAuxiliaryTypeDO auxiliaryType = validateAuxiliaryTypeExists(updateReqVO.getAccountSetId(), updateReqVO.getId());
        validateCustomAuxiliaryType(auxiliaryType);
        // 1.3 校验名称唯一
        validateAuxiliaryTypeNameUnique(auxiliaryType.getId(), updateReqVO.getAccountSetId(), updateReqVO.getName());

        // 2. 更新辅助核算类别
        auxiliaryTypeMapper.updateById(new FmsAuxiliaryTypeDO().setId(auxiliaryType.getId()).setName(updateReqVO.getName()));
    }

    /**
     * 删除辅助核算类别
     *
     * @param accountSetId 账套 Id
     * @param id           Id
     * @param userId       当前用户 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = FMS_AUXILIARY_TYPE, subType = FMS_AUXILIARY_TYPE_DELETE_SUB_TYPE, bizNo = "{{#id}}", success = FMS_AUXILIARY_TYPE_DELETE_SUCCESS)
    public void deleteAuxiliaryType(Long accountSetId, Long id, Long userId) {
        // 1.1 校验账套写权限
        accountSetService.validateAccountSetWritePermission(accountSetId, userId);
        // 1.2 校验辅助核算类别
        FmsAuxiliaryTypeDO auxiliaryType = validateAuxiliaryTypeExists(accountSetId, id);
        validateCustomAuxiliaryType(auxiliaryType);
        // 1.3 校验辅助核算类别未被业务引用
        // 1.3.1 校验辅助核算类别下没有项目
        Long auxiliaryItemCount = auxiliaryItemService.getAuxiliaryItemCountByAuxiliaryTypeId(accountSetId, id);
        if (auxiliaryItemCount > 0) {
            throw exception(AUXILIARY_TYPE_HAS_ITEM, auxiliaryItemCount);
        }
        // 1.3.2 校验辅助核算类别未被科目使用
        Long subjectCount = subjectService.getSubjectCountByAuxiliaryTypeId(accountSetId, id);
        if (subjectCount > 0) {
            throw exception(AUXILIARY_TYPE_SUBJECT_IN_USE, subjectCount);
        }
        // 1.3.3 校验辅助核算类别未被凭证使用
        Long voucherEntryCount = voucherService.getVoucherEntryCountByAuxiliaryTypeId(accountSetId, id);
        if (voucherEntryCount > 0) {
            throw exception(AUXILIARY_TYPE_VOUCHER_IN_USE, voucherEntryCount);
        }
        // 1.3.4 校验辅助核算类别未被凭证模板使用
        Long voucherTemplateCount = voucherTemplateService.getVoucherTemplateCountByAuxiliaryTypeId(accountSetId, id);
        if (voucherTemplateCount > 0) {
            throw exception(AUXILIARY_TYPE_VOUCHER_TEMPLATE_IN_USE, voucherTemplateCount);
        }
        // 1.3.5 校验辅助核算类别未被初始余额使用
        Long initialBalanceCount = initialBalanceService.getInitialBalanceCountByAuxiliaryTypeId(accountSetId, id);
        if (initialBalanceCount > 0) {
            throw exception(AUXILIARY_TYPE_INITIAL_BALANCE_IN_USE, initialBalanceCount);
        }

        // 2. 删除辅助核算类别
        auxiliaryTypeMapper.deleteById(id);

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("auxiliaryType", auxiliaryType);
    }

    /**
     * 获取辅助核算类别
     *
     * @param accountSetId 账套 Id
     * @param id           辅助核算类别 Id
     * @param userId       当前用户 Id
     * @return 辅助核算类别
     */
    @Override
    public FmsAuxiliaryTypeDO getAuxiliaryType(Long accountSetId, Long id, Long userId) {
        // 1. 校验账套读权限
        accountSetService.validateAccountSetReadPermission(accountSetId, userId);

        // 2. 查询并校验辅助核算类别
        return validateAuxiliaryTypeExists(accountSetId, id);
    }

    /**
     * 获取辅助核算类别列表
     *
     * @param accountSetId 账套 Id
     * @param userId       当前用户 Id
     * @return 辅助核算类别列表
     */
    @Override
    public List<FmsAuxiliaryTypeDO> getAuxiliaryTypeList(Long accountSetId, Long userId) {
        // 1. 校验账套读权限
        accountSetService.validateAccountSetReadPermission(accountSetId, userId);

        // 2. 查询辅助核算类别
        return auxiliaryTypeMapper.selectListByAccountSetId(accountSetId);
    }

    /**
     * 获取辅助核算类别列表
     *
     * @param accountSetId 辅助核算类别 Ids
     * @return 辅助核算类别列表
     */
    @Override
    public List<FmsAuxiliaryTypeDO> getAuxiliaryTypeList(Long accountSetId) {
        return auxiliaryTypeMapper.selectListByAccountSetId(accountSetId);
    }

    /**
     * 获取辅助核算类别列表
     *
     * @param ids 辅助核算类别 Ids
     * @return 辅助核算类别列表
     */
    @Override
    public List<FmsAuxiliaryTypeDO> getAuxiliaryTypeList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return Collections.emptyList();
        }
        return auxiliaryTypeMapper.selectByIds(ids);
    }

    /**
     * 校验并获取辅助核算类别列表
     *
     * @param ids 辅助核算类别 Ids
     * @return 辅助核算类别列表
     */
    @Override
    public List<FmsAuxiliaryTypeDO> validateAuxiliaryTypeList(Collection<Long> ids) {
        List<FmsAuxiliaryTypeDO> types = getAuxiliaryTypeList(ids);
        if (types.size() != CollUtil.size(ids)) {
            throw exception(AUXILIARY_TYPE_NOT_EXISTS);
        }
        return types;
    }

    /**
     * 校验并获取辅助核算类别列表
     *
     * @param accountSetId 账套 Id
     * @param ids          辅助核算类别 Ids
     * @return 辅助核算类别列表
     */
    @Override
    public List<FmsAuxiliaryTypeDO> validateAuxiliaryTypeList(Long accountSetId, Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return Collections.emptyList();
        }
        List<FmsAuxiliaryTypeDO> types = auxiliaryTypeMapper.selectListByIdsAndAccountSetId(ids, accountSetId);
        if (types.size() != CollUtil.distinct(ids).size()) {
            throw exception(AUXILIARY_TYPE_NOT_EXISTS);
        }
        return types;
    }

    /**
     * 校验AuxiliaryType是否存在
     *
     * @param accountSetId 账套 Id
     * @param id           辅助核算类别 Id
     * @return 辅助核算类别实体
     */
    private FmsAuxiliaryTypeDO validateAuxiliaryTypeExists(Long accountSetId, Long id) {
        FmsAuxiliaryTypeDO auxiliaryType = auxiliaryTypeMapper.selectById(id);
        if (auxiliaryType == null || ObjUtil.notEqual(auxiliaryType.getAccountSetId(), accountSetId)) {
            throw exception(AUXILIARY_TYPE_NOT_EXISTS);
        }
        return auxiliaryType;
    }

    /**
     * 校验AuxiliaryTypeName唯一性
     *
     * @param id           辅助核算类别 Id
     * @param accountSetId 账套 Id
     * @param name         name
     */
    private void validateAuxiliaryTypeNameUnique(Long id, Long accountSetId, String name) {
        FmsAuxiliaryTypeDO auxiliaryType = auxiliaryTypeMapper.selectByAccountSetIdAndName(accountSetId, name);
        if (auxiliaryType != null && ObjUtil.notEqual(auxiliaryType.getId(), id)) {
            throw exception(AUXILIARY_TYPE_NAME_DUPLICATE);
        }
    }

    /**
     * 校验CustomAuxiliaryType
     *
     * @param auxiliaryType auxiliaryType
     */
    private void validateCustomAuxiliaryType(FmsAuxiliaryTypeDO auxiliaryType) {
        if (Boolean.TRUE.equals(auxiliaryType.getSystemPreset())) {
            throw exception(AUXILIARY_TYPE_SYSTEM_NOT_EDITABLE);
        }
    }
}
