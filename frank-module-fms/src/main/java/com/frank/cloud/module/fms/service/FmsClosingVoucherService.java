package com.frank.cloud.module.fms.service;

import com.frank.cloud.module.fms.entity.FmsClosingVoucherDO;
import com.frank.cloud.module.fms.entity.vo.FmsClosingSchemeGenerateReqVO;
import com.frank.cloud.module.fms.entity.vo.FmsClosingVoucherGenerateReqVO;
import com.frank.cloud.module.fms.entity.vo.FmsProfitLossGenerateReqVO;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;
import java.util.Set;

public interface FmsClosingVoucherService {

    /**
     * 获取指定期间的结转凭证关联列表
     *
     * @param accountSetId 账套 Id
     * @param beginTime    期间开始时间
     * @param endTime      期间结束时间
     * @return 结转凭证关联列表
     */
    List<FmsClosingVoucherDO> getClosingVoucherListByPeriod(Long accountSetId,
                                                            LocalDateTime beginTime, LocalDateTime endTime);

    /**
     * 获取指定方案和期间的结转凭证关联列表
     *
     * @param closingId 结账方案Id
     * @param beginTime 开始时间，为空时不限制
     * @param endTime   结束时间，为空时不限制
     * @return 结转凭证关联列表
     */
    List<FmsClosingVoucherDO> getClosingVoucherListByClosingIdAndPeriod(Long closingId,
                                                                        LocalDateTime beginTime, LocalDateTime endTime);

    /**
     * 更新指定期间的结转凭证结账状态
     *
     * @param accountSetId 账套 Id
     * @param beginTime    期间开始时间
     * @param endTime      期间结束时间
     * @param closed       是否已结账
     */
    void updateClosingVoucherClosedByPeriod(Long accountSetId, LocalDateTime beginTime,
                                            LocalDateTime endTime, Boolean closed);

    /**
     * 获取方案已生成的结转凭证数量
     *
     * @param closingId 方案Id
     * @return 结转凭证数量
     */
    Long getClosingVoucherCountByClosingId(Long closingId);

    /**
     * 获取结转凭证 Id集合
     *
     * @param accountSetId 账套 Id
     * @param voucherIds   凭证 Ids
     * @return 结转凭证 Id集合
     */
    Set<Long> getClosingVoucherIdSet(Long accountSetId, Collection<Long> voucherIds);

    /**
     * 生成结转损益凭证
     *
     * @param generateReqVO 生成结转损益凭证请求
     * @param userId        用户 Id
     * @return 凭证 Id
     */
    Long generateProfitLossVoucher(FmsProfitLossGenerateReqVO generateReqVO, Long userId);

    /**
     * 生成结账方案凭证
     *
     * @param generateReqVO 生成结账方案凭证请求
     * @param userId        用户 Id
     * @return 凭证 Id
     */
    Long generateClosingSchemeVoucher(FmsClosingSchemeGenerateReqVO generateReqVO, Long userId);

    /**
     * 批量生成结转凭证
     *
     * @param generateReqVO 批量生成结转凭证请求
     * @param userId        用户 Id
     * @return 凭证 Id数组
     */
    List<Long> generateClosingVoucherList(FmsClosingVoucherGenerateReqVO generateReqVO, Long userId);
}
