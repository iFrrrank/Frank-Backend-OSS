package com.frank.cloud.module.system.mapper;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.system.entity.SystemNotifyTemplateDO;
import com.frank.cloud.module.system.entity.vo.SystemNotifyTemplatePageReqVO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface SystemNotifyTemplateMapper extends BaseMapperX<SystemNotifyTemplateDO> {

    default SystemNotifyTemplateDO selectByCode(String code) {
        return selectOne(SystemNotifyTemplateDO::getCode, code);
    }

    default PageResult<SystemNotifyTemplateDO> selectPage(SystemNotifyTemplatePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<SystemNotifyTemplateDO>()
                .likeIfPresent(SystemNotifyTemplateDO::getCode, reqVO.getCode())
                .likeIfPresent(SystemNotifyTemplateDO::getName, reqVO.getName())
                .eqIfPresent(SystemNotifyTemplateDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(SystemNotifyTemplateDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(SystemNotifyTemplateDO::getId));
    }
}
