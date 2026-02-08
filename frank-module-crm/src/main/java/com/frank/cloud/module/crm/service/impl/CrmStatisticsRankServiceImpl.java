package com.frank.cloud.module.crm.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.frank.cloud.framework.common.util.collection.MapUtils;
import com.frank.cloud.module.api.AdminUserApi;
import com.frank.cloud.module.api.DeptApi;
import com.frank.cloud.module.api.dto.AdminUserRespDTO;
import com.frank.cloud.module.api.dto.DeptRespDTO;
import com.frank.cloud.module.crm.entity.vo.CrmStatisticsRankReqVO;
import com.frank.cloud.module.crm.entity.vo.CrmStatisticsRankRespVO;
import com.frank.cloud.module.crm.mapper.CrmStatisticsRankMapper;
import com.frank.cloud.module.crm.service.CrmStatisticsRankService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSet;

@Service
public class CrmStatisticsRankServiceImpl implements CrmStatisticsRankService {

    @Resource
    private CrmStatisticsRankMapper rankMapper;

    @Resource
    private AdminUserApi adminUserApi;

    @Resource
    private DeptApi deptApi;

    /**
     * 获取合同金额排行榜
     *
     * @param rankingReqVO 合同金额排行请求
     * @return 合同金额排行榜
     */
    @Override
    public List<CrmStatisticsRankRespVO> getContractPriceRank(CrmStatisticsRankReqVO rankingReqVO) {
        return getRank(rankingReqVO, rankMapper::selectContractPriceRank);
    }

    /**
     * 获取回款金额排行榜
     *
     * @param rankingReqVO 回款金额排行请求
     * @return 回款金额排行榜
     */
    @Override
    public List<CrmStatisticsRankRespVO> getReceivablePriceRank(CrmStatisticsRankReqVO rankingReqVO) {
        return getRank(rankingReqVO, rankMapper::selectReceivablePriceRank);
    }

    /**
     * 获取签约合同数量排行榜
     *
     * @param rankingReqVO 签约合同数量排行请求
     * @return 签约合同数量排行榜
     */
    @Override
    public List<CrmStatisticsRankRespVO> getContractCountRank(CrmStatisticsRankReqVO rankingReqVO) {
        return getRank(rankingReqVO, rankMapper::selectContractCountRank);
    }

    /**
     * 获取产品销量排行榜
     *
     * @param rankingReqVO 产品销量排行请求
     * @return 产品销量排行榜
     */
    @Override
    public List<CrmStatisticsRankRespVO> getProductSalesRank(CrmStatisticsRankReqVO rankingReqVO) {
        return getRank(rankingReqVO, rankMapper::selectProductSalesRank);
    }

    /**
     * 获取新增客户排行榜
     *
     * @param rankingReqVO 新增客户排行请求
     * @return 新增客户排行榜
     */
    @Override
    public List<CrmStatisticsRankRespVO> getCustomerCountRank(CrmStatisticsRankReqVO rankingReqVO) {
        return getRank(rankingReqVO, rankMapper::selectCustomerCountRank);
    }

    /**
     * 获取新增联系人数排行榜
     *
     * @param rankingReqVO 新增联系人数排行请求
     * @return 新增联系人数排行榜
     */
    @Override
    public List<CrmStatisticsRankRespVO> getContactsCountRank(CrmStatisticsRankReqVO rankingReqVO) {
        return getRank(rankingReqVO, rankMapper::selectContactsCountRank);
    }

    /**
     * 获取跟进次数排行榜
     *
     * @param rankingReqVO 跟进次数排行请求
     * @return 跟进次数排行榜
     */
    @Override
    public List<CrmStatisticsRankRespVO> getFollowCountRank(CrmStatisticsRankReqVO rankingReqVO) {
        return getRank(rankingReqVO, rankMapper::selectFollowCountRank);
    }

    /**
     * 获取跟进客户数排行榜
     *
     * @param rankingReqVO 跟进客户数排行请求
     * @return 跟进客户数排行榜
     */
    @Override
    public List<CrmStatisticsRankRespVO> getFollowCustomerCountRank(CrmStatisticsRankReqVO rankingReqVO) {
        return getRank(rankingReqVO, rankMapper::selectFollowCustomerCountRank);
    }

    /**
     * 获取排行榜数据
     *
     * @param rankReqVO    排行榜统计请求
     * @param rankFunction 排行榜方法
     * @return 排行榜数据
     */
    private List<CrmStatisticsRankRespVO> getRank(CrmStatisticsRankReqVO rankReqVO, Function<CrmStatisticsRankReqVO, List<CrmStatisticsRankRespVO>> rankFunction) {
        // 1. 获取用户 Id 数组
        rankReqVO.setUserIds(getUserIds(rankReqVO.getDeptId()));
        if (CollUtil.isEmpty(rankReqVO.getUserIds())) {
            return Collections.emptyList();
        }
        // 2. 获取排行数据
        List<CrmStatisticsRankRespVO> ranks = rankFunction.apply(rankReqVO);
        if (CollUtil.isEmpty(ranks)) {
            return Collections.emptyList();
        }
        ranks.sort(Comparator.comparing(CrmStatisticsRankRespVO::getCount).reversed());
        // 3. 拼接用户信息
        appendUserInfo(ranks);
        return ranks;
    }

    /**
     * 拼接用户信息（昵称、部门）
     *
     * @param ranks 排行榜数据
     */
    private void appendUserInfo(List<CrmStatisticsRankRespVO> ranks) {
        Map<Long, AdminUserRespDTO> userMap = adminUserApi.getUserMap(convertSet(ranks, CrmStatisticsRankRespVO::getOwnerUserId));
        Map<Long, DeptRespDTO> deptMap = deptApi.getDeptMap(convertSet(userMap.values(), AdminUserRespDTO::getDeptId));
        ranks.forEach(rank -> MapUtils.findAndThen(userMap, rank.getOwnerUserId(), user -> {
            rank.setNickname(user.getNickname());
            MapUtils.findAndThen(deptMap, user.getDeptId(), dept -> rank.setDeptName(dept.getName()));
        }));
    }

    /**
     * 获取部门下的用户 Id 数组，包括子部门的
     *
     * @param deptId 部门 Id
     * @return 用户 Id 数组
     */
    public List<Long> getUserIds(Long deptId) {
        // 1. 获取部门列表
        List<Long> deptIds = convertList(deptApi.getChildDeptList(deptId).getCheckedData(), DeptRespDTO::getId);
        deptIds.add(deptId);
        // 2. 获取用户 Id
        return convertList(adminUserApi.getUserListByDeptIds(deptIds).getCheckedData(), AdminUserRespDTO::getId);
    }
}
