package com.frank.cloud.module.trade.entity.convert;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.collection.CollectionUtils;
import com.frank.cloud.module.trade.entity.DeliveryExpressTemplateChargeDO;
import com.frank.cloud.module.trade.entity.DeliveryExpressTemplateDO;
import com.frank.cloud.module.trade.entity.DeliveryExpressTemplateFreeDO;
import com.frank.cloud.module.trade.entity.vo.DeliveryExpressTemplateChargeBaseVO;
import com.frank.cloud.module.trade.entity.vo.DeliveryExpressTemplateCreateReqVO;
import com.frank.cloud.module.trade.entity.vo.DeliveryExpressTemplateDetailRespVO;
import com.frank.cloud.module.trade.entity.vo.DeliveryExpressTemplateFreeBaseVO;
import com.frank.cloud.module.trade.entity.vo.DeliveryExpressTemplateRespVO;
import com.frank.cloud.module.trade.entity.vo.DeliveryExpressTemplateSimpleRespVO;
import com.frank.cloud.module.trade.entity.vo.DeliveryExpressTemplateUpdateReqVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface DeliveryExpressTemplateConvert {

    DeliveryExpressTemplateConvert INSTANCE = Mappers.getMapper(DeliveryExpressTemplateConvert.class);

    DeliveryExpressTemplateDO convert(DeliveryExpressTemplateCreateReqVO bean);

    DeliveryExpressTemplateDO convert(DeliveryExpressTemplateUpdateReqVO bean);

    default DeliveryExpressTemplateDetailRespVO convert(DeliveryExpressTemplateDO bean,
            List<DeliveryExpressTemplateChargeDO> chargeList,
            List<DeliveryExpressTemplateFreeDO> freeList) {
        DeliveryExpressTemplateDetailRespVO respVO = convert2(bean);
        respVO.setCharges(convertTemplateChargeList(chargeList));
        respVO.setFrees(convertTemplateFreeList(freeList));
        return respVO;
    }

    DeliveryExpressTemplateDetailRespVO convert2(DeliveryExpressTemplateDO bean);

    DeliveryExpressTemplateChargeDO convertTemplateCharge(Long templateId, Integer chargeMode, DeliveryExpressTemplateChargeBaseVO vo);

    List<DeliveryExpressTemplateChargeBaseVO> convertTemplateChargeList(List<DeliveryExpressTemplateChargeDO> list);

    default List<DeliveryExpressTemplateChargeDO> convertTemplateChargeList(Long templateId, Integer chargeMode, List<DeliveryExpressTemplateChargeBaseVO> list) {
        return CollectionUtils.convertList(list, vo -> convertTemplateCharge(templateId, chargeMode, vo));
    }

    DeliveryExpressTemplateFreeDO convertTemplateFree(Long templateId, DeliveryExpressTemplateFreeBaseVO vo);

    List<DeliveryExpressTemplateFreeBaseVO> convertTemplateFreeList(List<DeliveryExpressTemplateFreeDO> list);

    default List<DeliveryExpressTemplateFreeDO> convertTemplateFreeList(Long templateId, List<DeliveryExpressTemplateFreeBaseVO> list) {
        return CollectionUtils.convertList(list, vo -> convertTemplateFree(templateId, vo));
    }

    List<DeliveryExpressTemplateRespVO> convertList(List<DeliveryExpressTemplateDO> list);

    List<DeliveryExpressTemplateSimpleRespVO> convertList1(List<DeliveryExpressTemplateDO> list);

    PageResult<DeliveryExpressTemplateRespVO> convertPage(PageResult<DeliveryExpressTemplateDO> page);
}
