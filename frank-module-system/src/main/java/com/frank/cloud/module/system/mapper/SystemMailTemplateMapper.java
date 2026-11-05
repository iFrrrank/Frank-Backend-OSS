package com.frank.cloud.module.system.mapper;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.system.entity.SystemMailTemplateDO;
import com.frank.cloud.module.system.entity.vo.SystemMailTemplatePageReqVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface SystemMailTemplateMapper extends BaseMapperX<SystemMailTemplateDO> {

    default Long selectCountByAccountId(Long accountId) {
        return selectCount(SystemMailTemplateDO::getAccountId, accountId);
    }

    default SystemMailTemplateDO selectByCode(String code) {
        return selectOne(SystemMailTemplateDO::getCode, code);
    }

    default List<SystemMailTemplateDO> selectListByStatus(Integer status) {
        return selectList(SystemMailTemplateDO::getStatus, status);
    }

    default PageResult<SystemMailTemplateDO> selectPage(SystemMailTemplatePageReqVO pageReqVO) {
        return selectPage(pageReqVO, new LambdaQueryWrapperX<SystemMailTemplateDO>()
                .eqIfPresent(SystemMailTemplateDO::getStatus, pageReqVO.getStatus())
                .likeIfPresent(SystemMailTemplateDO::getCode, pageReqVO.getCode())
                .likeIfPresent(SystemMailTemplateDO::getName, pageReqVO.getName())
                .eqIfPresent(SystemMailTemplateDO::getAccountId, pageReqVO.getAccountId())
                .betweenIfPresent(SystemMailTemplateDO::getCreateTime, pageReqVO.getCreateTime()));
    }
}
