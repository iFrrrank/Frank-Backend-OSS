package com.frank.cloud.module.crm.mapper;

import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.RandomUtil;
import com.frank.cloud.module.crm.entity.vo.CrmStatisticsCustomerContractSummaryRespVO;
import com.frank.cloud.module.crm.entity.vo.CrmStatisticsCustomerDealCycleByAreaRespVO;
import com.frank.cloud.module.crm.entity.vo.CrmStatisticsCustomerDealCycleByDateRespVO;
import com.frank.cloud.module.crm.entity.vo.CrmStatisticsCustomerDealCycleByProductRespVO;
import com.frank.cloud.module.crm.entity.vo.CrmStatisticsCustomerDealCycleByUserRespVO;
import com.frank.cloud.module.crm.entity.vo.CrmStatisticsCustomerReqVO;
import com.frank.cloud.module.crm.entity.vo.CrmStatisticsCustomerSummaryByDateRespVO;
import com.frank.cloud.module.crm.entity.vo.CrmStatisticsCustomerSummaryByUserRespVO;
import com.frank.cloud.module.crm.entity.vo.CrmStatisticsFollowUpSummaryByDateRespVO;
import com.frank.cloud.module.crm.entity.vo.CrmStatisticsFollowUpSummaryByTypeRespVO;
import com.frank.cloud.module.crm.entity.vo.CrmStatisticsFollowUpSummaryByUserRespVO;
import com.frank.cloud.module.crm.entity.vo.CrmStatisticsPoolSummaryByDateRespVO;
import com.frank.cloud.module.crm.entity.vo.CrmStatisticsPoolSummaryByUserRespVO;
import org.apache.ibatis.annotations.Mapper;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;

@Mapper
public interface CrmStatisticsCustomerMapper {

    /**
     * 获取新建客户数（按日期）
     *
     * @param reqVO 数据分析请求参数
     * @return 统计数据
     */
    List<CrmStatisticsCustomerSummaryByDateRespVO> selectCustomerCreateCountGroupByDate(CrmStatisticsCustomerReqVO reqVO);

    /**
     * 获取成交客户数（按日期）
     *
     * @param reqVO 数据分析请求参数
     * @return 统计数据
     */
    List<CrmStatisticsCustomerSummaryByDateRespVO> selectCustomerDealCountGroupByDate(CrmStatisticsCustomerReqVO reqVO);

    /**
     * 获取新建客户数（按用户）
     *
     * @param reqVO 数据分析请求参数
     * @return 统计数据
     */
    List<CrmStatisticsCustomerSummaryByUserRespVO> selectCustomerCreateCountGroupByUser(CrmStatisticsCustomerReqVO reqVO);

    /**
     * 获取成交客户数（按用户）
     *
     * @param reqVO 数据分析请求参数
     * @return 统计数据
     */
    List<CrmStatisticsCustomerSummaryByUserRespVO> selectCustomerDealCountGroupByUser(CrmStatisticsCustomerReqVO reqVO);

    /**
     * 获取合同总金额（按用户）
     *
     * @param reqVO 数据分析请求参数
     * @return 统计数据
     */
    List<CrmStatisticsCustomerSummaryByUserRespVO> selectContractPriceGroupByUser(CrmStatisticsCustomerReqVO reqVO);

    /**
     * 获取合同回款金额（按用户）
     *
     * @param reqVO 数据分析请求参数
     * @return 统计数据
     */
    List<CrmStatisticsCustomerSummaryByUserRespVO> selectReceivablePriceGroupByUser(CrmStatisticsCustomerReqVO reqVO);

    /**
     * 获取跟进次数（按日期）
     *
     * @param reqVO 数据分析请求参数
     * @return 统计数据
     */
    List<CrmStatisticsFollowUpSummaryByDateRespVO> selectFollowUpRecordCountGroupByDate(CrmStatisticsCustomerReqVO reqVO);

    /**
     * 获取跟进客户数（按日期）
     *
     * @param reqVO 数据分析请求参数
     * @return 统计数据
     */
    List<CrmStatisticsFollowUpSummaryByDateRespVO> selectFollowUpCustomerCountGroupByDate(CrmStatisticsCustomerReqVO reqVO);

