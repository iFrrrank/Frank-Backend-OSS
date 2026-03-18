package com.frank.cloud.module.trade.entity.convert;

import com.frank.cloud.framework.ip.utils.AreaUtils;
import org.mapstruct.Mapper;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

@Mapper
public interface PickUpStoreConvert {

    PickUpStoreConvert INSTANCE = Mappers.getMapper(PickUpStoreConvert.class);

    @Named("convertAreaIdToAreaName")
    default String convertAreaIdToAreaName(Integer areaId) {
        return AreaUtils.format(areaId);
    }
}
