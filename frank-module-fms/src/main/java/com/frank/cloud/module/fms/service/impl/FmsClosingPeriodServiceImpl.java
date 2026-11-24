package com.frank.cloud.module.fms.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjUtil;
import com.frank.cloud.framework.common.util.date.LocalDateTimeUtils;
import com.frank.cloud.framework.common.util.number.NumberUtils;
import com.frank.cloud.module.enums.FmsClosingTypeEnum;
import com.frank.cloud.module.enums.FmsSubjectTypeEnum;
import com.frank.cloud.module.enums.FmsVoucherStatusEnum;
import com.frank.cloud.module.fms.entity.FmsAccountSetDO;
import com.frank.cloud.module.fms.entity.FmsClosingPeriodDO;
import com.frank.cloud.module.fms.entity.FmsClosingSchemeDO;
import com.frank.cloud.module.fms.entity.FmsClosingVoucherDO;
import com.frank.cloud.module.fms.entity.FmsFinanceParameterDO;
import com.frank.cloud.module.fms.entity.FmsSubjectDO;
import com.frank.cloud.module.fms.entity.FmsVoucherDO;
import com.frank.cloud.module.fms.entity.vo.FmsBalanceSheetCheckRespVO;
import com.frank.cloud.module.fms.entity.vo.FmsBalanceSheetRowRespVO;
import com.frank.cloud.module.fms.entity.vo.FmsClosingOverviewRespVO;
import com.frank.cloud.module.fms.entity.vo.FmsClosingQueryReqVO;
import com.frank.cloud.module.fms.entity.vo.FmsIncomeStatementCheckRespVO;
import com.frank.cloud.module.fms.entity.vo.FmsLedgerListReqVO;
import com.frank.cloud.module.fms.entity.vo.FmsLedgerSubjectBalanceRespVO;
import com.frank.cloud.module.fms.entity.vo.FmsReportListReqVO;
import com.frank.cloud.module.fms.entity.vo.FmsTrialBalanceRespVO;
import com.frank.cloud.module.fms.mapper.FmsClosingPeriodMapper;
import com.frank.cloud.module.fms.service.FmsAccountSetService;
import com.frank.cloud.module.fms.service.FmsBalanceSheetService;
import com.frank.cloud.module.fms.service.FmsClosingPeriodService;
import com.frank.cloud.module.fms.service.FmsClosingSchemeService;
import com.frank.cloud.module.fms.service.FmsClosingVoucherService;
import com.frank.cloud.module.fms.service.FmsFinanceParameterService;
import com.frank.cloud.module.fms.service.FmsIncomeStatementService;
import com.frank.cloud.module.fms.service.FmsInitialBalanceService;
import com.frank.cloud.module.fms.service.FmsLedgerService;
import com.frank.cloud.module.fms.service.FmsSubjectService;
import com.frank.cloud.module.fms.service.FmsVoucherService;
import com.mzt.logapi.starter.annotation.LogRecord;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSet;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.count;
import static com.frank.cloud.module.constants.ErrorCodeConstants.ACCOUNT_SET_NOT_INITIALIZED;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CLOSING_BALANCE_SHEET_UNBALANCED;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CLOSING_INCOME_STATEMENT_UNBALANCED;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CLOSING_INITIAL_BALANCE_UNBALANCED;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CLOSING_NOT_CURRENT_PERIOD;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CLOSING_PERIOD_CLOSED;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CLOSING_PERIOD_NOT_CLOSED;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CLOSING_PROFIT_LOSS_NOT_TRANSFERRED;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CLOSING_PROFIT_LOSS_VOUCHER_MISSING;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CLOSING_REPORT_SUBJECT_UNMAPPED;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CLOSING_VOUCHER_NUMBER_DISCONTINUOUS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CLOSING_VOUCHER_PENDING_REVIEW;
import static com.frank.cloud.module.constants.LogRecordConstants.FMS_CLOSING_PERIOD_CANCEL_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.FMS_CLOSING_PERIOD_CANCEL_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.FMS_CLOSING_PERIOD_CLOSE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.FMS_CLOSING_PERIOD_CLOSE_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.FMS_CLOSING_TYPE;

@Service
@Validated
public class FmsClosingPeriodServiceImpl implements FmsClosingPeriodService {

