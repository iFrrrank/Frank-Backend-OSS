package com.frank.cloud.module.fms.service.impl;

import cn.hutool.core.util.ObjUtil;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.enums.FmsVoucherWordPresetEnum;
import com.frank.cloud.module.fms.entity.FmsVoucherWordDO;
import com.frank.cloud.module.fms.entity.vo.FmsVoucherWordSaveReqVO;
import com.frank.cloud.module.fms.mapper.FmsVoucherWordMapper;
import com.frank.cloud.module.fms.service.FmsAccountSetService;
import com.frank.cloud.module.fms.service.FmsClosingSchemeService;
import com.frank.cloud.module.fms.service.FmsVoucherService;
import com.frank.cloud.module.fms.service.FmsVoucherWordService;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.starter.annotation.LogRecord;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.List;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;
import static com.frank.cloud.module.constants.ErrorCodeConstants.VOUCHER_WORD_DEFAULT_NOT_DELETABLE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.VOUCHER_WORD_DEFAULT_REQUIRED;
import static com.frank.cloud.module.constants.ErrorCodeConstants.VOUCHER_WORD_IN_USE_BY_CLOSING_SCHEME_NOT_DELETABLE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.VOUCHER_WORD_IN_USE_NOT_DELETABLE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.VOUCHER_WORD_IN_USE_NOT_EDITABLE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.VOUCHER_WORD_NAME_DUPLICATE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.VOUCHER_WORD_NOT_EXISTS;
import static com.frank.cloud.module.constants.LogRecordConstants.FMS_VOUCHER_WORD_CREATE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.FMS_VOUCHER_WORD_CREATE_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.FMS_VOUCHER_WORD_DELETE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.FMS_VOUCHER_WORD_DELETE_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.FMS_VOUCHER_WORD_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.FMS_VOUCHER_WORD_UPDATE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.FMS_VOUCHER_WORD_UPDATE_SUCCESS;

@Service
@Validated
public class FmsVoucherWordServiceImpl implements FmsVoucherWordService {

    @Resource
    private FmsVoucherWordMapper voucherWordMapper;

    @Resource
    private FmsAccountSetService accountSetService;

    @Resource
    @Lazy
    private FmsVoucherService voucherService;

    @Resource
    @Lazy
    private FmsClosingSchemeService closingSchemeService;

