package com.frank.cloud.module.crm.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.ListUtil;
import cn.hutool.core.util.ObjUtil;
import com.frank.cloud.framework.common.util.date.LocalDateTimeUtils;
import com.frank.cloud.module.api.AdminUserApi;
import com.frank.cloud.module.api.DeptApi;
import com.frank.cloud.module.api.dto.AdminUserRespDTO;
import com.frank.cloud.module.api.dto.DeptRespDTO;
import com.frank.cloud.module.crm.entity.vo.StatisticsCustomerReqVO;
import com.frank.cloud.module.crm.entity.vo.StatisticsCustomerSummaryByDateRespVO;
import com.frank.cloud.module.crm.mapper.StatisticsCustomerMapper;
import com.frank.cloud.module.crm.service.StatisticsCustomerService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;

@Service
public class StatisticsCustomerServiceImpl implements StatisticsCustomerService {

    @Resource
    private StatisticsCustomerMapper statisticsCustomerMapper;

    @Resource
    private AdminUserApi adminUserApi;

    @Resource
    private DeptApi deptApi;

    /**
     * 获取客户总量分析（按日期）
     *
     * @param reqVO 客户总量分析请求
     * @return 客户总量分析结果
     */
    @Override
    public List<StatisticsCustomerSummaryByDateRespVO> getCustomerSummaryByDate(StatisticsCustomerReqVO reqVO) {
        // 1. 获得用户编号数组
        reqVO.setUserIds(getUserIds(reqVO));
        if (CollUtil.isEmpty(reqVO.getUserIds())) {
            return Collections.emptyList();
        }

        // 2. 按天统计，获取分项统计数据
        List<StatisticsCustomerSummaryByDateRespVO> customerCreateCountList = statisticsCustomerMapper.selectCustomerCreateCountGroupByDate(reqVO);
        List<StatisticsCustomerSummaryByDateRespVO> customerDealCountList = statisticsCustomerMapper.selectCustomerDealCountGroupByDate(reqVO);

        // 3. 按照日期间隔，合并数据
        List<LocalDateTime[]> timeRanges = LocalDateTimeUtils.getDateRangeList(reqVO.getTimes()[0], reqVO.getTimes()[1], reqVO.getInterval());
        return convertList(timeRanges, times -> {
            Integer customerCreateCount = customerCreateCountList.stream()
                    .filter(vo -> LocalDateTimeUtils.isBetween(times[0], times[1], vo.getTime()))
                    .mapToInt(StatisticsCustomerSummaryByDateRespVO::getCustomerCreateCount).sum();
            Integer customerDealCount = customerDealCountList.stream()
                    .filter(vo -> LocalDateTimeUtils.isBetween(times[0], times[1], vo.getTime()))
                    .mapToInt(StatisticsCustomerSummaryByDateRespVO::getCustomerDealCount).sum();
            return new StatisticsCustomerSummaryByDateRespVO()
                    .setTime(LocalDateTimeUtils.formatDateRange(times[0], times[1], reqVO.getInterval()))
                    .setCustomerCreateCount(customerCreateCount).setCustomerDealCount(customerDealCount);
        });
    }

    /**
     * 获取用户 Id 数组。如果用户编号为空，则获得部门下的用户 Id 数组，包括子部门的所有用户 Id
     *
     * @param reqVO 数据分析参数
     * @return 用户编号数组
     */
    private List<Long> getUserIds(StatisticsCustomerReqVO reqVO) {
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