    @Resource
    private FmsClosingPeriodMapper closingPeriodMapper;

    @Resource
    private FmsAccountSetService accountSetService;

    @Resource
    private FmsClosingSchemeService closingSchemeService;

    @Resource
    private FmsClosingVoucherService closingVoucherService;

    @Resource
    private FmsFinanceParameterService financeParameterService;

    @Resource
    private FmsInitialBalanceService initialBalanceService;

    @Resource
    private FmsSubjectService subjectService;

    @Resource
    private FmsLedgerService ledgerService;

    @Resource
    private FmsVoucherService voucherService;

    @Resource
    private FmsBalanceSheetService balanceSheetService;

    @Resource
    private FmsIncomeStatementService incomeStatementService;

    /**
     * 校验业务时间所属期间未结账
     *
     * @param accountSetId 账套 Id
     * @param businessTime 业务时间
     */
    @Override
    public void validatePeriodOpen(Long accountSetId, LocalDateTime businessTime) {
        if (isPeriodClosed(accountSetId, businessTime)) {
            throw exception(CLOSING_PERIOD_CLOSED);
        }
    }

    /**
     * 判断业务时间所属期间是否已结账
     *
     * @param accountSetId 账套 Id
     * @param businessTime 业务时间
     * @return 是否已结账
     */
    @Override
    public boolean isPeriodClosed(Long accountSetId, LocalDateTime businessTime) {
        YearMonth month = YearMonth.from(businessTime);
        LocalDateTime monthBeginTime = LocalDateTimeUtils.getMonthBeginTime(month);
        return closingPeriodMapper.selectByPeriod(accountSetId, monthBeginTime, LocalDateTimeUtils.endOfMonth(monthBeginTime)) != null;
    }

    /**
     * 获取当前会计期间
     *
     * @param accountSetId 账套 Id
     * @param startTime    用户 Id
     * @return 当前会计期间
     */
    @Override
    public YearMonth getCurrentMonth(Long accountSetId, LocalDateTime startTime) {
        FmsClosingPeriodDO latestPeriod = closingPeriodMapper.selectLatestByAccountSetId(accountSetId);
        return latestPeriod != null ? YearMonth.from(latestPeriod.getClosingTime()).plusMonths(1) : YearMonth.from(startTime);
    }

    /**
     * 获取当前会计期间
     *
     * @param accountSetId 账套 Id
     * @param userId       用户 Id
     * @return 当前会计期间
     */
    @Override
    public String getCurrentMonth(Long accountSetId, Long userId) {
        // 1.1 校验账套读权限
        FmsAccountSetDO accountSet = accountSetService.validateAccountSetReadPermission(accountSetId, userId);
        // 1.2 校验账套初始化状态
        if (ObjUtil.notEqual(accountSet.getInitialized(), true) || accountSet.getStartTime() == null) {
            throw exception(ACCOUNT_SET_NOT_INITIALIZED);
        }

        // 2. 获取当前会计期间
        return getCurrentMonth(accountSetId, accountSet.getStartTime()).toString();
    }

