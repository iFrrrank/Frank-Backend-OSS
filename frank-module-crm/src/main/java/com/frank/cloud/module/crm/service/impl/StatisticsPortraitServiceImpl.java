package com.frank.cloud.module.crm.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.ListUtil;
import cn.hutool.core.util.ObjUtil;
import com.frank.cloud.framework.ip.Area;
import com.frank.cloud.framework.ip.enums.AreaTypeEnum;
import com.frank.cloud.framework.ip.utils.AreaUtils;
import com.frank.cloud.module.api.AdminUserApi;
import com.frank.cloud.module.api.DeptApi;
import com.frank.cloud.module.api.dto.AdminUserRespDTO;
import com.frank.cloud.module.api.dto.DeptRespDTO;
import com.frank.cloud.module.crm.entity.vo.StatisticCustomerAreaRespVO;
import com.frank.cloud.module.crm.entity.vo.StatisticCustomerIndustryRespVO;
import com.frank.cloud.module.crm.entity.vo.StatisticCustomerLevelRespVO;
import com.frank.cloud.module.crm.entity.vo.StatisticCustomerSourceRespVO;
import com.frank.cloud.module.crm.entity.vo.StatisticsPortraitReqVO;
import com.frank.cloud.module.crm.mapper.StatisticsPortraitMapper;
import com.frank.cloud.module.crm.service.StatisticsPortraitService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;

@Service
public class StatisticsPortraitServiceImpl implements StatisticsPortraitService {

    @Resource
    private StatisticsPortraitMapper portraitMapper;

    @Resource
    private AdminUserApi adminUserApi;

    @Resource
    private DeptApi deptApi;

    /**
     * 获取客户地区统计数据
     *
     * @param reqVO 客户地区统计请求
     * @return 客户地区统计数据
     */
    @Override
    public List<StatisticCustomerAreaRespVO> getCustomerSummaryByArea(StatisticsPortraitReqVO reqVO) {
        // 1. 获得用户编号数组
        List<Long> userIds = getUserIds(reqVO);
        if (CollUtil.isEmpty(userIds)) {
            return Collections.emptyList();
        }
        reqVO.setUserIds(userIds);

        // 2. 获取客户地区统计数据
        List<StatisticCustomerAreaRespVO> list = portraitMapper.selectSummaryListGroupByAreaId(reqVO);
        if (CollUtil.isEmpty(list)) {
            return Collections.emptyList();
        }

        // 3. 拼接数据
        List<Area> areaList = AreaUtils.getByType(AreaTypeEnum.PROVINCE, area -> area);
        Map<Integer, Area> areaMap = convertMap(areaList, Area::getId);
        return convertList(list, item -> {
            Integer parentId = AreaUtils.getParentIdByType(item.getAreaId(), AreaTypeEnum.PROVINCE);
            if (parentId != null) {
                Area area = areaMap.get(parentId);
                if (area != null) {
                    item.setAreaId(parentId).setAreaName(area.getName());
                    return item;
                }
            }
            // 找不到，归到未知
            return item.setAreaId(null).setAreaName("未知");
        });
    }

    /**
     * 获取客户行业统计数据
     *
     * @param reqVO 客户行业统计请求
     * @return 客户行业统计数据
     */
    @Override
    public List<StatisticCustomerIndustryRespVO> getCustomerSummaryByIndustry(StatisticsPortraitReqVO reqVO) {
        // 1. 获得用户 Id 数组
        List<Long> userIds = getUserIds(reqVO);
        if (CollUtil.isEmpty(userIds)) {
            return Collections.emptyList();
        }
        reqVO.setUserIds(userIds);

        // 2. 获取客户行业统计数据
        return portraitMapper.selectCustomerIndustryListGroupByIndustryId(reqVO);
    }

    /**
     * 获取客户级别统计数据
     *
     * @param reqVO 客户级别统计请求
     * @return 客户级别统计数据
     */
    @Override
    public List<StatisticCustomerLevelRespVO> getCustomerSummaryByLevel(StatisticsPortraitReqVO reqVO) {
        // 1. 获得用户 Id 数组
        List<Long> userIds = getUserIds(reqVO);
        if (CollUtil.isEmpty(userIds)) {
            return Collections.emptyList();
        }
        reqVO.setUserIds(userIds);

        // 2. 获取客户级别统计数据
        return portraitMapper.selectCustomerLevelListGroupByLevel(reqVO);
    }

    /**
     * 获取客户来源统计数据
     *
     * @param reqVO 客户来源统计请求
     * @return 客户来源统计数据
     */
    @Override
    public List<StatisticCustomerSourceRespVO> getCustomerSummaryBySource(StatisticsPortraitReqVO reqVO) {
        // 1. 获得用户编号数组
        List<Long> userIds = getUserIds(reqVO);
        if (CollUtil.isEmpty(userIds)) {
            return Collections.emptyList();
        }
        reqVO.setUserIds(userIds);

        // 2. 获取客户行业统计数据
        return portraitMapper.selectCustomerSourceListGroupBySource(reqVO);
    }

    /**
     * 获取用户 Id 数组。如果用户 Id 为空, 则获得部门下的用户 Id 数组，包括子部门的所有用户 Id
     *
     * @param reqVO 请求参数
     * @return 用户 Id 数组
     */
    private List<Long> getUserIds(StatisticsPortraitReqVO reqVO) {
        // 情况一：选中某个用户
        if (ObjUtil.isNotNull(reqVO.getUserId())) {
            return ListUtil.of(reqVO.getUserId());
        }
        // 情况二：选中某个部门
        // 2.1 获得部门列表
        List<Long> deptIds = convertList(deptApi.getChildDeptList(reqVO.getDeptId()).getCheckedData(), DeptRespDTO::getId);
        deptIds.add(reqVO.getDeptId());
        // 2.2 获得用户 Id
        return convertList(adminUserApi.getUserListByDeptIds(deptIds).getCheckedData(), AdminUserRespDTO::getId);
    }
}
