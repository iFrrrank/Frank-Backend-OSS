package com.frank.cloud.module.system.entity.convert;

import cn.hutool.core.date.LocalDateTimeUtil;
import com.frank.cloud.framework.common.core.KeyValue;
import com.frank.cloud.framework.common.enums.UserTypeEnum;
import com.frank.cloud.framework.common.util.collection.CollectionUtils;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.framework.security.core.util.SecurityFrameworkUtils;
import com.frank.cloud.module.system.entity.SystemOAuth2AccessTokenDO;
import com.frank.cloud.module.system.entity.SystemOAuth2ApproveDO;
import com.frank.cloud.module.system.entity.SystemOAuth2ClientDO;
import com.frank.cloud.module.system.entity.vo.SystemOAuth2OpenAccessTokenRespVO;
import com.frank.cloud.module.system.entity.vo.SystemOAuth2OpenAuthorizeInfoRespVO;
import com.frank.cloud.module.system.entity.vo.SystemOAuth2OpenCheckTokenRespVO;
import com.frank.cloud.module.system.utils.OAuth2Utils;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Mapper
public interface SystemOAuth2OpenConvert {

    SystemOAuth2OpenConvert INSTANCE = Mappers.getMapper(SystemOAuth2OpenConvert.class);

    default SystemOAuth2OpenAccessTokenRespVO convert(SystemOAuth2AccessTokenDO bean) {
        SystemOAuth2OpenAccessTokenRespVO respVO = BeanUtils.toBean(bean, SystemOAuth2OpenAccessTokenRespVO.class);
        respVO.setTokenType(SecurityFrameworkUtils.AUTHORIZATION_BEARER.toLowerCase());
        respVO.setExpiresIn(OAuth2Utils.getExpiresIn(bean.getExpiresTime()));
        respVO.setScope(OAuth2Utils.buildScopeStr(bean.getScopes()));
        return respVO;
    }

    default SystemOAuth2OpenAuthorizeInfoRespVO convert(SystemOAuth2ClientDO client, List<SystemOAuth2ApproveDO> approves) {
        // 构建 scopes
        List<KeyValue<String, Boolean>> scopes = new ArrayList<>(client.getScopes().size());
        Map<String, SystemOAuth2ApproveDO> approveMap = CollectionUtils.convertMap(approves, SystemOAuth2ApproveDO::getScope);
        client.getScopes().forEach(scope -> {
            SystemOAuth2ApproveDO approve = approveMap.get(scope);
            scopes.add(new KeyValue<>(scope, approve != null ? approve.getApproved() : false));
        });
        // 拼接返回
        return new SystemOAuth2OpenAuthorizeInfoRespVO(new SystemOAuth2OpenAuthorizeInfoRespVO.Client(client.getName(), client.getLogo()), scopes);
    }

    default SystemOAuth2OpenCheckTokenRespVO convert2(SystemOAuth2AccessTokenDO bean) {
        SystemOAuth2OpenCheckTokenRespVO respVO = BeanUtils.toBean(bean, SystemOAuth2OpenCheckTokenRespVO.class);
        respVO.setExp(LocalDateTimeUtil.toEpochMilli(bean.getExpiresTime()) / 1000L);
        respVO.setUserType(UserTypeEnum.ADMIN.getValue());
        return respVO;
    }
}
