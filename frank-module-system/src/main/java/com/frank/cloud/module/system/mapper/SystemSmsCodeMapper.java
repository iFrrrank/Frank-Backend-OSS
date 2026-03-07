package com.frank.cloud.module.system.mapper;

import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.QueryWrapperX;
import com.frank.cloud.module.system.entity.SystemSmsCodeDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface SystemSmsCodeMapper extends BaseMapperX<SystemSmsCodeDO> {

    /**
     * 获取手机号的最后一个短信验证码
     *
     * @param mobile 手机号
     * @param scene  发送场景
     * @param code   验证码
     * @return 短信验证码
     */
    default SystemSmsCodeDO selectLastByMobile(String mobile, String code, Integer scene) {
        return selectOne(new QueryWrapperX<SystemSmsCodeDO>()
                .eq("mobile", mobile)
                .eqIfPresent("scene", scene)
                .eqIfPresent("code", code)
                .orderByDesc("id")
                .limitN(1));
    }
}
