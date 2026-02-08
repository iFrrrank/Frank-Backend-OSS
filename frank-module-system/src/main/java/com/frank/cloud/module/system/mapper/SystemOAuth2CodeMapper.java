package com.frank.cloud.module.system.mapper;

import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.module.system.entity.SystemOAuth2CodeDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface SystemOAuth2CodeMapper extends BaseMapperX<SystemOAuth2CodeDO> {

    default SystemOAuth2CodeDO selectByCode(String code) {
        return selectOne(SystemOAuth2CodeDO::getCode, code);
    }
}
