package com.frank.cloud.module.fms.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.io.IoUtil;
import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.framework.common.util.json.JsonUtils;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.fms.entity.FmsFinanceIndicatorDO;
import com.frank.cloud.module.fms.entity.FmsSubjectDO;
import com.frank.cloud.module.fms.entity.vo.FmsFinanceIndicatorSaveReqVO;
import com.frank.cloud.module.fms.mapper.FmsFinanceIndicatorMapper;
import com.frank.cloud.module.fms.service.FmsAccountSetService;
import com.frank.cloud.module.fms.service.FmsFinanceIndicatorService;
import com.frank.cloud.module.fms.service.FmsReportCommonService;
import com.frank.cloud.module.fms.service.FmsSubjectService;
import lombok.Data;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.io.InputStream;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;
import static com.frank.cloud.module.constants.ErrorCodeConstants.HOME_METRIC_INVALID;

@Service
@Validated
public class FmsFinanceIndicatorServiceImpl implements FmsFinanceIndicatorService {

    /**
     * 行次公式格式，例如 {@code L1+L2-L3}
     */
    private static final Pattern LINE_FORMULA_PATTERN = Pattern.compile("[+-]?L\\d+(?:[+-]L\\d+)*");

    private static final String PRESET_RESOURCE = "fms/config/finance-indicator-presets.json";

    @Resource
    private FmsFinanceIndicatorMapper financeIndicatorMapper;

    @Resource
    private FmsAccountSetService accountSetService;

    @Resource
    private FmsSubjectService subjectService;

    @Resource
    private FmsReportCommonService reportCommonService;

    /**
     * 创建首页财务指标
     *
     * @param reqVO  创建首页财务指标请求
     * @param userId 当前用户 Id
     * @return 指标 Id
     */
    @Override
    public Long createFinanceIndicator(FmsFinanceIndicatorSaveReqVO reqVO, Long userId) {
        // 1.1 校验账套写权限
        accountSetService.validateAccountSetWritePermission(reqVO.getAccountSetId(), userId);
        // 1.2 校验指标公式
        validateSaveReq(reqVO);
        // 1.3 校验指标编码唯一
        validateCodeUnique(reqVO.getAccountSetId(), null, reqVO.getCode());

        // 2. 创建财务指标
        FmsFinanceIndicatorDO indicator = BeanUtils.toBean(reqVO, FmsFinanceIndicatorDO.class).setId(null).setFormula(bindFormula(reqVO.getAccountSetId(), normalizeFormula(reqVO.getFormula()), userId));
        financeIndicatorMapper.insert(indicator);
        return indicator.getId();
    }

    /**
     * 更新首页财务指标
     *
     * @param reqVO  更新首页财务指标请求
     * @param userId 当前用户 Id
     */
    @Override
    public void updateFinanceIndicator(FmsFinanceIndicatorSaveReqVO reqVO, Long userId) {
        // 1.1 校验账套写权限
        accountSetService.validateAccountSetWritePermission(reqVO.getAccountSetId(), userId);
        // 1.2 校验财务指标存在
        validateFinanceIndicatorExists(reqVO.getAccountSetId(), reqVO.getId());
        // 1.3 校验指标公式
        validateSaveReq(reqVO);
        // 1.4 校验指标编码唯一
        validateCodeUnique(reqVO.getAccountSetId(), reqVO.getId(), reqVO.getCode());

        // 2. 更新指标
        financeIndicatorMapper.updateById(BeanUtils.toBean(reqVO, FmsFinanceIndicatorDO.class)
                .setFormula(bindFormula(reqVO.getAccountSetId(), normalizeFormula(reqVO.getFormula()), userId)));
    }

    /**
     * 删除首页财务指标
     *
     * @param accountSetId 账套 Id
     * @param id           指标Id
     * @param userId       当前用户 Id
     */
    @Override
    public void deleteFinanceIndicator(Long accountSetId, Long id, Long userId) {
        // 1.1 校验账套写权限
        accountSetService.validateAccountSetWritePermission(accountSetId, userId);
        // 1.2 校验财务指标存在
        validateFinanceIndicatorExists(accountSetId, id);

        // 2. 删除指标
        financeIndicatorMapper.deleteById(id);
    }

    /**
     * 获取首页财务指标列表
     *
     * @param accountSetId 账套 Id
     * @param userId       当前用户 Id
     * @return 财务指标列表
     */
    @Override
    public List<FmsFinanceIndicatorDO> getFinanceIndicatorList(Long accountSetId, Long userId) {
        // 1. 校验账套读权限
        accountSetService.validateAccountSetReadPermission(accountSetId, userId);
        // 2. 查询首页财务指标
        return financeIndicatorMapper.selectListByAccountSetId(accountSetId);
    }

    /**
     * 获取首页财务指标
     *
     * @param accountSetId 账套 Id
     * @param id           指标Id
     * @param userId       当前用户 Id
     * @return 财务指标
     */
    @Override
    public FmsFinanceIndicatorDO getFinanceIndicator(Long accountSetId, Long id, Long userId) {
        // 1. 校验账套读权限
        accountSetService.validateAccountSetReadPermission(accountSetId, userId);

        // 2. 查询并校验财务指标
        return validateFinanceIndicatorExists(accountSetId, id);
    }

