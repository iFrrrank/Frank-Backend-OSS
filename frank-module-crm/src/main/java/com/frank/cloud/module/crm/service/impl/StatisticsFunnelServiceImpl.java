package com.frank.cloud.module.crm.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.ListUtil;
import cn.hutool.core.util.ObjUtil;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.date.LocalDateTimeUtils;
import com.frank.cloud.module.api.AdminUserApi;
import com.frank.cloud.module.api.DeptApi;
import com.frank.cloud.module.api.dto.AdminUserRespDTO;
import com.frank.cloud.module.api.dto.DeptRespDTO;
import com.frank.cloud.module.crm.entity.BusinessDO;
import com.frank.cloud.module.crm.entity.vo.StatisticFunnelSummaryRespVO;
import com.frank.cloud.module.crm.entity.vo.StatisticsBusinessInversionRateSummaryByDateRespVO;
import com.frank.cloud.module.crm.entity.vo.StatisticsBusinessSummaryByDateRespVO;
import com.frank.cloud.module.crm.entity.vo.StatisticsBusinessSummaryByEndStatusRespVO;
import com.frank.cloud.module.crm.entity.vo.StatisticsFunnelReqVO;
import com.frank.cloud.module.crm.mapper.StatisticsFunnelMapper;
import com.frank.cloud.module.crm.service.BusinessService;
import com.frank.cloud.module.crm.service.StatisticsFunnelService;
import com.frank.cloud.module.enums.CrmBusinessEndStatusEnum;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;

@Service
public class StatisticsFunnelServiceImpl implements StatisticsFunnelService {

    @Resource
    private StatisticsFunnelMapper statisticsFunnelMapper;

    @Resource
    private AdminUserApi adminUserApi;

    @Resource
    private BusinessService businessService;

    @Resource
    private DeptApi deptApi;

    /**
     * 获取销售漏斗统计数据
     *
     * @param reqVO 销售漏斗统计分析请求
     * @return 销售漏斗统计分析请求结果
     */
    @Override
    public StatisticFunnelSummaryRespVO getFunnelSummary(StatisticsFunnelReqVO reqVO) {
        // 1. 获得用户编号数组
        List<Long> userIds = getUserIds(reqVO);
        if (CollUtil.isEmpty(userIds)) {
            return null;
        }
        reqVO.setUserIds(userIds);

        // 2. 获得漏斗数据
        Long customerCount = statisticsFunnelMapper.selectCustomerCountByDate(reqVO);
        Long businessCount = statisticsFunnelMapper.selectBusinessCountByDateAndEndStatus(reqVO, null);
        Long businessWinCount = statisticsFunnelMapper.selectBusinessCountByDateAndEndStatus(reqVO, CrmBusinessEndStatusEnum.WIN.getStatus());
        return new StatisticFunnelSummaryRespVO(customerCount, businessCount, businessWinCount);
    }

    /**
     * 获取商机结束状态统计
     *
     * @param reqVO 商机结束状态统计分析请求
     * @return 商机结束状态统计分析结果
     */
    @Override
    public List<StatisticsBusinessSummaryByEndStatusRespVO> getBusinessSummaryByEndStatus(StatisticsFunnelReqVO reqVO) {
        // 1. 获得用户编号数组
        reqVO.setUserIds(getUserIds(reqVO));
        if (CollUtil.isEmpty(reqVO.getUserIds())) {
            return Collections.emptyList();
        }

        // 2. 获得统计数据
        return statisticsFunnelMapper.selectBusinessSummaryListGroupByEndStatus(reqVO);
    }

