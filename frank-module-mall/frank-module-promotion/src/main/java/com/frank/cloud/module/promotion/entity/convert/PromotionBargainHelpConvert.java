package com.frank.cloud.module.promotion.entity.convert;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.collection.MapUtils;
import com.frank.cloud.module.api.dto.MemberUserRespDTO;
import com.frank.cloud.module.promotion.entity.PromotionBargainHelpDO;
import com.frank.cloud.module.promotion.entity.vo.PromotionBargainHelpRespVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.Map;

@Mapper
public interface PromotionBargainHelpConvert {

    PromotionBargainHelpConvert INSTANCE = Mappers.getMapper(PromotionBargainHelpConvert.class);

    PageResult<PromotionBargainHelpRespVO> convertPage(PageResult<PromotionBargainHelpDO> page);

    default PageResult<PromotionBargainHelpRespVO> convertPage(PageResult<PromotionBargainHelpDO> page, Map<Long, MemberUserRespDTO> userMap) {
        PageResult<PromotionBargainHelpRespVO> pageResult = convertPage(page);
        // 拼接数据
        pageResult.getList().forEach(record -> MapUtils.findAndThen(userMap, record.getUserId(),
                user -> record.setNickname(user.getNickname()).setAvatar(user.getAvatar())));
        return pageResult;
    }
}
