package com.frank.cloud.module.crm.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.ListUtil;
import cn.hutool.core.util.ObjUtil;
import com.frank.cloud.framework.common.util.date.LocalDateTimeUtils;
import com.frank.cloud.framework.common.util.number.NumberUtils;
import com.frank.cloud.framework.ip.Area;
import com.frank.cloud.framework.ip.enums.AreaTypeEnum;
import com.frank.cloud.framework.ip.utils.AreaUtils;
import com.frank.cloud.module.api.AdminUserApi;
import com.frank.cloud.module.api.DeptApi;
import com.frank.cloud.module.api.dto.AdminUserRespDTO;
import com.frank.cloud.module.api.dto.DeptRespDTO;
import com.frank.cloud.module.crm.entity.vo.StatisticsCustomerByUserBaseRespVO;
import com.frank.cloud.module.crm.entity.vo.StatisticsCustomerContractSummaryRespVO;
import com.frank.cloud.module.crm.entity.vo.StatisticsCustomerDealCycleByAreaRespVO;
import com.frank.cloud.module.crm.entity.vo.StatisticsCustomerDealCycleByDateRespVO;
import com.frank.cloud.module.crm.entity.vo.StatisticsCustomerDealCycleByProductRespVO;
import com.frank.cloud.module.crm.entity.vo.StatisticsCustomerDealCycleByUserRespVO;
import com.frank.cloud.module.crm.entity.vo.StatisticsCustomerReqVO;
import com.frank.cloud.module.crm.entity.vo.StatisticsCustomerSummaryByDateRespVO;
import com.frank.cloud.module.crm.entity.vo.StatisticsCustomerSummaryByUserRespVO;
import com.frank.cloud.module.crm.entity.vo.StatisticsFollowUpSummaryByDateRespVO;
import com.frank.cloud.module.crm.entity.vo.StatisticsFollowUpSummaryByTypeRespVO;
import com.frank.cloud.module.crm.entity.vo.StatisticsFollowUpSummaryByUserRespVO;
import com.frank.cloud.module.crm.entity.vo.StatisticsPoolSummaryByDateRespVO;
import com.frank.cloud.module.crm.entity.vo.StatisticsPoolSummaryByUserRespVO;
import com.frank.cloud.module.crm.mapper.StatisticsCustomerMapper;
import com.frank.cloud.module.crm.service.StatisticsCustomerService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Stream;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSet;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSetByFlatMap;
import static com.frank.cloud.framework.common.util.collection.MapUtils.findAndThen;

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
     * 获取客户总量分析（按用户）
     *
     * @param reqVO 客户总量分析请求
     * @return 客户总量分析结果
     */
    @Override
    public List<StatisticsCustomerSummaryByUserRespVO> getCustomerSummaryByUser(StatisticsCustomerReqVO reqVO) {
        // 1. 获得用户编号数组
        reqVO.setUserIds(getUserIds(reqVO));
        if (CollUtil.isEmpty(reqVO.getUserIds())) {
            return Collections.emptyList();
        }

        // 2. 按用户统计，获取分项统计数据
        List<StatisticsCustomerSummaryByUserRespVO> customerCreateCountList = statisticsCustomerMapper.selectCustomerCreateCountGroupByUser(reqVO);
        List<StatisticsCustomerSummaryByUserRespVO> customerDealCountList = statisticsCustomerMapper.selectCustomerDealCountGroupByUser(reqVO);
        List<StatisticsCustomerSummaryByUserRespVO> contractPriceList = statisticsCustomerMapper.selectContractPriceGroupByUser(reqVO);
        List<StatisticsCustomerSummaryByUserRespVO> receivablePriceList = statisticsCustomerMapper.selectReceivablePriceGroupByUser(reqVO);

        // 3.1 按照用户，合并统计数据
        List<StatisticsCustomerSummaryByUserRespVO> summaryList = convertList(reqVO.getUserIds(), userId -> {
            Integer customerCreateCount = customerCreateCountList.stream().filter(vo -> userId.equals(vo.getOwnerUserId()))
                    .mapToInt(StatisticsCustomerSummaryByUserRespVO::getCustomerCreateCount).sum();
            Integer customerDealCount = customerDealCountList.stream().filter(vo -> userId.equals(vo.getOwnerUserId()))
                    .mapToInt(StatisticsCustomerSummaryByUserRespVO::getCustomerDealCount).sum();
            BigDecimal contractPrice = contractPriceList.stream().filter(vo -> userId.equals(vo.getOwnerUserId()))
                    .reduce(BigDecimal.ZERO, (sum, vo) -> sum.add(vo.getContractPrice()), BigDecimal::add);
            BigDecimal receivablePrice = receivablePriceList.stream().filter(vo -> userId.equals(vo.getOwnerUserId()))
                    .reduce(BigDecimal.ZERO, (sum, vo) -> sum.add(vo.getReceivablePrice()), BigDecimal::add);
            return (StatisticsCustomerSummaryByUserRespVO) new StatisticsCustomerSummaryByUserRespVO()
                    .setCustomerCreateCount(customerCreateCount).setCustomerDealCount(customerDealCount)
                    .setContractPrice(contractPrice).setReceivablePrice(receivablePrice).setOwnerUserId(userId);
        });
        // 3.2 拼接用户信息
        appendUserInfo(summaryList);
        return summaryList;
    }

    /**
     * 获取客户跟进次数分析（按日期）
     *
     * @param reqVO 客户跟进次数分析请求
     * @return 客户跟进次数分析结果
     */
    @Override
    public List<StatisticsFollowUpSummaryByDateRespVO> getFollowUpSummaryByDate(StatisticsCustomerReqVO reqVO) {
        // 1. 获得用户 Id 数组
        reqVO.setUserIds(getUserIds(reqVO));
        if (CollUtil.isEmpty(reqVO.getUserIds())) {
            return Collections.emptyList();
        }

        // 2. 按天统计，获取分项统计数据
        List<StatisticsFollowUpSummaryByDateRespVO> followUpRecordCountList = statisticsCustomerMapper.selectFollowUpRecordCountGroupByDate(reqVO);
        List<StatisticsFollowUpSummaryByDateRespVO> followUpCustomerCountList = statisticsCustomerMapper.selectFollowUpCustomerCountGroupByDate(reqVO);

        // 3. 按照时间间隔，合并统计数据
        List<LocalDateTime[]> timeRanges = LocalDateTimeUtils.getDateRangeList(reqVO.getTimes()[0], reqVO.getTimes()[1], reqVO.getInterval());
        return convertList(timeRanges, times -> {
            Integer followUpRecordCount = followUpRecordCountList.stream()
                    .filter(vo -> LocalDateTimeUtils.isBetween(times[0], times[1], vo.getTime()))
                    .mapToInt(StatisticsFollowUpSummaryByDateRespVO::getFollowUpRecordCount).sum();
            Integer followUpCustomerCount = followUpCustomerCountList.stream()
                    .filter(vo -> LocalDateTimeUtils.isBetween(times[0], times[1], vo.getTime()))
                    .mapToInt(StatisticsFollowUpSummaryByDateRespVO::getFollowUpCustomerCount).sum();
            return new StatisticsFollowUpSummaryByDateRespVO()
                    .setTime(LocalDateTimeUtils.formatDateRange(times[0], times[1], reqVO.getInterval()))
                    .setFollowUpCustomerCount(followUpRecordCount).setFollowUpRecordCount(followUpCustomerCount);
        });
    }

    /**
     * 获取客户跟进次数分析（按用户）
     *
     * @param reqVO 客户跟进次数分析请求
     * @return 客户跟进次数分析结果
     */
    @Override
    public List<StatisticsFollowUpSummaryByUserRespVO> getFollowUpSummaryByUser(StatisticsCustomerReqVO reqVO) {
        // 1. 获得用户 Id 数组
        reqVO.setUserIds(getUserIds(reqVO));
        if (CollUtil.isEmpty(reqVO.getUserIds())) {
            return Collections.emptyList();
        }

        // 2. 按用户统计，获取分项统计数据
        List<StatisticsFollowUpSummaryByUserRespVO> followUpRecordCountList = statisticsCustomerMapper.selectFollowUpRecordCountGroupByUser(reqVO);
        List<StatisticsFollowUpSummaryByUserRespVO> followUpCustomerCountList = statisticsCustomerMapper.selectFollowUpCustomerCountGroupByUser(reqVO);

        // 3.1 按照用户，合并统计数据
        List<StatisticsFollowUpSummaryByUserRespVO> summaryList = convertList(reqVO.getUserIds(), userId -> {
            Integer followUpRecordCount = followUpRecordCountList.stream().filter(vo -> userId.equals(vo.getOwnerUserId()))
                    .mapToInt(StatisticsFollowUpSummaryByUserRespVO::getFollowUpRecordCount).sum();
            Integer followUpCustomerCount = followUpCustomerCountList.stream().filter(vo -> userId.equals(vo.getOwnerUserId()))
                    .mapToInt(StatisticsFollowUpSummaryByUserRespVO::getFollowUpCustomerCount).sum();
            return (StatisticsFollowUpSummaryByUserRespVO) new StatisticsFollowUpSummaryByUserRespVO()
                    .setFollowUpCustomerCount(followUpRecordCount).setFollowUpRecordCount(followUpCustomerCount).setOwnerUserId(userId);
        });
        // 3.2 拼接用户信息
        appendUserInfo(summaryList);
        return summaryList;
    }

    /**
     * 获取客户跟进次数分析（按类型）
     *
     * @param reqVO 客户跟进次数分析请求
     * @return 客户跟进次数分析结果
     */
    @Override
    public List<StatisticsFollowUpSummaryByTypeRespVO> getFollowUpSummaryByType(StatisticsCustomerReqVO reqVO) {
        // 1. 获得用户编号数组
        reqVO.setUserIds(getUserIds(reqVO));
        if (CollUtil.isEmpty(reqVO.getUserIds())) {
            return Collections.emptyList();
        }

        // 2. 获得跟进数据
        return statisticsCustomerMapper.selectFollowUpRecordCountGroupByType(reqVO);
    }

    /**
     * 获取客户的首次合同、回款信息列表
     *
     * @param reqVO 客户请求
     * @return 客户的首次合同、回款信息列表
     */
    @Override
    public List<StatisticsCustomerContractSummaryRespVO> getContractSummary(StatisticsCustomerReqVO reqVO) {
        // 1. 获得用户编号数组
        reqVO.setUserIds(getUserIds(reqVO));
        if (CollUtil.isEmpty(reqVO.getUserIds())) {
            return Collections.emptyList();
        }

        // 2. 按用户统计，获取统计数据
        List<StatisticsCustomerContractSummaryRespVO> summaryList = statisticsCustomerMapper.selectContractSummary(reqVO);

        // 3. 拼接信息
        Map<Long, AdminUserRespDTO> userMap = adminUserApi.getUserMap(convertSetByFlatMap(summaryList, vo -> Stream.of(NumberUtils.parseLong(vo.getCreator()), vo.getOwnerUserId())));
        summaryList.forEach(vo -> {
            findAndThen(userMap, NumberUtils.parseLong(vo.getCreator()), user -> vo.setCreatorUserName(user.getNickname()));
            findAndThen(userMap, vo.getOwnerUserId(), user -> vo.setOwnerUserName(user.getNickname()));
        });
        return summaryList;
    }

    /**
     * 获取公海客户分析（按日期）
     *
     * @param reqVO 公海客户分析请求
     * @return 公海客户分析结果
     */
    @Override
    public List<StatisticsPoolSummaryByDateRespVO> getPoolSummaryByDate(StatisticsCustomerReqVO reqVO) {
        // 1. 获得用户编号数组
        reqVO.setUserIds(getUserIds(reqVO));
        if (CollUtil.isEmpty(reqVO.getUserIds())) {
            return Collections.emptyList();
        }

        // 2. 按天统计，获取分项统计数据
        List<StatisticsPoolSummaryByDateRespVO> customerPutCountList = statisticsCustomerMapper.selectPoolCustomerPutCountByDate(reqVO);
        List<StatisticsPoolSummaryByDateRespVO> customerTakeCountList = statisticsCustomerMapper.selectPoolCustomerTakeCountByDate(reqVO);

        // 3. 按照日期间隔，合并数据
        List<LocalDateTime[]> timeRanges = LocalDateTimeUtils.getDateRangeList(reqVO.getTimes()[0], reqVO.getTimes()[1], reqVO.getInterval());
        return convertList(timeRanges, times -> {
            Integer customerPutCount = customerPutCountList.stream()
                    .filter(vo -> LocalDateTimeUtils.isBetween(times[0], times[1], vo.getTime()))
                    .mapToInt(StatisticsPoolSummaryByDateRespVO::getCustomerPutCount).sum();
            Integer customerTakeCount = customerTakeCountList.stream()
                    .filter(vo -> LocalDateTimeUtils.isBetween(times[0], times[1], vo.getTime()))
                    .mapToInt(StatisticsPoolSummaryByDateRespVO::getCustomerTakeCount).sum();
            return new StatisticsPoolSummaryByDateRespVO()
                    .setTime(LocalDateTimeUtils.formatDateRange(times[0], times[1], reqVO.getInterval()))
                    .setCustomerPutCount(customerPutCount).setCustomerTakeCount(customerTakeCount);
        });
    }

    /**
     * 获取公海客户分析（按用户）
     *
     * @param reqVO 公海客户分析请求
     * @return 公海客户分析结果
     */
    @Override
    public List<StatisticsPoolSummaryByUserRespVO> getPoolSummaryByUser(StatisticsCustomerReqVO reqVO) {
        // 1. 获得用户编号数组
        reqVO.setUserIds(getUserIds(reqVO));
        if (CollUtil.isEmpty(reqVO.getUserIds())) {
            return Collections.emptyList();
        }

        // 2. 按用户统计，获取分项统计数据
        List<StatisticsPoolSummaryByUserRespVO> customerPutCountList = statisticsCustomerMapper.selectPoolCustomerPutCountByUser(reqVO);
        List<StatisticsPoolSummaryByUserRespVO> customerTakeCountList = statisticsCustomerMapper.selectPoolCustomerTakeCountByUser(reqVO);

        // 3.1 按照用户，合并统计数据
        List<StatisticsPoolSummaryByUserRespVO> summaryList = convertList(reqVO.getUserIds(), userId -> {
            Integer customerPutCount = customerPutCountList.stream().filter(vo -> userId.equals(vo.getOwnerUserId()))
                    .mapToInt(StatisticsPoolSummaryByUserRespVO::getCustomerPutCount).sum();
            Integer customerTakeCount = customerTakeCountList.stream().filter(vo -> userId.equals(vo.getOwnerUserId()))
                    .mapToInt(StatisticsPoolSummaryByUserRespVO::getCustomerTakeCount).sum();
            return (StatisticsPoolSummaryByUserRespVO) new StatisticsPoolSummaryByUserRespVO()
                    .setCustomerPutCount(customerPutCount).setCustomerTakeCount(customerTakeCount)
                    .setOwnerUserId(userId);
        });
        // 3.2 拼接用户信息
        appendUserInfo(summaryList);
        return summaryList;
    }

    /**
     * 获取客户成交周期（按日期）
     *
     * @param reqVO 客户成交周期请求
     * @return 客户成交周期
     */
    @Override
    public List<StatisticsCustomerDealCycleByDateRespVO> getCustomerDealCycleByDate(StatisticsCustomerReqVO reqVO) {
        // 1. 获得用户编号数组
        reqVO.setUserIds(getUserIds(reqVO));
        if (CollUtil.isEmpty(reqVO.getUserIds())) {
            return Collections.emptyList();
        }

        // 2. 按天统计，获取分项统计数据
        List<StatisticsCustomerDealCycleByDateRespVO> customerDealCycleList = statisticsCustomerMapper.selectCustomerDealCycleGroupByDate(reqVO);

        // 3. 按照日期间隔，合并统计数据
        List<LocalDateTime[]> timeRanges = LocalDateTimeUtils.getDateRangeList(reqVO.getTimes()[0], reqVO.getTimes()[1], reqVO.getInterval());
        return convertList(timeRanges, times -> {
            Double customerDealCycle = customerDealCycleList.stream()
                    .filter(vo -> LocalDateTimeUtils.isBetween(times[0], times[1], vo.getTime()))
                    .mapToDouble(StatisticsCustomerDealCycleByDateRespVO::getCustomerDealCycle).sum();
            return new StatisticsCustomerDealCycleByDateRespVO()
                    .setTime(LocalDateTimeUtils.formatDateRange(times[0], times[1], reqVO.getInterval()))
                    .setCustomerDealCycle(customerDealCycle);
        });
    }

    /**
     * 获取客户成交周期（按用户）
     *
     * @param reqVO 客户成交周期请求
     * @return 客户成交周期结果
     */
    @Override
    public List<StatisticsCustomerDealCycleByUserRespVO> getCustomerDealCycleByUser(StatisticsCustomerReqVO reqVO) {
        // 1. 获得用户编号数组
        reqVO.setUserIds(getUserIds(reqVO));
        if (CollUtil.isEmpty(reqVO.getUserIds())) {
            return Collections.emptyList();
        }

        // 2. 按用户统计，获取分项统计数据
        List<StatisticsCustomerDealCycleByUserRespVO> customerDealCycleList = statisticsCustomerMapper.selectCustomerDealCycleGroupByUser(reqVO);
        List<StatisticsCustomerSummaryByUserRespVO> customerDealCountList = statisticsCustomerMapper.selectCustomerDealCountGroupByUser(reqVO);

        // 3.1 按照用户，合并统计数据
        List<StatisticsCustomerDealCycleByUserRespVO> summaryList = convertList(reqVO.getUserIds(), userId -> {
            Double customerDealCycle = customerDealCycleList.stream().filter(vo -> userId.equals(vo.getOwnerUserId()))
                    .mapToDouble(StatisticsCustomerDealCycleByUserRespVO::getCustomerDealCycle).sum();
            Integer customerDealCount = customerDealCountList.stream().filter(vo -> userId.equals(vo.getOwnerUserId()))
                    .mapToInt(StatisticsCustomerSummaryByUserRespVO::getCustomerDealCount).sum();
            return (StatisticsCustomerDealCycleByUserRespVO) new StatisticsCustomerDealCycleByUserRespVO()
                    .setCustomerDealCycle(customerDealCycle).setCustomerDealCount(customerDealCount).setOwnerUserId(userId);
        });
        // 3.2 拼接用户信息
        appendUserInfo(summaryList);
        return summaryList;
    }

    /**
     * 获取客户成交周期（按地区）
     *
     * @param reqVO 客户成交周期请求
     * @return 客户成交周期结果
     */
    @Override
    public List<StatisticsCustomerDealCycleByAreaRespVO> getCustomerDealCycleByArea(StatisticsCustomerReqVO reqVO) {
        // 1. 获得用户编号数组
        List<Long> userIds = getUserIds(reqVO);
        if (CollUtil.isEmpty(userIds)) {
            return Collections.emptyList();
        }
        reqVO.setUserIds(userIds);

        // 2. 获取客户地区统计数据
        List<StatisticsCustomerDealCycleByAreaRespVO> dealCycleByAreaList = statisticsCustomerMapper.selectCustomerDealCycleGroupByAreaId(reqVO);
        if (CollUtil.isEmpty(dealCycleByAreaList)) {
            return Collections.emptyList();
        }

        // 3. 拼接数据
        Map<Integer, Area> areaMap = convertMap(AreaUtils.getByType(AreaTypeEnum.PROVINCE, Function.identity()), Area::getId);
        return convertList(dealCycleByAreaList, vo -> {
            if (vo.getAreaId() != null) {
                Integer parentId = AreaUtils.getParentIdByType(vo.getAreaId(), AreaTypeEnum.PROVINCE);
                findAndThen(areaMap, parentId, area -> vo.setAreaId(parentId).setAreaName(area.getName()));
            }
            return vo;
        });
    }

    /**
     * 获取客户成交周期（按产品）
     *
     * @param reqVO 客户成交周期请求
     * @return 客户成交周期结果
     */
    @Override
    public List<StatisticsCustomerDealCycleByProductRespVO> getCustomerDealCycleByProduct(StatisticsCustomerReqVO reqVO) {
        // 1. 获得用户编号数组
        List<Long> userIds = getUserIds(reqVO);
        if (CollUtil.isEmpty(userIds)) {
            return Collections.emptyList();
        }
        reqVO.setUserIds(userIds);

        // 2. 获取客户产品统计数据
        return statisticsCustomerMapper.selectCustomerDealCycleGroupByProductId(reqVO);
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

    /**
     * 拼接用户信息（昵称）
     *
     * @param voList 统计数据
     */
    private <T extends StatisticsCustomerByUserBaseRespVO> void appendUserInfo(List<T> voList) {
        Map<Long, AdminUserRespDTO> userMap = adminUserApi.getUserMap(convertSet(voList, StatisticsCustomerByUserBaseRespVO::getOwnerUserId));
        voList.forEach(vo -> findAndThen(userMap, vo.getOwnerUserId(), user -> vo.setOwnerUserName(user.getNickname())));
    }
}
