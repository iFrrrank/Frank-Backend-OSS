package com.frank.cloud.module.crm.mapper;

import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.ObjUtil;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.framework.mybatis.core.query.MPJLambdaWrapperX;
import com.frank.cloud.module.crm.entity.ClueDO;
import com.frank.cloud.module.crm.entity.CustomerDO;
import com.frank.cloud.module.crm.entity.CustomerPoolConfigDO;
import com.frank.cloud.module.crm.entity.vo.CustomerPageReqVO;
import com.frank.cloud.module.crm.util.CrmPermissionUtils;
import com.frank.cloud.module.enums.CrmBizTypeEnum;
import com.frank.cloud.module.enums.CrmSceneTypeEnum;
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

    static MPJLambdaWrapperX<CustomerDO> buildPutPoolRemindCustomerQuery(CustomerPageReqVO pageReqVO, CustomerPoolConfigDO poolConfig, Long ownerUserId) {
        MPJLambdaWrapperX<CustomerDO> query = new MPJLambdaWrapperX<>();
        // 拼接数据权限的查询条件
        CrmPermissionUtils.appendPermissionCondition(query, CrmBizTypeEnum.CRM_CUSTOMER.getType(), CustomerDO::getId, ownerUserId, pageReqVO.getSceneType());

        // 未锁定 + 未成交
        query.eq(CustomerDO::getLockStatus, false).eq(CustomerDO::getDealStatus, false);

        // 情况一：未成交提醒日期区间
        Integer dealExpireDays = poolConfig.getDealExpireDays();
        LocalDateTime startDealRemindTime = LocalDateTime.now().minusDays(dealExpireDays);
        LocalDateTime endDealRemindTime = LocalDateTime.now().minusDays(Math.max(dealExpireDays - poolConfig.getNotifyDays(), 0));
        // 情况二：未跟进提醒日期区间
        Integer contactExpireDays = poolConfig.getContactExpireDays();
        LocalDateTime startContactRemindTime = LocalDateTime.now().minusDays(contactExpireDays);
        LocalDateTime endContactRemindTime = LocalDateTime.now().minusDays(Math.max(contactExpireDays - poolConfig.getNotifyDays(), 0));
        query.and(q -> {
            // 情况：成交超时提醒 | 跟进超时提醒
            q.between(CustomerDO::getOwnerTime, startDealRemindTime, endDealRemindTime).or(w ->
                    w.between(CustomerDO::getOwnerTime, startContactRemindTime, endContactRemindTime).and(p ->
                            p.between(CustomerDO::getContactLastTime, startContactRemindTime, endContactRemindTime).or().isNull(CustomerDO::getContactLastTime)));
        });
        return query;
    }

    default PageResult<CustomerDO> selectPutPoolRemindCustomerPage(CustomerPageReqVO pageReqVO, CustomerPoolConfigDO poolConfig, Long ownerUserId) {
        final MPJLambdaWrapperX<CustomerDO> query = buildPutPoolRemindCustomerQuery(pageReqVO, poolConfig, ownerUserId);
        return selectJoinPage(pageReqVO, CustomerDO.class, query.selectAll(CustomerDO.class));
    }

    default Long selectPutPoolRemindCustomerCount(CustomerPageReqVO pageReqVO, CustomerPoolConfigDO poolConfig, Long userId) {
        final MPJLambdaWrapperX<CustomerDO> query = buildPutPoolRemindCustomerQuery(pageReqVO, poolConfig, userId);
        return selectCount(query);
    }

    default Long selectCountByTodayContact(Long ownerUserId) {
        MPJLambdaWrapperX<CustomerDO> query = new MPJLambdaWrapperX<>();
        // 我负责的 + 非公海
        CrmPermissionUtils.appendPermissionCondition(query, CrmBizTypeEnum.CRM_CUSTOMER.getType(), CustomerDO::getId, ownerUserId, CrmSceneTypeEnum.OWNER.getType());
        // 今天需联系
        LocalDateTime beginOfToday = LocalDateTimeUtil.beginOfDay(LocalDateTime.now());
        LocalDateTime endOfToday = LocalDateTimeUtil.endOfDay(LocalDateTime.now());
        query.between(CustomerDO::getContactNextTime, beginOfToday, endOfToday);
        return selectCount(query);
    }

    default Long selectCountByFollow(Long ownerUserId) {
        MPJLambdaWrapperX<CustomerDO> query = new MPJLambdaWrapperX<>();
        // 我负责的 + 非公海
        CrmPermissionUtils.appendPermissionCondition(query, CrmBizTypeEnum.CRM_CUSTOMER.getType(), CustomerDO::getId, ownerUserId, CrmSceneTypeEnum.OWNER.getType());
        // 未跟进
        query.eq(ClueDO::getFollowUpStatus, false);
        return selectCount(query);
    }

    default CustomerDO selectByCustomerName(String name) {
        return selectOne(CustomerDO::getName, name);
    }

    default Long selectCountByLockStatusAndOwnerUserId(Boolean lockStatus, Long ownerUserId) {
        return selectCount(new LambdaUpdateWrapper<CustomerDO>().eq(CustomerDO::getLockStatus, lockStatus).eq(CustomerDO::getOwnerUserId, ownerUserId));
    }

    default int updateOwnerUserIdById(Long id, Long ownerUserId) {
        return update(new LambdaUpdateWrapper<CustomerDO>().eq(CustomerDO::getId, id).set(CustomerDO::getOwnerUserId, ownerUserId));
    }
}
