package com.frank.cloud.module.trade.entity.convert;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.ip.utils.AreaUtils;
import com.frank.cloud.module.trade.entity.DeliveryPickUpStoreDO;
import com.frank.cloud.module.trade.entity.vo.DeliveryPickUpStoreCreateReqVO;
import com.frank.cloud.module.trade.entity.vo.DeliveryPickUpStoreRespVO;
import com.frank.cloud.module.trade.entity.vo.DeliveryPickUpStoreSimpleRespVO;
import com.frank.cloud.module.trade.entity.vo.DeliveryPickUpStoreUpdateReqVO;
import org.mapstruct.Mapper;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface DeliveryPickUpStoreConvert {

    DeliveryPickUpStoreConvert INSTANCE = Mappers.getMapper(DeliveryPickUpStoreConvert.class);

    DeliveryPickUpStoreDO convert(DeliveryPickUpStoreCreateReqVO bean);

    DeliveryPickUpStoreDO convert(DeliveryPickUpStoreUpdateReqVO bean);

    List<DeliveryPickUpStoreRespVO> convertList(List<DeliveryPickUpStoreDO> list);

    List<DeliveryPickUpStoreSimpleRespVO> convertList1(List<DeliveryPickUpStoreDO> list);

    PageResult<DeliveryPickUpStoreRespVO> convertPage(PageResult<DeliveryPickUpStoreDO> page);

    @Named("convertAreaIdToAreaName")
    default String convertAreaIdToAreaName(Integer areaId) {
        return AreaUtils.format(areaId);
    }
}
