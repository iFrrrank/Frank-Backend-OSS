package com.frank.cloud.module.fms.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjUtil;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.enums.FmsCurrencyPresetEnum;
import com.frank.cloud.module.fms.entity.FmsCurrencyDO;
import com.frank.cloud.module.fms.entity.vo.FmsCurrencySaveReqVO;
import com.frank.cloud.module.fms.mapper.FmsCurrencyMapper;
import com.frank.cloud.module.fms.service.FmsAccountSetService;
import com.frank.cloud.module.fms.service.FmsCurrencyService;
import com.frank.cloud.module.fms.service.FmsSubjectService;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.starter.annotation.LogRecord;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CURRENCY_CODE_DUPLICATE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CURRENCY_IN_USE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CURRENCY_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CURRENCY_STANDARD_NOT_DELETABLE;
import static com.frank.cloud.module.constants.LogRecordConstants.FMS_CURRENCY_CREATE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.FMS_CURRENCY_CREATE_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.FMS_CURRENCY_DELETE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.FMS_CURRENCY_DELETE_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.FMS_CURRENCY_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.FMS_CURRENCY_UPDATE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.FMS_CURRENCY_UPDATE_SUCCESS;

@Service
@Validated
public class FmsCurrencyServiceImpl implements FmsCurrencyService {

    @Resource
    private FmsCurrencyMapper currencyMapper;

    @Resource
    private FmsAccountSetService accountSetService;

    @Resource
    @Lazy
    private FmsSubjectService subjectService;

    /**
     * 初始化本位币
     *
     * @param accountSetId   账套 Id
     * @param presetCurrency 预置币别
     * @return 本位币
     */
    @Override
    public FmsCurrencyDO initializeStandardCurrency(Long accountSetId, FmsCurrencyPresetEnum presetCurrency) {
        FmsCurrencyDO currency = new FmsCurrencyDO().setAccountSetId(accountSetId)
                .setCode(presetCurrency.getCode()).setName(presetCurrency.getName())
                .setExchangeRate(presetCurrency.getExchangeRate()).setStandard(true);
        currencyMapper.insert(currency);
        return currency;
    }