    /**
     * 获取结账概况
     *
     * @param queryReqVO 查询参数
     * @param userId     用户 Id
     * @return 结账概况
     */
    @Override
    public FmsClosingOverviewRespVO getClosingOverview(FmsClosingQueryReqVO queryReqVO, Long userId) {
        // 1.1 校验账套读权限
        accountSetService.validateAccountSetReadPermission(queryReqVO.getAccountSetId(), userId);
        // 1.2 解析会计期间
        YearMonth month = LocalDateTimeUtils.parseYearMonth(queryReqVO.getMonth());
        LocalDateTime beginTime = LocalDateTimeUtils.getMonthBeginTime(month);
        LocalDateTime endTime = LocalDateTimeUtils.endOfMonth(beginTime);

        // 2. 查询结账前检查项
        List<FmsVoucherDO> vouchers = voucherService.getVoucherListByPeriod(queryReqVO.getAccountSetId(), beginTime, endTime);
        List<FmsClosingVoucherDO> closingVouchers = closingVoucherService.getClosingVoucherListByPeriod(queryReqVO.getAccountSetId(), beginTime, endTime);
        long pendingVoucherCount = getPendingVoucherCount(vouchers, closingVouchers);
        long voucherCount = vouchers.size();
        BigDecimal profitLossBalance = calculateProfitLossBalance(queryReqVO.getAccountSetId(), month, userId);
        BigDecimal balanceSheetDifference = calculateBalanceSheetDifference(queryReqVO.getAccountSetId(), month, userId);
        FmsClosingSchemeDO profitLossClosing = closingSchemeService.getClosingSchemeByAccountSetIdAndType(queryReqVO.getAccountSetId(), FmsClosingTypeEnum.PROFIT_LOSS.getType());
        FmsClosingVoucherDO profitLossVoucher = profitLossClosing == null ? null
                : CollUtil.findOne(closingVouchers, item -> ObjUtil.equal(item.getClosingId(), profitLossClosing.getId()));

        // 3. 查询其余结账前检查项
        FmsTrialBalanceRespVO trialBalance = initialBalanceService.getTrialBalance(queryReqVO.getAccountSetId(), userId);
        boolean voucherNumberContinuous = isVoucherNumberContinuous(vouchers);
        boolean profitLossVoucherGenerated = !hasProfitLossActivity(queryReqVO.getAccountSetId(), month, userId) || profitLossVoucher != null;
        FmsReportListReqVO reportReqVO = new FmsReportListReqVO().setAccountSetId(queryReqVO.getAccountSetId()).setStartMonth(queryReqVO.getMonth()).setEndMonth(queryReqVO.getMonth());
        FmsIncomeStatementCheckRespVO incomeCheck = incomeStatementService.checkIncomeStatement(reportReqVO, userId);
        FmsBalanceSheetCheckRespVO balanceCheck = balanceSheetService.checkBalanceSheet(reportReqVO, userId);

        // 4. 组装结账概况
        FmsFinanceParameterDO financeParameter = financeParameterService.getFinanceParameter(queryReqVO.getAccountSetId(), userId);
        boolean voucherReviewRequired = Boolean.TRUE.equals(financeParameter.getVoucherReviewRequired());
        boolean initialBalanceBalanced = trialBalance != null && Boolean.TRUE.equals(trialBalance.getBalanced());
        boolean incomeStatementBalanced = incomeCheck != null && Boolean.TRUE.equals(incomeCheck.getBalanced());
        int incomeUnmappedCount = incomeCheck == null || incomeCheck.getUnmappedSubjects() == null ? 0 : incomeCheck.getUnmappedSubjects().size();
        boolean balanceSheetProfitLossTransferred = balanceCheck != null && Boolean.TRUE.equals(balanceCheck.getProfitLossTransferred());
        boolean balanceSheetBalanced = balanceCheck != null && Boolean.TRUE.equals(balanceCheck.getBalanced());
        int balanceUnmappedCount = balanceCheck == null || balanceCheck.getUnmappedSubjects() == null ? 0 : balanceCheck.getUnmappedSubjects().size();
        boolean closed = closingPeriodMapper.selectByPeriod(queryReqVO.getAccountSetId(), beginTime, endTime) != null;
        boolean canClose = !closed
                && (!voucherReviewRequired || pendingVoucherCount == 0)
                && initialBalanceBalanced && voucherNumberContinuous && profitLossVoucherGenerated
                && profitLossBalance.compareTo(BigDecimal.ZERO) == 0
                && incomeStatementBalanced && incomeUnmappedCount == 0
                && balanceSheetProfitLossTransferred && balanceSheetBalanced && balanceUnmappedCount == 0;
        return new FmsClosingOverviewRespVO().setMonth(queryReqVO.getMonth())
                .setClosed(closed)
                .setVoucherReviewRequired(voucherReviewRequired)
                .setPendingVoucherCount(pendingVoucherCount)
                .setVoucherCount(voucherCount)
                .setProfitLossBalance(profitLossBalance)
                .setBalanceSheetDifference(balanceSheetDifference)
                .setProfitLossVoucherId(profitLossVoucher == null ? null : profitLossVoucher.getVoucherId())
                .setInitialBalanceBalanced(initialBalanceBalanced)
                .setVoucherNumberContinuous(voucherNumberContinuous)
                .setProfitLossVoucherGenerated(profitLossVoucherGenerated)
                .setIncomeStatementBalanced(incomeStatementBalanced)
                .setIncomeStatementUnmappedSubjectCount(incomeUnmappedCount)
                .setBalanceSheetProfitLossTransferred(balanceSheetProfitLossTransferred)
                .setBalanceSheetBalanced(balanceSheetBalanced)
                .setBalanceSheetUnmappedSubjectCount(balanceUnmappedCount)
                .setCanClose(canClose);
    }

