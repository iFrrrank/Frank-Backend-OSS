package com.frank.cloud.module.crm.mapper;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.framework.mybatis.core.query.MPJLambdaWrapperX;
import com.frank.cloud.module.crm.entity.ContractDO;
import com.frank.cloud.module.crm.entity.ReceivableDO;
import com.frank.cloud.module.crm.entity.vo.ReceivablePageReqVO;
import com.frank.cloud.module.crm.util.CrmPermissionUtils;
import com.frank.cloud.module.enums.CrmAuditStatusEnum;
import com.frank.cloud.module.enums.CrmBizTypeEnum;
import com.frank.cloud.module.enums.CrmSceneTypeEnum;
import org.apache.ibatis.annotations.Mapper;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;

@Mapper
public interface ReceivableMapper extends BaseMapperX<ReceivableDO> {

    default Long selectCountByContractId(Long contractId) {
        return selectCount(ReceivableDO::getContractId, contractId);
    }

    default Map<Long, BigDecimal> selectReceivablePriceMapByContractId(Collection<Long> contractIds) {
        if (CollUtil.isEmpty(contractIds)) {
            return Collections.emptyMap();
        }
        // SQL sum 查询
        List<Map<String, Object>> result = selectMaps(new QueryWrapper<ReceivableDO>()
                .select("contract_id, SUM(price) AS total_price")
                // 草稿 + 审批中 + 审批通过
                .in("audit_status", CrmAuditStatusEnum.DRAFT.getStatus(), CrmAuditStatusEnum.PROCESS.getStatus(), CrmAuditStatusEnum.APPROVE.getStatus())
                .groupBy("contract_id")
                .in("contract_id", contractIds));
        // 获得金额
        return convertMap(result, obj -> (Long) obj.get("contract_id"), obj -> (BigDecimal) obj.get("total_price"));
    }

    default List<ReceivableDO> selectListByContractIdAndStatus(Long contractId, Collection<Integer> auditStatuses) {
        return selectList(new LambdaQueryWrapperX<ReceivableDO>().eq(ReceivableDO::getContractId, contractId).in(ReceivableDO::getAuditStatus, auditStatuses));
    }

    default ReceivableDO selectByNo(String no) {
        return selectOne(ReceivableDO::getNo, no);
    }

    default PageResult<ReceivableDO> selectPage(ReceivablePageReqVO pageReqVO, Long userId) {
        MPJLambdaWrapperX<ReceivableDO> query = new MPJLambdaWrapperX<>();
        // 拼接数据权限的查询条件
        CrmPermissionUtils.appendPermissionCondition(query, CrmBizTypeEnum.CRM_RECEIVABLE.getType(), ReceivableDO::getId, userId, pageReqVO.getSceneType());
        // 拼接自身的查询条件
        query.selectAll(ReceivableDO.class)
                .eqIfPresent(ReceivableDO::getNo, pageReqVO.getNo())
                .eqIfPresent(ReceivableDO::getPlanId, pageReqVO.getPlanId())
                .eqIfPresent(ReceivableDO::getContractId, pageReqVO.getContractId())
                .eqIfPresent(ReceivableDO::getAuditStatus, pageReqVO.getAuditStatus())
                .orderByDesc(ReceivableDO::getId);
        return selectJoinPage(pageReqVO, ReceivableDO.class, query);
    }

    default PageResult<ReceivableDO> selectPageByCustomerId(ReceivablePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ReceivableDO>()
                .eq(ReceivableDO::getCustomerId, reqVO.getCustomerId()) // 必须传递
                .eqIfPresent(ReceivableDO::getNo, reqVO.getNo())
                .eqIfPresent(ReceivableDO::getContractId, reqVO.getContractId())
                .eqIfPresent(ReceivableDO::getPlanId, reqVO.getPlanId())
                .orderByDesc(ReceivableDO::getId));
    }

    default Long selectCountByAudit(Long userId) {
        MPJLambdaWrapperX<ReceivableDO> query = new MPJLambdaWrapperX<>();
        // 我负责的 + 非公海
        CrmPermissionUtils.appendPermissionCondition(query, CrmBizTypeEnum.CRM_RECEIVABLE.getType(), ReceivableDO::getId, userId, CrmSceneTypeEnum.OWNER.getType());
        // 未审核
        query.eq(ContractDO::getAuditStatus, CrmAuditStatusEnum.PROCESS.getStatus());
        return selectCount(query);
    }
}
