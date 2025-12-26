package com.frank.cloud.module.pay.entity.convert;

import com.frank.cloud.module.pay.entity.PayChannelDO;
import com.frank.cloud.module.pay.entity.vo.PayChannelCreateReqVO;
import com.frank.cloud.module.pay.entity.vo.PayChannelRespVO;
import com.frank.cloud.module.pay.entity.vo.PayChannelUpdateReqVO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper
public interface PayChannelConvert {

    PayChannelConvert INSTANCE = Mappers.getMapper(PayChannelConvert.class);

    @Mapping(target = "config", ignore = true)
    PayChannelDO convert(PayChannelCreateReqVO bean);

    @Mapping(target = "config", ignore = true)
    PayChannelDO convert(PayChannelUpdateReqVO bean);

    @Mapping(target = "config", expression = "java(com.frank.cloud.framework.common.util.json.JsonUtils.toJsonString(bean.getConfig()))")
    PayChannelRespVO convert(PayChannelDO bean);
}