    /**
     * 获取指定会计期间的损益结转余额（末级损益科目本期借贷差额绝对值之和）
     *
     * @param accountSetId 账套 Id
     * @param month        会计期间
     * @param userId       用户 Id
     * @return 损益余额
     */
    @Override
    public BigDecimal getProfitLossBalance(Long accountSetId, String month, Long userId) {
        return calculateProfitLossBalance(accountSetId, LocalDateTimeUtils.parseYearMonth(month), userId);
    }

    /**
     * 结账
     *
     * @param queryReqVO 结账期间
     * @param userId     用户 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = FMS_CLOSING_TYPE, subType = FMS_CLOSING_PERIOD_CLOSE_SUB_TYPE, bizNo = "{{#queryReqVO.accountSetId}}", success = FMS_CLOSING_PERIOD_CLOSE_SUCCESS)
    public void closePeriod(FmsClosingQueryReqVO queryReqVO, Long userId) {
        // 1. 校验账套权限、初始化状态和结账目标期间
        YearMonth currentMonth = validateCloseTargetPeriod(queryReqVO.getAccountSetId(), queryReqVO.getMonth(), userId);
        YearMonth targetMonth = LocalDateTimeUtils.parseYearMonth(queryReqVO.getMonth());

        // 2. 逐月执行结账，保证目标期间之前的每个期间都已完成完整检查
        for (YearMonth month = currentMonth; !month.isAfter(targetMonth); month = month.plusMonths(1)) {
            closeSinglePeriod(queryReqVO.getAccountSetId(), month, userId);
        }
    }

    /**
     * 执行单个会计期间的结账检查和状态登记
     *
     * @param accountSetId 账套 Id
     * @param month        会计期间
     * @param userId       用户 Id
     */
    private void closeSinglePeriod(Long accountSetId, YearMonth month, Long userId) {
        // 1. 查询结账前概况
        FmsClosingQueryReqVO queryReqVO = new FmsClosingQueryReqVO().setAccountSetId(accountSetId).setMonth(month.toString());
        // 1.2 校验结账概况
        FmsClosingOverviewRespVO overview = getClosingOverview(queryReqVO, userId);
        if (overview.getClosed()) {
            throw exception(CLOSING_PERIOD_CLOSED);
        }
        if (overview.getVoucherReviewRequired() && overview.getPendingVoucherCount() > 0) {
            throw exception(CLOSING_VOUCHER_PENDING_REVIEW);
        }

        // 2.1 校验初始余额试算平衡
        if (!Boolean.TRUE.equals(overview.getInitialBalanceBalanced())) {
            throw exception(CLOSING_INITIAL_BALANCE_UNBALANCED);
        }
        // 2.2 校验凭证号连续
        if (!Boolean.TRUE.equals(overview.getVoucherNumberContinuous())) {
            throw exception(CLOSING_VOUCHER_NUMBER_DISCONTINUOUS);
        }

        // 3.1 校验损益结转凭证
        if (!Boolean.TRUE.equals(overview.getProfitLossVoucherGenerated())) {
            throw exception(CLOSING_PROFIT_LOSS_VOUCHER_MISSING);
        }
        if (overview.getProfitLossBalance().compareTo(BigDecimal.ZERO) != 0) {
            throw exception(CLOSING_PROFIT_LOSS_NOT_TRANSFERRED);
        }
        // 3.2 校验利润表勾稽和公式覆盖
        if (!Boolean.TRUE.equals(overview.getIncomeStatementBalanced())) {
            throw exception(CLOSING_INCOME_STATEMENT_UNBALANCED);
        }
        if (overview.getIncomeStatementUnmappedSubjectCount() > 0) {
            throw exception(CLOSING_REPORT_SUBJECT_UNMAPPED);
        }
        // 3.3 校验资产负债表平衡和公式覆盖
        if (!Boolean.TRUE.equals(overview.getBalanceSheetProfitLossTransferred())) {
            throw exception(CLOSING_PROFIT_LOSS_NOT_TRANSFERRED);
        }
        if (!Boolean.TRUE.equals(overview.getBalanceSheetBalanced())) {
            throw exception(CLOSING_BALANCE_SHEET_UNBALANCED);
        }
        if (overview.getBalanceSheetUnmappedSubjectCount() > 0) {
            throw exception(CLOSING_REPORT_SUBJECT_UNMAPPED);
        }

        // 4. 登记结账期间
        LocalDateTime beginTime = LocalDateTimeUtils.getMonthBeginTime(month);
        LocalDateTime endTime = LocalDateTimeUtils.endOfMonth(beginTime);
        closingPeriodMapper.insert(new FmsClosingPeriodDO().setClosingTime(month.atEndOfMonth().atStartOfDay()).setAccountSetId(accountSetId));

        // 5. 更新当期结转凭证为已结账
        closingVoucherService.updateClosingVoucherClosedByPeriod(accountSetId, beginTime, endTime, true);
    }

