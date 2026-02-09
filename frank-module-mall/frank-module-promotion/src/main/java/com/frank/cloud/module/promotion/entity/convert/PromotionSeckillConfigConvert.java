package com.frank.cloud.module.promotion.entity.convert;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.promotion.entity.PromotionSeckillConfigDO;
import com.frank.cloud.module.promotion.entity.vo.PromotionSeckillConfigCreateReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionSeckillConfigRespVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionSeckillConfigSimpleRespVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionSeckillConfigUpdateReqVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface PromotionSeckillConfigConvert {

    PromotionSeckillConfigConvert INSTANCE = Mappers.getMapper(PromotionSeckillConfigConvert.class);

    PromotionSeckillConfigDO convert(PromotionSeckillConfigCreateReqVO bean);

    PromotionSeckillConfigDO convert(PromotionSeckillConfigUpdateReqVO bean);

    PromotionSeckillConfigRespVO convert(PromotionSeckillConfigDO bean);

    List<PromotionSeckillConfigRespVO> convertList(List<PromotionSeckillConfigDO> list);

    List<PromotionSeckillConfigSimpleRespVO> convertList1(List<PromotionSeckillConfigDO> list);

    PageResult<PromotionSeckillConfigRespVO> convertPage(PageResult<PromotionSeckillConfigDO> page);
}
