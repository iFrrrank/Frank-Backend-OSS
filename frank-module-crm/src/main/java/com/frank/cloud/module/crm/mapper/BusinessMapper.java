package com.frank.cloud.module.crm.mapper;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.framework.mybatis.core.query.MPJLambdaWrapperX;
import com.frank.cloud.module.crm.entity.BusinessDO;
import com.frank.cloud.module.crm.entity.vo.BusinessPageReqVO;
import com.frank.cloud.module.crm.entity.vo.StatisticsFunnelReqVO;
import com.frank.cloud.module.crm.util.CrmPermissionUtils;
import com.frank.cloud.module.enums.CrmBizTypeEnum;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;
import java.util.List;

@Mapper
public interface BusinessMapper extends BaseMapperX<BusinessDO> {

    default PageResult<BusinessDO> selectPage(BusinessPageReqVO pageReqVO, Long userId) {
        MPJLambdaWrapperX<BusinessDO> query = new MPJLambdaWrapperX<>();
        // 拼接数据权限的查询条件
        CrmPermissionUtils.appendPermissionCondition(query, CrmBizTypeEnum.CRM_BUSINESS.getType(), BusinessDO::getId, userId, pageReqVO.getSceneType());
        // 拼接自身的查询条件
        query.selectAll(BusinessDO.class).likeIfPresent(BusinessDO::getName, pageReqVO.getName()).orderByDesc(BusinessDO::getId);
        return selectJoinPage(pageReqVO, BusinessDO.class, query);
    }

    default PageResult<BusinessDO> selectPage(StatisticsFunnelReqVO pageVO) {
        return selectPage(pageVO, new LambdaQueryWrapperX<BusinessDO>()
                .in(BusinessDO::getOwnerUserId, pageVO.getUserIds())
                .betweenIfPresent(BusinessDO::getCreateTime, pageVO.getTimes()));
    }

    default PageResult<BusinessDO> selectPageByCustomerId(BusinessPageReqVO pageReqVO) {
        return selectPage(pageReqVO, new LambdaQueryWrapperX<BusinessDO>().eq(BusinessDO::getCustomerId, pageReqVO.getCustomerId())
                .likeIfPresent(BusinessDO::getName, pageReqVO.getName()).orderByDesc(BusinessDO::getId));
    }

    default PageResult<BusinessDO> selectPageByContactId(BusinessPageReqVO pageReqVO, Collection<Long> businessIds) {
        return selectPage(pageReqVO, new LambdaQueryWrapperX<BusinessDO>().in(BusinessDO::getId, businessIds)
                .likeIfPresent(BusinessDO::getName, pageReqVO.getName()).orderByDesc(BusinessDO::getId));
    }

    default int updateOwnerUserIdById(Long id, Long ownerUserId) {
        return update(new LambdaUpdateWrapper<BusinessDO>().eq(BusinessDO::getId, id).set(BusinessDO::getOwnerUserId, ownerUserId));
    }

    default Long selectCountByStatusTypeId(Long statusTypeId) {
        return selectCount(BusinessDO::getStatusTypeId, statusTypeId);
    }

    default List<BusinessDO> selectListByCustomerIdOwnerUserId(Long customerId, Long ownerUserId) {
        return selectList(new LambdaQueryWrapperX<BusinessDO>().eq(BusinessDO::getCustomerId, customerId).eq(BusinessDO::getOwnerUserId, ownerUserId));
    }
}