    /**
     * 反结账
     *
     * @param queryReqVO 结账期间
     * @param userId     用户 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = FMS_CLOSING_TYPE, subType = FMS_CLOSING_PERIOD_CANCEL_SUB_TYPE, bizNo = "{{#queryReqVO.accountSetId}}", success = FMS_CLOSING_PERIOD_CANCEL_SUCCESS)
    public void cancelClosePeriod(FmsClosingQueryReqVO queryReqVO, Long userId) {
        // 1.1 校验账套写权限
        FmsAccountSetDO accountSet = accountSetService.validateAccountSetWritePermission(queryReqVO.getAccountSetId(), userId);
        // 1.2 串行化同一账套的结账状态变更
        accountSetService.lockAccountSet(queryReqVO.getAccountSetId());

        // 2. 从最近期间逐月反结账到目标期间
        FmsClosingPeriodDO latest = closingPeriodMapper.selectLatestByAccountSetId(queryReqVO.getAccountSetId());
        YearMonth targetMonth = LocalDateTimeUtils.parseYearMonth(queryReqVO.getMonth());
        YearMonth startMonth = accountSet.getStartTime() == null ? null : YearMonth.from(accountSet.getStartTime());
        if (latest == null || targetMonth.isAfter(YearMonth.from(latest.getClosingTime())) || (startMonth != null && targetMonth.isBefore(startMonth))) {
            throw exception(CLOSING_PERIOD_NOT_CLOSED);
        }
        for (YearMonth month = YearMonth.from(latest.getClosingTime()); !month.isBefore(targetMonth); month = month.minusMonths(1)) {
            cancelSinglePeriod(queryReqVO.getAccountSetId(), month);
        }
    }

    /**
     * 撤销单个会计期间的结账状态
     *
     * @param accountSetId 账套 Id
     * @param month        会计期间
     */
    private void cancelSinglePeriod(Long accountSetId, YearMonth month) {
        LocalDateTime beginTime = LocalDateTimeUtils.getMonthBeginTime(month);
        LocalDateTime endTime = LocalDateTimeUtils.endOfMonth(beginTime);
        FmsClosingPeriodDO period = closingPeriodMapper.selectByPeriod(accountSetId, beginTime, endTime);
        if (period == null) {
            throw exception(CLOSING_PERIOD_NOT_CLOSED);
        }
        closingPeriodMapper.deleteById(period.getId());
        closingVoucherService.updateClosingVoucherClosedByPeriod(accountSetId, beginTime, endTime, false);
    }

    /**
     * 判断指定会计期间是否已结账
     *
     * @param accountSetId 账套 Id
     * @param monthValue   会计期间
     * @return 是否已结账
     */
    @Override
    public boolean isPeriodClosed(Long accountSetId, String monthValue) {
        YearMonth month = LocalDateTimeUtils.parseYearMonth(monthValue);
        LocalDateTime beginTime = LocalDateTimeUtils.getMonthBeginTime(month);
        FmsClosingPeriodDO period = closingPeriodMapper.selectByPeriod(accountSetId, beginTime, LocalDateTimeUtils.endOfMonth(beginTime));
        return period != null;
    }

