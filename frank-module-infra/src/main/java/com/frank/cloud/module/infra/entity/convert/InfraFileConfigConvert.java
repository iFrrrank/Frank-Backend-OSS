package com.frank.cloud.module.infra.entity.convert;

import com.frank.cloud.module.infra.entity.InfraFileConfigDO;
import com.frank.cloud.module.infra.entity.vo.InfraFileConfigSaveReqVO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

/**
 * 文件配置 Convert
 */
@Mapper
public interface InfraFileConfigConvert {

    InfraFileConfigConvert INSTANCE = Mappers.getMapper(InfraFileConfigConvert.class);

    @Mapping(target = "config", ignore = true)
    InfraFileConfigDO convert(InfraFileConfigSaveReqVO bean);
}
