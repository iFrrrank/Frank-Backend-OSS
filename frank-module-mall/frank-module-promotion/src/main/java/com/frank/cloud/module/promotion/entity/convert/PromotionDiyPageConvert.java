package com.frank.cloud.module.promotion.entity.convert;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.promotion.entity.PromotionDiyPageDO;
import com.frank.cloud.module.promotion.entity.vo.PromotionDiyPageCreateReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionDiyPagePropertyRespVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionDiyPagePropertyUpdateRequestVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionDiyPageRespVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionDiyPageUpdateReqVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface PromotionDiyPageConvert {

    PromotionDiyPageConvert INSTANCE = Mappers.getMapper(PromotionDiyPageConvert.class);

    PromotionDiyPageDO convert(PromotionDiyPageCreateReqVO bean);

    PromotionDiyPageDO convert(PromotionDiyPageUpdateReqVO bean);

    PromotionDiyPageRespVO convert(PromotionDiyPageDO bean);

    PromotionDiyPageDO convert(PromotionDiyPagePropertyUpdateRequestVO updateReqVO);

    List<PromotionDiyPageRespVO> convertList(List<PromotionDiyPageDO> list);

    PageResult<PromotionDiyPageRespVO> convertPage(PageResult<PromotionDiyPageDO> page);

    PromotionDiyPageCreateReqVO convertCreateVo(Long templateId, String name, String remark);

    PromotionDiyPagePropertyRespVO convertPropertyVo(PromotionDiyPageDO diyPage);
}