    /**
     * 获取待审核凭证数量
     * 结转凭证由结账流程生成且不提供人工审核入口，不计入结账前的待审核凭证数量
     *
     * @param vouchers        会计期间凭证列表
     * @param closingVouchers 会计期间结转凭证列表
     * @return 待审核凭证数量
     */
    private long getPendingVoucherCount(List<FmsVoucherDO> vouchers, List<FmsClosingVoucherDO> closingVouchers) {
        Set<Long> closingVoucherIds = convertSet(closingVouchers, FmsClosingVoucherDO::getVoucherId);
        return count(vouchers, voucher -> ObjUtil.equal(voucher.getStatus(), FmsVoucherStatusEnum.PENDING_REVIEW.getStatus())
                && !closingVoucherIds.contains(voucher.getId()));
    }

    /**
     * 计算末级损益科目的本期借贷差额绝对值合计
     *
     * @param accountSetId 账套 Id
     * @param month        会计期间
     * @param userId       用户 Id
     * @return 损益余额
     */
    private BigDecimal calculateProfitLossBalance(Long accountSetId, YearMonth month, Long userId) {
        // 1. 查询科目和当期科目余额
        List<FmsSubjectDO> subjects = subjectService.getSubjectList(accountSetId, null, userId);
        Set<Long> parentIds = convertSet(subjects, FmsSubjectDO::getParentId, Objects::nonNull);
        Map<Long, FmsLedgerSubjectBalanceRespVO> balanceMap = getSubjectBalanceMap(accountSetId, month, userId);

        // 2. 汇总末级损益科目的本期借贷差额
        BigDecimal result = BigDecimal.ZERO;
        for (FmsSubjectDO subject : subjects) {
            if (ObjUtil.notEqual(subject.getType(), FmsSubjectTypeEnum.PROFIT_LOSS.getType()) || parentIds.contains(subject.getId())) {
                continue;
            }
            FmsLedgerSubjectBalanceRespVO balance = balanceMap.get(subject.getId());
            if (balance != null) {
                result = result.add(NumberUtils.zeroIfNull(balance.getPeriodDebitAmount())
                        .subtract(NumberUtils.zeroIfNull(balance.getPeriodCreditAmount())).abs());
            }
        }
        return result;
    }

    /**
     * 判断当期损益类末级科目是否存在发生额
     *
     * @param accountSetId 账套 Id
     * @param month        会计期间
     * @param userId       用户 Id
     * @return 是否存在发生额
     */
    private boolean hasProfitLossActivity(Long accountSetId, YearMonth month, Long userId) {
        // 1. 查询末级损益科目和当期余额
        List<FmsSubjectDO> subjects = subjectService.getSubjectList(accountSetId, null, userId);
        Set<Long> parentIds = convertSet(subjects, FmsSubjectDO::getParentId, Objects::nonNull);
        Map<Long, FmsLedgerSubjectBalanceRespVO> balanceMap = getSubjectBalanceMap(accountSetId, month, userId);

        // 2. 任一末级损益科目存在借方或贷方发生额即视为当期有损益业务
        for (FmsSubjectDO subject : subjects) {
            if (ObjUtil.notEqual(subject.getType(), FmsSubjectTypeEnum.PROFIT_LOSS.getType()) || parentIds.contains(subject.getId())) {
                continue;
            }
            FmsLedgerSubjectBalanceRespVO balance = balanceMap.get(subject.getId());
            if (balance != null && (NumberUtils.zeroIfNull(balance.getPeriodDebitAmount()).signum() != 0 || NumberUtils.zeroIfNull(balance.getPeriodCreditAmount()).signum() != 0)) {
                return true;
            }
        }
        return false;
    }

