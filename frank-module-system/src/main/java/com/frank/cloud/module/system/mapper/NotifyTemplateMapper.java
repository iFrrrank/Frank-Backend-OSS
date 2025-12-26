package com.frank.cloud.module.system.mapper;

import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.module.system.entity.NotifyTemplateDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface NotifyTemplateMapper extends BaseMapperX<NotifyTemplateDO> {

    default NotifyTemplateDO selectByCode(String code) {
        return selectOne(NotifyTemplateDO::getCode, code);
    }
}
