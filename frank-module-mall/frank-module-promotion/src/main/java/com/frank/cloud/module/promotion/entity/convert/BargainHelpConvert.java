package com.frank.cloud.module.promotion.entity.convert;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.collection.MapUtils;
import com.frank.cloud.module.api.dto.MemberUserRespDTO;
import com.frank.cloud.module.promotion.entity.BargainHelpDO;
import com.frank.cloud.module.promotion.entity.vo.BargainHelpRespVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.Map;

@Mapper
public interface BargainHelpConvert {

    BargainHelpConvert INSTANCE = Mappers.getMapper(BargainHelpConvert.class);

    PageResult<BargainHelpRespVO> convertPage(PageResult<BargainHelpDO> page);

    default PageResult<BargainHelpRespVO> convertPage(PageResult<BargainHelpDO> page, Map<Long, MemberUserRespDTO> userMap) {
        PageResult<BargainHelpRespVO> pageResult = convertPage(page);
        // 拼接数据
        pageResult.getList().forEach(record -> MapUtils.findAndThen(userMap, record.getUserId(),
                user -> record.setNickname(user.getNickname()).setAvatar(user.getAvatar())));
        return pageResult;
    }
}
