package com.frank.cloud.module.promotion.entity.convert;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.promotion.entity.DiyPageDO;
import com.frank.cloud.module.promotion.entity.vo.DiyPageCreateReqVO;
import com.frank.cloud.module.promotion.entity.vo.DiyPagePropertyRespVO;
import com.frank.cloud.module.promotion.entity.vo.DiyPagePropertyUpdateRequestVO;
import com.frank.cloud.module.promotion.entity.vo.DiyPageRespVO;
import com.frank.cloud.module.promotion.entity.vo.DiyPageUpdateReqVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface DiyPageConvert {

    DiyPageConvert INSTANCE = Mappers.getMapper(DiyPageConvert.class);

    DiyPageDO convert(DiyPageCreateReqVO bean);

    DiyPageDO convert(DiyPageUpdateReqVO bean);

    DiyPageRespVO convert(DiyPageDO bean);

    DiyPageDO convert(DiyPagePropertyUpdateRequestVO updateReqVO);

    List<DiyPageRespVO> convertList(List<DiyPageDO> list);

    PageResult<DiyPageRespVO> convertPage(PageResult<DiyPageDO> page);

    DiyPageCreateReqVO convertCreateVo(Long templateId, String name, String remark);

    DiyPagePropertyRespVO convertPropertyVo(DiyPageDO diyPage);
}
