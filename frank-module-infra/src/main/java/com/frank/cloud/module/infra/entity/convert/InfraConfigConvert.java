package com.frank.cloud.module.infra.entity.convert;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.infra.entity.InfraConfigDO;
import com.frank.cloud.module.infra.entity.vo.InfraConfigRespVO;
import com.frank.cloud.module.infra.entity.vo.InfraConfigSaveReqVO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface InfraConfigConvert {

    InfraConfigConvert INSTANCE = Mappers.getMapper(InfraConfigConvert.class);

    @Mapping(source = "key", target = "configKey")
    InfraConfigDO convert(InfraConfigSaveReqVO bean);

    @Mapping(source = "configKey", target = "key")
    InfraConfigRespVO convert(InfraConfigDO bean);

    PageResult<InfraConfigRespVO> convertPage(PageResult<InfraConfigDO> page);

    List<InfraConfigRespVO> convertList(List<InfraConfigDO> list);
}
