package com.frank.cloud.module.crm.mapper;

import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.ObjUtil;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.framework.mybatis.core.query.MPJLambdaWrapperX;
import com.frank.cloud.module.crm.entity.CustomerDO;
import com.frank.cloud.module.crm.entity.vo.CustomerPageReqVO;
import com.frank.cloud.module.crm.util.CrmPermissionUtils;
import com.frank.cloud.module.enums.CrmBizTypeEnum;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.lang.Nullable;
import org.springframework.util.Assert;

import java.time.LocalDateTime;

@Mapper
public interface CustomerMapper extends BaseMapperX<CustomerDO> {

    default Long selectCountByDealStatusAndOwnerUserId(@Nullable Boolean dealStatus, Long ownerUserId) {
        return selectCount(new LambdaQueryWrapperX<CustomerDO>().eqIfPresent(CustomerDO::getDealStatus, dealStatus).eq(CustomerDO::getOwnerUserId, ownerUserId));
    }

    default PageResult<CustomerDO> selectPage(CustomerPageReqVO pageReqVO, Long ownerUserId) {
        MPJLambdaWrapperX<CustomerDO> query = new MPJLambdaWrapperX<>();
        // 拼接数据权限的查询条件
        if (Boolean.TRUE.equals(pageReqVO.getPool())) {
            query.isNull(CustomerDO::getOwnerUserId);
        } else {
            CrmPermissionUtils.appendPermissionCondition(query, CrmBizTypeEnum.CRM_CUSTOMER.getType(), CustomerDO::getId, ownerUserId, pageReqVO.getSceneType());
        }
        // 拼接自身的查询条件
        query.selectAll(CustomerDO.class)
                .likeIfPresent(CustomerDO::getName, pageReqVO.getName())
                .eqIfPresent(CustomerDO::getMobile, pageReqVO.getMobile())
                .eqIfPresent(CustomerDO::getIndustryId, pageReqVO.getIndustryId())
                .eqIfPresent(CustomerDO::getLevel, pageReqVO.getLevel())
                .eqIfPresent(CustomerDO::getSource, pageReqVO.getSource())
                .eqIfPresent(CustomerDO::getFollowUpStatus, pageReqVO.getFollowUpStatus());

        // backlog 查询
        if (ObjUtil.isNotNull(pageReqVO.getContactStatus())) {
            Assert.isNull(pageReqVO.getPool(), "pool 必须是 null");
            LocalDateTime beginOfToday = LocalDateTimeUtil.beginOfDay(LocalDateTime.now());
            LocalDateTime endOfToday = LocalDateTimeUtil.endOfDay(LocalDateTime.now());
            // 今天需联系
            if (pageReqVO.getContactStatus().equals(CustomerPageReqVO.CONTACT_TODAY)) {
                query.between(CustomerDO::getContactNextTime, beginOfToday, endOfToday);
            } else if (pageReqVO.getContactStatus().equals(CustomerPageReqVO.CONTACT_EXPIRED)) {
                // 已逾期
                query.lt(CustomerDO::getContactNextTime, beginOfToday);
            } else if (pageReqVO.getContactStatus().equals(CustomerPageReqVO.CONTACT_ALREADY)) {
                // 已联系
                query.between(CustomerDO::getContactLastTime, beginOfToday, endOfToday);
            } else {
                throw new IllegalArgumentException("未知联系状态：" + pageReqVO.getContactStatus());
            }
        }
        return selectJoinPage(pageReqVO, CustomerDO.class, query);
    }
}
