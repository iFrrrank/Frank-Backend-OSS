package com.frank.cloud.module.system.mapper;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.system.entity.SystemSmsTemplateDO;
import com.frank.cloud.module.system.entity.vo.SystemSmsTemplatePageReqVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface SystemSmsTemplateMapper extends BaseMapperX<SystemSmsTemplateDO> {

    default SystemSmsTemplateDO selectByCode(String code) {
        return selectOne(SystemSmsTemplateDO::getCode, code);
    }

    default Long selectCountByChannelId(Long channelId) {
        return selectCount(SystemSmsTemplateDO::getChannelId, channelId);
    }

    default List<SystemSmsTemplateDO> selectListByStatus(Integer status) {
        return selectList(SystemSmsTemplateDO::getStatus, status);
    }

    default PageResult<SystemSmsTemplateDO> selectPage(SystemSmsTemplatePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<SystemSmsTemplateDO>()
                .eqIfPresent(SystemSmsTemplateDO::getType, reqVO.getType())
                .eqIfPresent(SystemSmsTemplateDO::getStatus, reqVO.getStatus())
                .likeIfPresent(SystemSmsTemplateDO::getCode, reqVO.getCode())
                .likeIfPresent(SystemSmsTemplateDO::getContent, reqVO.getContent())
                .likeIfPresent(SystemSmsTemplateDO::getApiTemplateId, reqVO.getApiTemplateId())
                .eqIfPresent(SystemSmsTemplateDO::getChannelId, reqVO.getChannelId())
                .betweenIfPresent(SystemSmsTemplateDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(SystemSmsTemplateDO::getId));
    }
}
