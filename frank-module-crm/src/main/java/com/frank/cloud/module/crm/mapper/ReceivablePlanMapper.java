package com.frank.cloud.module.crm.mapper;

import cn.hutool.core.date.LocalDateTimeUtil;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.MPJLambdaWrapperX;
import com.frank.cloud.module.crm.entity.ContractDO;
import com.frank.cloud.module.crm.entity.ReceivablePlanDO;
import com.frank.cloud.module.crm.entity.vo.ReceivablePlanPageReqVO;
import com.frank.cloud.module.crm.util.CrmPermissionUtils;
import com.frank.cloud.module.enums.CrmBizTypeEnum;
import com.frank.cloud.module.enums.CrmSceneTypeEnum;
import org.apache.ibatis.annotations.Mapper;

import java.time.LocalDateTime;
import java.util.Objects;

@Mapper
public interface ReceivablePlanMapper extends BaseMapperX<ReceivablePlanDO> {

    default ReceivablePlanDO selectMaxPeriodByContractId(Long contractId) {
        return selectOne(new MPJLambdaWrapperX<ReceivablePlanDO>()
                .eq(ReceivablePlanDO::getContractId, contractId)
                .orderByDesc(ReceivablePlanDO::getPeriod)
                .last("LIMIT 1"));
    }

    default PageResult<ReceivablePlanDO> selectPage(ReceivablePlanPageReqVO pageReqVO, Long userId) {
        MPJLambdaWrapperX<ReceivablePlanDO> query = new MPJLambdaWrapperX<>();
        // 拼接数据权限的查询条件
        CrmPermissionUtils.appendPermissionCondition(query, CrmBizTypeEnum.CRM_RECEIVABLE_PLAN.getType(), ReceivablePlanDO::getId, userId, pageReqVO.getSceneType());
        // 拼接自身的查询条件
        query.selectAll(ReceivablePlanDO.class)
                .eqIfPresent(ReceivablePlanDO::getCustomerId, pageReqVO.getCustomerId())
                .eqIfPresent(ReceivablePlanDO::getContractId, pageReqVO.getContractId())
                .orderByDesc(ReceivablePlanDO::getPeriod);
        if (Objects.nonNull(pageReqVO.getContractNo())) { // 根据合同编号检索
            query.innerJoin(ContractDO.class, on ->
                    on.like(ContractDO::getNo, pageReqVO.getContractNo()).eq(ContractDO::getId, ReceivablePlanDO::getContractId));
        }

        // Backlog: 回款提醒类型
        LocalDateTime beginOfToday = LocalDateTimeUtil.beginOfDay(LocalDateTime.now());
        // 待回款
        if (ReceivablePlanPageReqVO.REMIND_TYPE_NEEDED.equals(pageReqVO.getRemindType())) {
            // 查询条件：未回款 + 提醒时间 <= 当前时间（反过来即当前时间 >= 提醒时间，已经到达提醒的时间点）
            // 未回款 & 今天开始提醒
            query.isNull(ReceivablePlanDO::getReceivableId).le(ReceivablePlanDO::getRemindTime, beginOfToday);
        } else if (ReceivablePlanPageReqVO.REMIND_TYPE_EXPIRED.equals(pageReqVO.getRemindType())) { // 已逾期
            // 查询条件：未回款 + 回款时间 < 当前时间（反过来即当前时间 > 回款时间，已经过了回款时间点）
            // 未回款 & 已逾期
            query.isNull(ReceivablePlanDO::getReceivableId).lt(ReceivablePlanDO::getReturnTime, beginOfToday);
        } else if (ReceivablePlanPageReqVO.REMIND_TYPE_RECEIVED.equals(pageReqVO.getRemindType())) {
            // 已回款
            query.isNotNull(ReceivablePlanDO::getReceivableId);
        }
        return selectJoinPage(pageReqVO, ReceivablePlanDO.class, query);
    }

    default PageResult<ReceivablePlanDO> selectPageByCustomerId(ReceivablePlanPageReqVO reqVO) {
        MPJLambdaWrapperX<ReceivablePlanDO> query = new MPJLambdaWrapperX<>();
        // 根据合同编号检索
        if (Objects.nonNull(reqVO.getContractNo())) {
            query.innerJoin(ContractDO.class, on ->
                    on.like(ContractDO::getNo, reqVO.getContractNo()).eq(ContractDO::getId, ReceivablePlanDO::getContractId));
        }
        query.eq(ReceivablePlanDO::getCustomerId, reqVO.getCustomerId()) // 必须传递
                .eqIfPresent(ReceivablePlanDO::getContractId, reqVO.getContractId())
                .orderByDesc(ReceivablePlanDO::getPeriod);
        return selectJoinPage(reqVO, ReceivablePlanDO.class, query);
    }

    default Long selectReceivablePlanCountByRemind(Long userId) {
        MPJLambdaWrapperX<ReceivablePlanDO> query = new MPJLambdaWrapperX<>();
        // 我负责的 + 非公海
        CrmPermissionUtils.appendPermissionCondition(query, CrmBizTypeEnum.CRM_RECEIVABLE_PLAN.getType(), ReceivablePlanDO::getId, userId, CrmSceneTypeEnum.OWNER.getType());
        // 未回款 + 已逾期 + 今天开始提醒
        LocalDateTime beginOfToday = LocalDateTimeUtil.beginOfDay(LocalDateTime.now());
        query.isNull(ReceivablePlanDO::getReceivableId) // 未回款
                .lt(ReceivablePlanDO::getReturnTime, beginOfToday) // 已逾期
                .lt(ReceivablePlanDO::getRemindTime, beginOfToday); // 今天开始提醒
        return selectCount(query);
    }
}
