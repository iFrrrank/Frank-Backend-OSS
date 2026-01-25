package com.frank.cloud.module.crm.mapper;

import cn.hutool.core.date.LocalDateTimeUtil;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.framework.mybatis.core.query.MPJLambdaWrapperX;
import com.frank.cloud.module.crm.entity.ContractConfigDO;
import com.frank.cloud.module.crm.entity.ContractDO;
import com.frank.cloud.module.crm.entity.vo.ContractPageReqVO;
import com.frank.cloud.module.crm.util.CrmPermissionUtils;
import com.frank.cloud.module.enums.CrmAuditStatusEnum;
import com.frank.cloud.module.enums.CrmBizTypeEnum;
import com.frank.cloud.module.enums.CrmSceneTypeEnum;
import org.apache.ibatis.annotations.Mapper;

import java.time.LocalDateTime;
import java.util.List;

@Mapper
public interface ContractMapper extends BaseMapperX<ContractDO> {

    default Long selectCountByBusinessId(Long businessId) {
        return selectCount(ContractDO::getBusinessId, businessId);
    }

    default Long selectCountByContactId(Long contactId) {
        return selectCount(ContractDO::getSignContactId, contactId);
    }

    default ContractDO selectByNo(String no) {
        return selectOne(ContractDO::getNo, no);
    }

    default PageResult<ContractDO> selectPage(ContractPageReqVO pageReqVO, Long userId, ContractConfigDO config) {
        MPJLambdaWrapperX<ContractDO> query = new MPJLambdaWrapperX<>();
        // 拼接数据权限的查询条件
        CrmPermissionUtils.appendPermissionCondition(query, CrmBizTypeEnum.CRM_CONTRACT.getType(), ContractDO::getId, userId, pageReqVO.getSceneType());
        // 拼接自身的查询条件
        query.selectAll(ContractDO.class)
                .likeIfPresent(ContractDO::getNo, pageReqVO.getNo())
                .likeIfPresent(ContractDO::getName, pageReqVO.getName())
                .eqIfPresent(ContractDO::getCustomerId, pageReqVO.getCustomerId())
                .eqIfPresent(ContractDO::getBusinessId, pageReqVO.getBusinessId())
                .eqIfPresent(ContractDO::getAuditStatus, pageReqVO.getAuditStatus())
                .orderByDesc(ContractDO::getId);

        // Backlog: 即将到期的合同
        LocalDateTime beginOfToday = LocalDateTimeUtil.beginOfDay(LocalDateTime.now());
        LocalDateTime endOfToday = LocalDateTimeUtil.endOfDay(LocalDateTime.now());
        // 即将到期
        if (ContractPageReqVO.EXPIRY_TYPE_ABOUT_TO_EXPIRE.equals(pageReqVO.getExpiryType())) {
            query.eq(ContractDO::getAuditStatus, CrmAuditStatusEnum.APPROVE.getStatus()).between(ContractDO::getEndTime, beginOfToday, endOfToday.plusDays(config.getNotifyDays()));
        } else if (ContractPageReqVO.EXPIRY_TYPE_EXPIRED.equals(pageReqVO.getExpiryType())) {
            // 已到期
            query.eq(ContractDO::getAuditStatus, CrmAuditStatusEnum.APPROVE.getStatus()).lt(ContractDO::getEndTime, endOfToday);
        }
        return selectJoinPage(pageReqVO, ContractDO.class, query);
    }

    default PageResult<ContractDO> selectPageByCustomerId(ContractPageReqVO pageReqVO) {
        return selectPage(pageReqVO, new LambdaQueryWrapperX<ContractDO>()
                .eq(ContractDO::getCustomerId, pageReqVO.getCustomerId())
                .likeIfPresent(ContractDO::getNo, pageReqVO.getNo())
                .likeIfPresent(ContractDO::getName, pageReqVO.getName())
                .eqIfPresent(ContractDO::getCustomerId, pageReqVO.getCustomerId())
                .eqIfPresent(ContractDO::getBusinessId, pageReqVO.getBusinessId())
                .orderByDesc(ContractDO::getId));
    }

    default PageResult<ContractDO> selectPageByBusinessId(ContractPageReqVO pageReqVO) {
        return selectPage(pageReqVO, new LambdaQueryWrapperX<ContractDO>()
                .eq(ContractDO::getBusinessId, pageReqVO.getBusinessId())
                .likeIfPresent(ContractDO::getNo, pageReqVO.getNo())
                .likeIfPresent(ContractDO::getName, pageReqVO.getName())
                .eqIfPresent(ContractDO::getCustomerId, pageReqVO.getCustomerId())
                .eqIfPresent(ContractDO::getBusinessId, pageReqVO.getBusinessId())
                .orderByDesc(ContractDO::getId));
    }

    default Long selectCountByAudit(Long userId) {
        MPJLambdaWrapperX<ContractDO> query = new MPJLambdaWrapperX<>();
        // 我负责的 + 非公海
        CrmPermissionUtils.appendPermissionCondition(query, CrmBizTypeEnum.CRM_CONTRACT.getType(), ContractDO::getId, userId, CrmSceneTypeEnum.OWNER.getType());
        // 未审核
        query.eq(ContractDO::getAuditStatus, CrmAuditStatusEnum.PROCESS.getStatus());
        return selectCount(query);
    }

    default Long selectCountByRemind(Long userId, ContractConfigDO config) {
        MPJLambdaWrapperX<ContractDO> query = new MPJLambdaWrapperX<>();
        // 我负责的 + 非公海
        CrmPermissionUtils.appendPermissionCondition(query, CrmBizTypeEnum.CRM_CONTRACT.getType(), ContractDO::getId, userId, CrmSceneTypeEnum.OWNER.getType());
        // 即将到期
        LocalDateTime beginOfToday = LocalDateTimeUtil.beginOfDay(LocalDateTime.now());
        LocalDateTime endOfToday = LocalDateTimeUtil.endOfDay(LocalDateTime.now());
        // 必须审批通过！
        query.eq(ContractDO::getAuditStatus, CrmAuditStatusEnum.APPROVE.getStatus()).between(ContractDO::getEndTime, beginOfToday, endOfToday.plusDays(config.getNotifyDays()));
        return selectCount(query);
    }

    default List<ContractDO> selectListByCustomerIdOwnerUserId(Long customerId, Long ownerUserId) {
        return selectList(new LambdaQueryWrapperX<ContractDO>().eq(ContractDO::getCustomerId, customerId).eq(ContractDO::getOwnerUserId, ownerUserId));
    }
}
