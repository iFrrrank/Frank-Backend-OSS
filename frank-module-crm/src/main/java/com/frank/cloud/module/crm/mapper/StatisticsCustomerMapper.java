package com.frank.cloud.module.crm.mapper;

import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.RandomUtil;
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
import org.apache.ibatis.annotations.Mapper;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;

@Mapper
public interface StatisticsCustomerMapper {

    /**
     * 获取新建客户数（按日期）
     *
     * @param reqVO 数据分析请求参数
     * @return 统计数据
     */
    List<StatisticsCustomerSummaryByDateRespVO> selectCustomerCreateCountGroupByDate(StatisticsCustomerReqVO reqVO);

    /**
     * 获取成交客户数（按日期）
     *
     * @param reqVO 数据分析请求参数
     * @return 统计数据
     */
    List<StatisticsCustomerSummaryByDateRespVO> selectCustomerDealCountGroupByDate(StatisticsCustomerReqVO reqVO);

    /**
     * 获取新建客户数（按用户）
     *
     * @param reqVO 数据分析请求参数
     * @return 统计数据
     */
    List<StatisticsCustomerSummaryByUserRespVO> selectCustomerCreateCountGroupByUser(StatisticsCustomerReqVO reqVO);

    /**
     * 获取成交客户数（按用户）
     *
     * @param reqVO 数据分析请求参数
     * @return 统计数据
     */
    List<StatisticsCustomerSummaryByUserRespVO> selectCustomerDealCountGroupByUser(StatisticsCustomerReqVO reqVO);

    /**
     * 获取合同总金额（按用户）
     *
     * @param reqVO 数据分析请求参数
     * @return 统计数据
     */
    List<StatisticsCustomerSummaryByUserRespVO> selectContractPriceGroupByUser(StatisticsCustomerReqVO reqVO);

    /**
     * 获取合同回款金额（按用户）
     *
     * @param reqVO 数据分析请求参数
     * @return 统计数据
     */
    List<StatisticsCustomerSummaryByUserRespVO> selectReceivablePriceGroupByUser(StatisticsCustomerReqVO reqVO);

    /**
     * 获取跟进次数（按日期）
     *
     * @param reqVO 数据分析请求参数
     * @return 统计数据
     */
    List<StatisticsFollowUpSummaryByDateRespVO> selectFollowUpRecordCountGroupByDate(StatisticsCustomerReqVO reqVO);

    /**
     * 获取跟进客户数（按日期）
     *
     * @param reqVO 数据分析请求参数
     * @return 统计数据
     */
    List<StatisticsFollowUpSummaryByDateRespVO> selectFollowUpCustomerCountGroupByDate(StatisticsCustomerReqVO reqVO);

    /**
     * 获取跟进次数（按用户）
     *
     * @param reqVO 数据分析请求参数
     * @return 统计数据
     */
    List<StatisticsFollowUpSummaryByUserRespVO> selectFollowUpRecordCountGroupByUser(StatisticsCustomerReqVO reqVO);

    /**
     * 获取跟进客户数（按用户）
     *
     * @param reqVO 数据分析请求参数
     * @return 统计数据
     */
    List<StatisticsFollowUpSummaryByUserRespVO> selectFollowUpCustomerCountGroupByUser(StatisticsCustomerReqVO reqVO);

    /**
     * 获取跟进次数（按类型）
     *
     * @param reqVO 数据分析请求参数
     * @return 统计数据
     */
    List<StatisticsFollowUpSummaryByTypeRespVO> selectFollowUpRecordCountGroupByType(StatisticsCustomerReqVO reqVO);

    /**
     * 获取客户的首次合同、回款信息列表请求（用于【客户转化率】页面）
     *
     * @param reqVO 数据分析请求参数
     * @return 统计数据
     */
    List<StatisticsCustomerContractSummaryRespVO> selectContractSummary(StatisticsCustomerReqVO reqVO);

    /**
     * 获取进入公海客户数（按日期）
     *
     * @param reqVO 数据分析请求参数
     * @return 统计数据
     */
    default List<StatisticsPoolSummaryByDateRespVO> selectPoolCustomerPutCountByDate(StatisticsCustomerReqVO reqVO) {
        LocalDateTime currrentDate = LocalDateTimeUtil.beginOfDay(reqVO.getTimes()[0]);
        LocalDateTime endDate = LocalDateTimeUtil.endOfDay(reqVO.getTimes()[1]);
        List<StatisticsPoolSummaryByDateRespVO> voList = new ArrayList<>();
        while (currrentDate.isBefore(endDate)) {
            voList.add(new StatisticsPoolSummaryByDateRespVO()
                    .setTime(LocalDateTimeUtil.format(currrentDate, "yyyy-MM-dd"))
                    .setCustomerPutCount(RandomUtil.randomInt(0, 10))
                    .setCustomerTakeCount(RandomUtil.randomInt(0, 10)));
            currrentDate = currrentDate.plusDays(1);
        }
        return voList;
    }

    /**
     * 获取公海领取客户数（按日期）
     *
     * @param reqVO 数据分析请求参数
     * @return 统计数据
     */
    default List<StatisticsPoolSummaryByDateRespVO> selectPoolCustomerTakeCountByDate(StatisticsCustomerReqVO reqVO) {
        return selectPoolCustomerPutCountByDate(reqVO);
    }

    /**
     * 获取进入公海客户数（按用户）
     *
     * @param reqVO 数据分析请求参数
     * @return 统计数据
     */
    default List<StatisticsPoolSummaryByUserRespVO> selectPoolCustomerPutCountByUser(StatisticsCustomerReqVO reqVO) {
        return convertList(reqVO.getUserIds(), userId ->
                (StatisticsPoolSummaryByUserRespVO) new StatisticsPoolSummaryByUserRespVO()
                        .setCustomerPutCount(RandomUtil.randomInt(0, 10))
                        .setCustomerTakeCount(RandomUtil.randomInt(0, 10))
                        .setOwnerUserId(userId));
    }

    /**
     * 获取公海领取客户数（按用户）
     *
     * @param reqVO 数据分析请求参数
     * @return 统计数据
     */
    default List<StatisticsPoolSummaryByUserRespVO> selectPoolCustomerTakeCountByUser(StatisticsCustomerReqVO reqVO) {
        return selectPoolCustomerPutCountByUser(reqVO);
    }

    /**
     * 获取客户成交周期（按日期）
     *
     * @param reqVO 数据分析请求参数
     * @return 统计数据
     */
    List<StatisticsCustomerDealCycleByDateRespVO> selectCustomerDealCycleGroupByDate(StatisticsCustomerReqVO reqVO);

    /**
     * 获取客户成交周期（按用户）
     *
     * @param reqVO 数据分析请求参数
     * @return 统计数据
     */
    List<StatisticsCustomerDealCycleByUserRespVO> selectCustomerDealCycleGroupByUser(StatisticsCustomerReqVO reqVO);

    /**
     * 获取客户成交周期（按地区）
     *
     * @param reqVO 数据分析请求参数
     * @return 统计数据
     */
    List<StatisticsCustomerDealCycleByAreaRespVO> selectCustomerDealCycleGroupByAreaId(StatisticsCustomerReqVO reqVO);

    /**
     * 获取客户成交周期（按产品）
     *
     * @param reqVO 数据分析请求参数
     * @return 统计数据
     */
    List<StatisticsCustomerDealCycleByProductRespVO> selectCustomerDealCycleGroupByProductId(StatisticsCustomerReqVO reqVO);
}