    /**
     * 创建凭证字
     *
     * @param createReqVO 创建凭证字请求
     * @param userId      当前用户 Id
     * @return 凭证字 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = FMS_VOUCHER_WORD_TYPE, subType = FMS_VOUCHER_WORD_CREATE_SUB_TYPE, bizNo = "{{#voucherWordId}}", success = FMS_VOUCHER_WORD_CREATE_SUCCESS)
    public Long createVoucherWord(FmsVoucherWordSaveReqVO createReqVO, Long userId) {
        // 1.1 校验账套写权限
        accountSetService.validateAccountSetWritePermission(createReqVO.getAccountSetId(), userId);
        // 1.2 校验凭证字名称唯一
        validateVoucherWordNameUnique(null, createReqVO.getAccountSetId(), createReqVO.getName());
        // 1.3 确定默认状态，并清除原默认凭证字
        FmsVoucherWordDO defaultVoucherWord = voucherWordMapper.selectDefaultByAccountSetId(createReqVO.getAccountSetId());
        boolean defaultStatus = Boolean.TRUE.equals(createReqVO.getDefaultStatus()) || defaultVoucherWord == null;
        if (defaultStatus && defaultVoucherWord != null) {
            voucherWordMapper.updateById(new FmsVoucherWordDO().setId(defaultVoucherWord.getId()).setDefaultStatus(false));
        }

        // 2. 创建凭证字
        FmsVoucherWordDO lastVoucherWord = voucherWordMapper.selectLastByAccountSetId(createReqVO.getAccountSetId());
        FmsVoucherWordDO voucherWord = BeanUtils.toBean(createReqVO, FmsVoucherWordDO.class)
                .setId(null).setDefaultStatus(defaultStatus)
                .setSort(lastVoucherWord == null ? 1 : lastVoucherWord.getSort() + 1);
        voucherWordMapper.insert(voucherWord);

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("voucherWordId", voucherWord.getId());
        return voucherWord.getId();
    }

    /**
     * 修改凭证字
     *
     * @param updateReqVO 修改凭证字请求
     * @param userId      当前用户 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = FMS_VOUCHER_WORD_TYPE, subType = FMS_VOUCHER_WORD_UPDATE_SUB_TYPE, bizNo = "{{#updateReqVO.id}}", success = FMS_VOUCHER_WORD_UPDATE_SUCCESS)
    public void updateVoucherWord(FmsVoucherWordSaveReqVO updateReqVO, Long userId) {
        // 1.1 校验账套写权限
        accountSetService.validateAccountSetWritePermission(updateReqVO.getAccountSetId(), userId);
        // 1.2 校验凭证字存在、使用状态和名称唯一
        FmsVoucherWordDO voucherWord = validateVoucherWordExists(updateReqVO.getAccountSetId(), updateReqVO.getId());
        boolean contentChanged = ObjUtil.notEqual(voucherWord.getName(), updateReqVO.getName()) || ObjUtil.notEqual(voucherWord.getPrintTitle(), updateReqVO.getPrintTitle());
        if (contentChanged && voucherService.getVoucherCountByVoucherWordId(updateReqVO.getAccountSetId(), voucherWord.getId()) > 0) {
            throw exception(VOUCHER_WORD_IN_USE_NOT_EDITABLE);
        }
        validateVoucherWordNameUnique(voucherWord.getId(), updateReqVO.getAccountSetId(), updateReqVO.getName());

        // 1.3 校验并切换默认凭证字
        if (Boolean.TRUE.equals(voucherWord.getDefaultStatus()) && Boolean.FALSE.equals(updateReqVO.getDefaultStatus())) {
            throw exception(VOUCHER_WORD_DEFAULT_REQUIRED);
        }
        if (Boolean.TRUE.equals(updateReqVO.getDefaultStatus())) {
            FmsVoucherWordDO defaultVoucherWord = voucherWordMapper.selectDefaultByAccountSetId(updateReqVO.getAccountSetId());
            if (defaultVoucherWord != null && ObjUtil.notEqual(defaultVoucherWord.getId(), voucherWord.getId())) {
                voucherWordMapper.updateById(new FmsVoucherWordDO().setId(defaultVoucherWord.getId()).setDefaultStatus(false));
            }
        }

        // 2. 更新凭证字
        voucherWordMapper.updateById(new FmsVoucherWordDO().setId(voucherWord.getId())
                .setName(updateReqVO.getName()).setPrintTitle(updateReqVO.getPrintTitle())
                .setDefaultStatus(updateReqVO.getDefaultStatus()));
    }

    /**
     * 删除凭证字
     *
     * @param accountSetId 账套 Id
     * @param id           凭证字 Id
     * @param userId       当前用户 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = FMS_VOUCHER_WORD_TYPE, subType = FMS_VOUCHER_WORD_DELETE_SUB_TYPE, bizNo = "{{#id}}", success = FMS_VOUCHER_WORD_DELETE_SUCCESS)
    public void deleteVoucherWord(Long accountSetId, Long id, Long userId) {
        // 1.1 校验账套写权限
        accountSetService.validateAccountSetWritePermission(accountSetId, userId);
        // 1.2 校验凭证字存在且不是默认凭证字
        FmsVoucherWordDO voucherWord = validateVoucherWordExists(accountSetId, id);
        if (Boolean.TRUE.equals(voucherWord.getDefaultStatus())) {
            throw exception(VOUCHER_WORD_DEFAULT_NOT_DELETABLE);
        }
        // 1.3 校验凭证字未被凭证使用
        Long voucherCount = voucherService.getVoucherCountByVoucherWordId(accountSetId, id);
        if (voucherCount > 0) {
            throw exception(VOUCHER_WORD_IN_USE_NOT_DELETABLE, voucherCount);
        }
        // 1.4 校验凭证字未被结账方案使用
        Long closingSchemeCount = closingSchemeService.getClosingSchemeCountByVoucherWordId(accountSetId, id);
        if (closingSchemeCount > 0) {
            throw exception(VOUCHER_WORD_IN_USE_BY_CLOSING_SCHEME_NOT_DELETABLE, closingSchemeCount);
        }

        // 2. 删除凭证字
        voucherWordMapper.deleteById(id);

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("voucherWord", voucherWord);
    }

    /**
     * 初始化账套默认凭证字
     *
     * @param accountSetId 账套 Id
     */
    @Override
    public void initializeDefaultVoucherWords(Long accountSetId) {
        List<FmsVoucherWordDO> list = convertList(FmsVoucherWordPresetEnum.values(), preset ->
                new FmsVoucherWordDO().setAccountSetId(accountSetId).setName(preset.getName())
                        .setPrintTitle(preset.getPrintTitle()).setDefaultStatus(preset.getDefaultStatus())
                        .setSort(preset.getSort()));
        voucherWordMapper.insertBatch(list);
    }

    /**
     * 获取账套凭证字列表
     *
     * @param accountSetId 账套 Id
     * @return 凭证字列表
     */
    @Override
    public List<FmsVoucherWordDO> getVoucherWordList(Long accountSetId) {
        return voucherWordMapper.selectListByAccountSetId(accountSetId);
    }

    /**
     * 获取账套凭证字列表
     *
     * @param accountSetId 账套 Id
     * @param userId       当前用户 Id
     * @return 凭证字列表
     */
    @Override
    public List<FmsVoucherWordDO> getVoucherWordList(Long accountSetId, Long userId) {
        // 1. 校验账套读权限
        accountSetService.validateAccountSetReadPermission(accountSetId, userId);

        // 2. 查询凭证字列表
        return getVoucherWordList(accountSetId);
    }

    /**
     * 校验并获取凭证字
     *
     * @param accountSetId 账套 Id
     * @param id           凭证字 Id
     * @return 凭证字
     */
    @Override
    public FmsVoucherWordDO validateVoucherWordExists(Long accountSetId, Long id) {
        FmsVoucherWordDO voucherWord = voucherWordMapper.selectById(id);
        if (voucherWord == null || ObjUtil.notEqual(voucherWord.getAccountSetId(), accountSetId)) {
            throw exception(VOUCHER_WORD_NOT_EXISTS);
        }
        return voucherWord;
    }

    /**
     * 校验VoucherWordName唯一性
     *
     * @param id           凭证字 Id
     * @param accountSetId 账套 Id
     * @param name         name
     */
    private void validateVoucherWordNameUnique(Long id, Long accountSetId, String name) {
        FmsVoucherWordDO voucherWord = voucherWordMapper.selectByAccountSetIdAndName(accountSetId, name);
        if (voucherWord != null && ObjUtil.notEqual(voucherWord.getId(), id)) {
            throw exception(VOUCHER_WORD_NAME_DUPLICATE);
        }
    }
}
