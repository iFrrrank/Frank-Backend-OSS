package com.frank.cloud.module.pay.entity.convert;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.collection.CollectionUtils;
import com.frank.cloud.framework.common.util.collection.MapUtils;
import com.frank.cloud.module.api.dto.PayOrderCreateReqDTO;
import com.frank.cloud.module.api.dto.PayOrderRespDTO;
import com.frank.cloud.module.pay.entity.PayAppDO;
import com.frank.cloud.module.pay.entity.PayOrderDO;
import com.frank.cloud.module.pay.entity.PayOrderExtensionDO;
import com.frank.cloud.module.pay.entity.vo.PayOrderDetailsRespVO;
import com.frank.cloud.module.pay.entity.vo.PayOrderExcelVO;
import com.frank.cloud.module.pay.entity.vo.PayOrderPageItemRespVO;
import com.frank.cloud.module.pay.entity.vo.PayOrderSubmitReqVO;
import com.frank.cloud.module.pay.entity.vo.PayOrderSubmitRespVO;
import com.frank.cloud.module.pay.framework.pay.core.client.dto.order.PayOrderUnifiedReqDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;
import java.util.Map;

@Mapper
public interface PayOrderConvert {

    PayOrderConvert INSTANCE = Mappers.getMapper(PayOrderConvert.class);

    PayOrderDetailsRespVO convertDetail(PayOrderDO bean);

    PayOrderDetailsRespVO.PayOrderExtension convert(PayOrderExtensionDO bean);

    PayOrderDO convert(PayOrderCreateReqDTO bean);

    @Mapping(target = "id", ignore = true)
    PayOrderExtensionDO convert(PayOrderSubmitReqVO bean, String userIp);

    @Mapping(source = "order.status", target = "status")
    PayOrderSubmitRespVO convert(PayOrderDO order, com.frank.cloud.module.pay.framework.pay.core.client.dto.order.PayOrderRespDTO respDTO);

    default PayOrderDetailsRespVO convert(PayOrderDO order, PayOrderExtensionDO orderExtension, PayAppDO app) {
        PayOrderDetailsRespVO respVO = convertDetail(order);
        respVO.setExtension(convert(orderExtension));
        if (app != null) {
            respVO.setAppName(app.getName());
        }
        return respVO;
    }

    PayOrderRespDTO convert2(PayOrderDO order);

    PayOrderUnifiedReqDTO convert2(PayOrderSubmitReqVO reqVO, String userIp);

    PageResult<PayOrderPageItemRespVO> convertPage(PageResult<PayOrderDO> page);

    default PageResult<PayOrderPageItemRespVO> convertPage(PageResult<PayOrderDO> page, Map<Long, PayAppDO> appMap) {
        PageResult<PayOrderPageItemRespVO> result = convertPage(page);
        result.getList().forEach(order -> MapUtils.findAndThen(appMap, order.getAppId(), app -> order.setAppName(app.getName())));
        return result;
    }

    default List<PayOrderExcelVO> convertList(List<PayOrderDO> list, Map<Long, PayAppDO> appMap) {
        return CollectionUtils.convertList(list, order -> {
            PayOrderExcelVO excelVO = convertExcel(order);
            MapUtils.findAndThen(appMap, order.getAppId(), app -> excelVO.setAppName(app.getName()));
            return excelVO;
        });
    }

    PayOrderExcelVO convertExcel(PayOrderDO bean);
}
