package com.frank.cloud.module.trade.entity.convert;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.trade.entity.DeliveryExpressDO;
import com.frank.cloud.module.trade.entity.vo.DeliveryExpressCreateReqVO;
import com.frank.cloud.module.trade.entity.vo.DeliveryExpressExcelVO;
import com.frank.cloud.module.trade.entity.vo.DeliveryExpressRespVO;
import com.frank.cloud.module.trade.entity.vo.DeliveryExpressSimpleRespVO;
import com.frank.cloud.module.trade.entity.vo.DeliveryExpressUpdateReqVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface DeliveryExpressConvert {

    DeliveryExpressConvert INSTANCE = Mappers.getMapper(DeliveryExpressConvert.class);

    DeliveryExpressDO convert(DeliveryExpressCreateReqVO bean);

    DeliveryExpressDO convert(DeliveryExpressUpdateReqVO bean);

    DeliveryExpressRespVO convert(DeliveryExpressDO bean);

    List<DeliveryExpressSimpleRespVO> convertList1(List<DeliveryExpressDO> list);

    List<DeliveryExpressExcelVO> convertList02(List<DeliveryExpressDO> list);

    PageResult<DeliveryExpressRespVO> convertPage(PageResult<DeliveryExpressDO> page);
}