    /**
     * 获取已启用的首页财务指标列表
     *
     * @param accountSetId 账套 Id
     * @param userId       当前用户 Id
     * @return 已启用的财务指标列表
     */
    @Override
    public List<FmsFinanceIndicatorDO> getEnabledFinanceIndicatorList(Long accountSetId, Long userId) {
        // 1. 校验账套读权限
        accountSetService.validateAccountSetReadPermission(accountSetId, userId);
        // 2. 查询已启用的首页财务指标
        return financeIndicatorMapper.selectListByAccountSetIdAndStatus(accountSetId, CommonStatusEnum.ENABLE.getStatus());
    }

    /**
     * 校验FinanceIndicator是否存在
     *
     * @param accountSetId 账套 Id
     * @param id           财务指标 Id
     * @return 财务指标实体
     */
    private FmsFinanceIndicatorDO validateFinanceIndicatorExists(Long accountSetId, Long id) {
        FmsFinanceIndicatorDO indicator = financeIndicatorMapper.selectByIdAndAccountSetId(id, accountSetId);
        if (indicator == null) {
            throw exception(HOME_METRIC_INVALID);
        }
        return indicator;
    }

    /**
     * 初始化账套的默认首页财务指标
     *
     * @param accountSetId 账套 Id
     * @param userId       当前用户 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void initializeDefaultFinanceIndicators(Long accountSetId, Long userId) {
        // 1.1 校验账套写权限
        accountSetService.validateAccountSetWritePermission(accountSetId, userId);
        // 1.2 校验财务指标尚未初始化
        if (CollUtil.isNotEmpty(financeIndicatorMapper.selectListByAccountSetId(accountSetId))) {
            return;
        }

        // 2. 加载预置配置并绑定当前账套科目
        List<Preset> presets = loadPresetList();
        List<FmsSubjectDO> subjects = subjectService.getSubjectList(accountSetId, null, userId);
        Map<String, FmsSubjectDO> subjectMap = convertMap(subjects, FmsSubjectDO::getCode);
        financeIndicatorMapper.insertBatch(convertList(presets, preset -> new FmsFinanceIndicatorDO()
                .setAccountSetId(accountSetId).setCode(preset.getCode()).setName(preset.getName())
                .setType(preset.getType()).setFormula(bindFormula(normalizeFormula(preset.getFormula()), subjectMap))
                .setSort(preset.getSort()).setStatus(CommonStatusEnum.ENABLE.getStatus())));
    }

    /**
     * 校验SaveReq
     *
     * @param reqVO reqVO
     */
    private void validateSaveReq(FmsFinanceIndicatorSaveReqVO reqVO) {
        if (!isValidFormula(reqVO.getFormula())) {
            throw exception(HOME_METRIC_INVALID);
        }
    }

    /**
     * 判断isValidFormula
     *
     * @param formula formula
     * @return 是否匹配/成功
     */
    private boolean isValidFormula(String formula) {
        if (StrUtil.isBlank(formula)) {
            return false;
        }
        if (LINE_FORMULA_PATTERN.matcher(formula.replace(" ", "")).matches()) {
            return true;
        }
        try {
            return JsonUtils.parseArray(formula, Object.class) != null;
        } catch (Exception ignored) {
            return false;
        }
    }

    /**
     * 规范化Formula
     *
     * @param formula formula
     * @return 结果
     */
    private String normalizeFormula(String formula) {
        String normalized = formula.replace(" ", "");
        return LINE_FORMULA_PATTERN.matcher(normalized).matches() ? JsonUtils.toJsonString(Collections.singletonList(normalized)) : formula;
    }

    /**
     * bindFormula
     *
     * @param accountSetId 账套 Id
     * @param formula      formula
     * @param userId       用户 Id
     * @return 结果
     */
    private String bindFormula(Long accountSetId, String formula, Long userId) {
        List<FmsSubjectDO> subjects = subjectService.getSubjectList(accountSetId, null, userId);
        Map<String, FmsSubjectDO> subjectMap = convertMap(subjects, FmsSubjectDO::getCode);
        return bindFormula(formula, subjectMap);
    }

    /**
     * bindFormula
     *
     * @param formula    formula
     * @param subjectMap subjectMap
     * @return 结果
     */
    private String bindFormula(String formula, Map<String, FmsSubjectDO> subjectMap) {
        if (StrUtil.isBlank(formula) || reportCommonService.isLineFormula(formula)) {
            return formula;
        }
        return reportCommonService.bindSubjectFormula(formula, subjectMap);
    }

    /**
     * 加载财务指标预置文件
     *
     * @return 财务指标预置配置数组
     */
    private List<Preset> loadPresetList() {
        try (InputStream inputStream = new ClassPathResource(PRESET_RESOURCE).getInputStream()) {
            return JsonUtils.parseArray(IoUtil.readUtf8(inputStream), Preset.class);
        } catch (Exception exception) {
            throw new IllegalStateException("首页财务指标预置文件加载失败", exception);
        }
    }

    /**
     * 校验Code唯一性
     *
     * @param accountSetId 账套 Id
     * @param id           财务指标 Id
     * @param code         code
     */
    private void validateCodeUnique(Long accountSetId, Long id, String code) {
        FmsFinanceIndicatorDO indicator = financeIndicatorMapper.selectByAccountSetIdAndCode(accountSetId, code);
        if (indicator != null && ObjUtil.notEqual(indicator.getId(), id)) {
            throw exception(HOME_METRIC_INVALID);
        }
    }

    @Data
    private static class Preset {

        /**
         * 指标编码
         */
        private String code;

        /**
         * 指标名称
         */
        private String name;

        /**
         * 取数报表类型
         */
        private Integer type;

        /**
         * 指标公式
         */
        private String formula;

        /**
         * 展示顺序
         */
        private Integer sort;
    }
}