    /**
     * 创建币别
     *
     * @param createReqVO 创建币别请求
     * @param userId      用户 Id
     * @return 币别 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = FMS_CURRENCY_TYPE, subType = FMS_CURRENCY_CREATE_SUB_TYPE, bizNo = "{{#currencyId}}", success = FMS_CURRENCY_CREATE_SUCCESS)
    public Long createCurrency(FmsCurrencySaveReqVO createReqVO, Long userId) {
        // 1.1 校验账套写权限
        accountSetService.validateAccountSetWritePermission(createReqVO.getAccountSetId(), userId);
        // 1.2 校验币别编码唯一
        validateCurrencyCodeUnique(null, createReqVO.getAccountSetId(), createReqVO.getCode());

        // 2. 创建币别
        FmsCurrencyDO currency = BeanUtils.toBean(createReqVO, FmsCurrencyDO.class).setId(null).setStandard(false);
        currencyMapper.insert(currency);

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("currencyId", currency.getId());
        return currency.getId();
    }

    /**
     * 更新币别
     *
     * @param updateReqVO 更新币别请求
     * @param userId      用户 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = FMS_CURRENCY_TYPE, subType = FMS_CURRENCY_UPDATE_SUB_TYPE, bizNo = "{{#updateReqVO.id}}", success = FMS_CURRENCY_UPDATE_SUCCESS)
    public void updateCurrency(FmsCurrencySaveReqVO updateReqVO, Long userId) {
        // 1.1 校验账套写权限
        accountSetService.validateAccountSetWritePermission(updateReqVO.getAccountSetId(), userId);
        // 1.2 校验币别
        FmsCurrencyDO currency = validateCurrencyExists(updateReqVO.getAccountSetId(), updateReqVO.getId());
        if (Boolean.TRUE.equals(currency.getStandard())) {
            updateReqVO.setCode(currency.getCode());
        }
        // 1.3 校验币别编码唯一
        validateCurrencyCodeUnique(currency.getId(), updateReqVO.getAccountSetId(), updateReqVO.getCode());

        // 2. 更新币别
        if (Boolean.TRUE.equals(currency.getStandard())) {
            updateReqVO.setExchangeRate(BigDecimal.ONE);
        }
        currencyMapper.updateById(BeanUtils.toBean(updateReqVO, FmsCurrencyDO.class));
    }

    /**
     * 删除币别
     *
     * @param accountSetId 账套 Id
     * @param id           币别 Id
     * @param userId       用户 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = FMS_CURRENCY_TYPE, subType = FMS_CURRENCY_DELETE_SUB_TYPE, bizNo = "{{#id}}", success = FMS_CURRENCY_DELETE_SUCCESS)
    public void deleteCurrency(Long accountSetId, Long id, Long userId) {
        // 1.1 校验账套写权限
        accountSetService.validateAccountSetWritePermission(accountSetId, userId);
        // 1.2 校验币别存在且不是本位币
        FmsCurrencyDO currency = validateCurrencyExists(accountSetId, id);
        if (Boolean.TRUE.equals(currency.getStandard())) {
            throw exception(CURRENCY_STANDARD_NOT_DELETABLE);
        }
        // 1.3 校验币别未被科目使用
        if (subjectService.getSubjectCountByCurrencyId(accountSetId, id) > 0) {
            throw exception(CURRENCY_IN_USE);
        }

        // 2. 删除币别
        currencyMapper.deleteById(id);

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("currency", currency);
    }

    /**
     * 获取币别列表
     *
     * @param accountSetId 账套 Id
     * @param userId       用户 Id
     * @return 币别列表
     */
    @Override
    public List<FmsCurrencyDO> getCurrencyList(Long accountSetId, Long userId) {
        // 1. 校验账套读权限
        accountSetService.validateAccountSetReadPermission(accountSetId, userId);

        // 2. 查询币别列表
        return currencyMapper.selectListByAccountSetId(accountSetId);
    }

    /**
     * 获取币别
     *
     * @param accountSetId 账套 Id
     * @param id           币别 Id
     * @param userId       用户 Id
     * @return 币别
     */
    @Override
    public FmsCurrencyDO getCurrency(Long accountSetId, Long id, Long userId) {
        // 1. 校验账套读权限
        accountSetService.validateAccountSetReadPermission(accountSetId, userId);

        // 2. 查询并校验币别
        return validateCurrencyExists(accountSetId, id);
    }

    /**
     * 校验并获取币别列表
     *
     * @param accountSetId 账套 Id
     * @param ids          币别 Ids
     * @return 币别列表
     */
    @Override
    public List<FmsCurrencyDO> validateCurrencyList(Long accountSetId, List<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return Collections.emptyList();
        }
        List<FmsCurrencyDO> currencies = currencyMapper.selectListByIdsAndAccountSetId(ids, accountSetId);
        if (currencies.size() != ids.size()) {
            throw exception(CURRENCY_NOT_EXISTS);
        }
        return currencies;
    }

    /**
     * 校验Currency是否存在
     *
     * @param accountSetId 账套 Id
     * @param id           币别 Id
     * @return 币别实体
     */
    private FmsCurrencyDO validateCurrencyExists(Long accountSetId, Long id) {
        FmsCurrencyDO currency = currencyMapper.selectByIdAndAccountSetId(id, accountSetId);
        if (currency == null) {
            throw exception(CURRENCY_NOT_EXISTS);
        }
        return currency;
    }

    /**
     * 校验CurrencyCode唯一性
     *
     * @param id           币别 Id
     * @param accountSetId 账套 Id
     * @param code         code
     */
    private void validateCurrencyCodeUnique(Long id, Long accountSetId, String code) {
        FmsCurrencyDO currency = currencyMapper.selectByAccountSetIdAndCode(accountSetId, code);
        if (currency != null && ObjUtil.notEqual(currency.getId(), id)) {
            throw exception(CURRENCY_CODE_DUPLICATE);
        }
    }
}
