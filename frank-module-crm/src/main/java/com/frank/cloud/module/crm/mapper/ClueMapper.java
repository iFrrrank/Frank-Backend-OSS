package com.frank.cloud.module.crm.mapper;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.MPJLambdaWrapperX;
import com.frank.cloud.module.crm.entity.ClueDO;
import com.frank.cloud.module.crm.entity.vo.CluePageReqVO;
import com.frank.cloud.module.crm.util.CrmPermissionUtils;
import com.frank.cloud.module.enums.CrmBizTypeEnum;
import com.frank.cloud.module.enums.CrmSceneTypeEnum;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ClueMapper extends BaseMapperX<ClueDO> {

    default PageResult<ClueDO> selectPage(CluePageReqVO pageReqVO, Long userId) {
        MPJLambdaWrapperX<ClueDO> query = new MPJLambdaWrapperX<>();
        // 拼接数据权限的查询条件
        CrmPermissionUtils.appendPermissionCondition(query, CrmBizTypeEnum.CRM_CLUE.getType(), ClueDO::getId, userId, pageReqVO.getSceneType());
        // 拼接自身的查询条件
        query.selectAll(ClueDO.class)
                .likeIfPresent(ClueDO::getName, pageReqVO.getName())
                .eqIfPresent(ClueDO::getTransformStatus, pageReqVO.getTransformStatus())
                .likeIfPresent(ClueDO::getTelephone, pageReqVO.getTelephone())
                .likeIfPresent(ClueDO::getMobile, pageReqVO.getMobile())
                .eqIfPresent(ClueDO::getIndustryId, pageReqVO.getIndustryId())
                .eqIfPresent(ClueDO::getLevel, pageReqVO.getLevel())
                .eqIfPresent(ClueDO::getSource, pageReqVO.getSource())
                .eqIfPresent(ClueDO::getFollowUpStatus, pageReqVO.getFollowUpStatus())
                .betweenIfPresent(ClueDO::getCreateTime, pageReqVO.getCreateTime())
                .orderByDesc(ClueDO::getId);
        return selectJoinPage(pageReqVO, ClueDO.class, query);
    }

    default Long selectCountByFollow(Long userId) {
        MPJLambdaWrapperX<ClueDO> query = new MPJLambdaWrapperX<>();
        // 我负责的 + 非公海
        CrmPermissionUtils.appendPermissionCondition(query, CrmBizTypeEnum.CRM_CLUE.getType(), ClueDO::getId, userId, CrmSceneTypeEnum.OWNER.getType());
        // 未跟进 + 未转化
        query.eq(ClueDO::getFollowUpStatus, false).eq(ClueDO::getTransformStatus, false);
        return selectCount(query);
    }
}