    /**
     * 获取新增商机分析（按日期）
     *
     * @param reqVO 新增商机分析请求
     * @return 新增商机分析结果
     */
    @Override
    public List<StatisticsBusinessSummaryByDateRespVO> getBusinessSummaryByDate(StatisticsFunnelReqVO reqVO) {
        // 1. 获得用户编号数组
        reqVO.setUserIds(getUserIds(reqVO));
        if (CollUtil.isEmpty(reqVO.getUserIds())) {
            return Collections.emptyList();
        }

        // 2. 按天统计，获取分项统计数据
        List<StatisticsBusinessSummaryByDateRespVO> businessSummaryList = statisticsFunnelMapper.selectBusinessSummaryGroupByDate(reqVO);
        // 3. 按照日期间隔，合并数据
        List<LocalDateTime[]> timeRanges = LocalDateTimeUtils.getDateRangeList(reqVO.getTimes()[0], reqVO.getTimes()[1], reqVO.getInterval());
        return convertList(timeRanges, times -> {
            Long businessCreateCount = businessSummaryList.stream()
                    .filter(vo -> LocalDateTimeUtils.isBetween(times[0], times[1], vo.getTime()))
                    .mapToLong(StatisticsBusinessSummaryByDateRespVO::getBusinessCreateCount).sum();
            BigDecimal businessDealCount = businessSummaryList.stream()
                    .filter(vo -> LocalDateTimeUtils.isBetween(times[0], times[1], vo.getTime()))
                    .map(StatisticsBusinessSummaryByDateRespVO::getTotalPrice)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
            return new StatisticsBusinessSummaryByDateRespVO().setTime(LocalDateTimeUtils.formatDateRange(times[0], times[1], reqVO.getInterval()))
                    .setBusinessCreateCount(businessCreateCount).setTotalPrice(businessDealCount);
        });
    }

    /**
     * 获取商机转化率分析（按日期）
     *
     * @param reqVO 商机转化率分析请求
     * @return 商机转化率分析结果
     */
    @Override
    public List<StatisticsBusinessInversionRateSummaryByDateRespVO> getBusinessInversionRateSummaryByDate(StatisticsFunnelReqVO reqVO) {
        // 1. 获得用户编号数组
        reqVO.setUserIds(getUserIds(reqVO));
        if (CollUtil.isEmpty(reqVO.getUserIds())) {
            return Collections.emptyList();
        }

        // 2. 按天统计，获取分项统计数据
        List<StatisticsBusinessInversionRateSummaryByDateRespVO> businessSummaryList = statisticsFunnelMapper.selectBusinessInversionRateSummaryByDate(reqVO);
        // 3. 按照日期间隔，合并数据
        List<LocalDateTime[]> timeRanges = LocalDateTimeUtils.getDateRangeList(reqVO.getTimes()[0], reqVO.getTimes()[1], reqVO.getInterval());
        return convertList(timeRanges, times -> {
            Long businessCount = businessSummaryList.stream()
                    .filter(vo -> LocalDateTimeUtils.isBetween(times[0], times[1], vo.getTime()))
                    .mapToLong(StatisticsBusinessInversionRateSummaryByDateRespVO::getBusinessCount).sum();
            Long businessWinCount = businessSummaryList.stream()
                    .filter(vo -> LocalDateTimeUtils.isBetween(times[0], times[1], vo.getTime()))
                    .mapToLong(StatisticsBusinessInversionRateSummaryByDateRespVO::getBusinessWinCount).sum();
            return new StatisticsBusinessInversionRateSummaryByDateRespVO()
                    .setTime(LocalDateTimeUtils.formatDateRange(times[0], times[1], reqVO.getInterval()))
                    .setBusinessCount(businessCount).setBusinessWinCount(businessWinCount);
        });
    }

    /**
     * 获取商机分页列表（按日期）
     *
     * @param pageVO 商机分页请求
     * @return 商机分页列表
     */
    @Override
    public PageResult<BusinessDO> getBusinessPageByDate(StatisticsFunnelReqVO pageVO) {
        // 1. 获得用户编号数组
        pageVO.setUserIds(getUserIds(pageVO));
        if (CollUtil.isEmpty(pageVO.getUserIds())) {
            return PageResult.empty();
        }
        // 2. 执行查询
        return businessService.getBusinessPageByDate(pageVO);
    }

    /**
     * 获取用户 Id 数组。如果用户编号为空，则获得部门下的用户 Id 数组，包括子部门的所有用户 Id
     *
     * @param reqVO 数据分析参数
     * @return 用户编号数组
     */
    private List<Long> getUserIds(StatisticsFunnelReqVO reqVO) {
        // 情况一：选中某个用户
        if (ObjUtil.isNotNull(reqVO.getUserId())) {
            return ListUtil.of(reqVO.getUserId());
        }
        // 情况二：选中某个部门
        // 2.1 获得部门列表
        List<Long> deptIds = convertList(deptApi.getChildDeptList(reqVO.getDeptId()).getCheckedData(), DeptRespDTO::getId);
        deptIds.add(reqVO.getDeptId());
        // 2.2 获得用户编号
        return convertList(adminUserApi.getUserListByDeptIds(deptIds).getCheckedData(), AdminUserRespDTO::getId);
    }
}