    /**
     * 校验每个凭证字的当期凭证号从 1 开始连续编号
     *
     * @param vouchers 当期凭证列表
     * @return 是否连续编号
     */
    private boolean isVoucherNumberContinuous(List<FmsVoucherDO> vouchers) {
        // 1. 按凭证字分组
        Map<Long, List<FmsVoucherDO>> voucherMap = vouchers.stream()
                .collect(Collectors.groupingBy(FmsVoucherDO::getVoucherWordId, LinkedHashMap::new, Collectors.toList()));

        // 2. 校验各凭证字的号码从 1 开始连续递增
        for (List<FmsVoucherDO> wordVouchers : voucherMap.values()) {
            for (int index = 0; index < wordVouchers.size(); index++) {
                if (ObjUtil.notEqual(wordVouchers.get(index).getVoucherNumber(), index + 1)) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * 计算BalanceSheetDifference
     *
     * @param accountSetId 账套 Id
     * @param month        month
     * @param userId       用户 Id
     * @return 结果
     */
    private BigDecimal calculateBalanceSheetDifference(Long accountSetId, YearMonth month, Long userId) {
        FmsReportListReqVO listReqVO = new FmsReportListReqVO().setAccountSetId(accountSetId).setStartMonth(month.toString()).setEndMonth(month.toString());
        BigDecimal assetAmount = BigDecimal.ZERO;
        BigDecimal liabilityAmount = BigDecimal.ZERO;
        for (FmsBalanceSheetRowRespVO row : balanceSheetService.getBalanceSheet(listReqVO, userId)) {
            if (ObjUtil.equal(row.getAssetRowNo(), FmsBalanceSheetServiceImpl.ASSET_TOTAL_ROW_NO)) {
                assetAmount = NumberUtils.zeroIfNull(row.getAssetClosingAmount());
            }
            if (ObjUtil.equal(row.getLiabilityRowNo(), FmsBalanceSheetServiceImpl.LIABILITY_TOTAL_ROW_NO)) {
                liabilityAmount = NumberUtils.zeroIfNull(row.getLiabilityClosingAmount());
            }
        }
        return assetAmount.subtract(liabilityAmount).abs();
    }

    /**
     * 获取单个会计期间的科目余额 Map
     *
     * @param accountSetId 账套 Id
     * @param month        会计期间
     * @param userId       用户 Id
     * @return 科目 Id到余额的 Map
     */
    private Map<Long, FmsLedgerSubjectBalanceRespVO> getSubjectBalanceMap(Long accountSetId, YearMonth month, Long userId) {
        return getSubjectBalanceMap(accountSetId, month, month, userId);
    }

    /**
     * 获取月份区间的科目余额 Map，树形余额扁平化后按科目 Id存放
     *
     * @param accountSetId 账套 Id
     * @param startMonth   开始月份
     * @param endMonth     结束月份
     * @param userId       用户 Id
     * @return 科目 Id到余额的 Map
     */
    private Map<Long, FmsLedgerSubjectBalanceRespVO> getSubjectBalanceMap(Long accountSetId, YearMonth startMonth, YearMonth endMonth, Long userId) {
        FmsLedgerListReqVO listReqVO = new FmsLedgerListReqVO().setAccountSetId(accountSetId)
                .setStartMonth(startMonth.toString()).setEndMonth(endMonth.toString());
        Map<Long, FmsLedgerSubjectBalanceRespVO> result = new LinkedHashMap<>();
        flattenBalances(ledgerService.getSubjectBalanceList(listReqVO, userId), result);
        return result;
    }

    /**
     * 递归扁平化树形科目余额到 Map
     *
     * @param balances 树形科目余额
     * @param result   科目 Id到余额的 Map
     */
    private void flattenBalances(List<FmsLedgerSubjectBalanceRespVO> balances, Map<Long, FmsLedgerSubjectBalanceRespVO> result) {
        for (FmsLedgerSubjectBalanceRespVO balance : balances) {
            result.put(balance.getSubjectId(), balance);
            flattenBalances(balance.getChildren(), result);
        }
    }

    /**
     * 校验账套写权限、初始化状态和结账目标期间
     *
     * @param accountSetId 账套 Id
     * @param month        结账目标期间
     * @param userId       用户 Id
     * @return 当前会计期间
     */
    private YearMonth validateCloseTargetPeriod(Long accountSetId, String month, Long userId) {
        FmsAccountSetDO accountSet = accountSetService.validateAccountSetWritePermission(accountSetId, userId);
        accountSetService.lockAccountSet(accountSetId);
        if (ObjUtil.notEqual(accountSet.getInitialized(), true) || accountSet.getStartTime() == null) {
            throw exception(ACCOUNT_SET_NOT_INITIALIZED);
        }
        YearMonth currentMonth = getCurrentMonth(accountSetId, accountSet.getStartTime());
        if (LocalDateTimeUtils.parseYearMonth(month).isBefore(currentMonth)) {
            throw exception(CLOSING_NOT_CURRENT_PERIOD);
        }
        return currentMonth;
    }
}