    /**
     * 获取跟进次数（按用户）
     *
     * @param reqVO 数据分析请求参数
     * @return 统计数据
     */
    List<CrmStatisticsFollowUpSummaryByUserRespVO> selectFollowUpRecordCountGroupByUser(CrmStatisticsCustomerReqVO reqVO);

    /**
     * 获取跟进客户数（按用户）
     *
     * @param reqVO 数据分析请求参数
     * @return 统计数据
     */
    List<CrmStatisticsFollowUpSummaryByUserRespVO> selectFollowUpCustomerCountGroupByUser(CrmStatisticsCustomerReqVO reqVO);

    /**
     * 获取跟进次数（按类型）
     *
     * @param reqVO 数据分析请求参数
     * @return 统计数据
     */
    List<CrmStatisticsFollowUpSummaryByTypeRespVO> selectFollowUpRecordCountGroupByType(CrmStatisticsCustomerReqVO reqVO);

    /**
     * 获取客户的首次合同、回款信息列表请求（用于【客户转化率】页面）
     *
     * @param reqVO 数据分析请求参数
     * @return 统计数据
     */
    List<CrmStatisticsCustomerContractSummaryRespVO> selectContractSummary(CrmStatisticsCustomerReqVO reqVO);

    /**
     * 获取进入公海客户数（按日期）
     *
     * @param reqVO 数据分析请求参数
     * @return 统计数据
     */
    default List<CrmStatisticsPoolSummaryByDateRespVO> selectPoolCustomerPutCountByDate(CrmStatisticsCustomerReqVO reqVO) {
        LocalDateTime currrentDate = LocalDateTimeUtil.beginOfDay(reqVO.getTimes()[0]);
        LocalDateTime endDate = LocalDateTimeUtil.endOfDay(reqVO.getTimes()[1]);
        List<CrmStatisticsPoolSummaryByDateRespVO> voList = new ArrayList<>();
        while (currrentDate.isBefore(endDate)) {
            voList.add(new CrmStatisticsPoolSummaryByDateRespVO()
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
    default List<CrmStatisticsPoolSummaryByDateRespVO> selectPoolCustomerTakeCountByDate(CrmStatisticsCustomerReqVO reqVO) {
        return selectPoolCustomerPutCountByDate(reqVO);
    }

    /**
     * 获取进入公海客户数（按用户）
     *
     * @param reqVO 数据分析请求参数
     * @return 统计数据
     */
    default List<CrmStatisticsPoolSummaryByUserRespVO> selectPoolCustomerPutCountByUser(CrmStatisticsCustomerReqVO reqVO) {
        return convertList(reqVO.getUserIds(), userId ->
                (CrmStatisticsPoolSummaryByUserRespVO) new CrmStatisticsPoolSummaryByUserRespVO()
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
    default List<CrmStatisticsPoolSummaryByUserRespVO> selectPoolCustomerTakeCountByUser(CrmStatisticsCustomerReqVO reqVO) {
        return selectPoolCustomerPutCountByUser(reqVO);
    }

    /**
     * 获取客户成交周期（按日期）
     *
     * @param reqVO 数据分析请求参数
     * @return 统计数据
     */
    List<CrmStatisticsCustomerDealCycleByDateRespVO> selectCustomerDealCycleGroupByDate(CrmStatisticsCustomerReqVO reqVO);

    /**
     * 获取客户成交周期（按用户）
     *
     * @param reqVO 数据分析请求参数
     * @return 统计数据
     */
    List<CrmStatisticsCustomerDealCycleByUserRespVO> selectCustomerDealCycleGroupByUser(CrmStatisticsCustomerReqVO reqVO);

    /**
     * 获取客户成交周期（按地区）
     *
     * @param reqVO 数据分析请求参数
     * @return 统计数据
     */
    List<CrmStatisticsCustomerDealCycleByAreaRespVO> selectCustomerDealCycleGroupByAreaId(CrmStatisticsCustomerReqVO reqVO);

    /**
     * 获取客户成交周期（按产品）
     *
     * @param reqVO 数据分析请求参数
     * @return 统计数据
     */
    List<CrmStatisticsCustomerDealCycleByProductRespVO> selectCustomerDealCycleGroupByProductId(CrmStatisticsCustomerReqVO reqVO);
}
