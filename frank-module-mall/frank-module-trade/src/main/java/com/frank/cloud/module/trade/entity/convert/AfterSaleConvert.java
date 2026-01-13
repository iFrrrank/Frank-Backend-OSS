package com.frank.cloud.module.trade.entity.convert;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.api.dto.MemberUserRespDTO;
import com.frank.cloud.module.trade.entity.AfterSaleDO;
import com.frank.cloud.module.trade.entity.vo.AfterSaleRespPageItemVO;
import com.frank.cloud.module.trade.entity.vo.MemberUserRespVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.Map;

@Mapper
public interface AfterSaleConvert {

    AfterSaleConvert INSTANCE = Mappers.getMapper(AfterSaleConvert.class);

    MemberUserRespVO convert(MemberUserRespDTO bean);

    PageResult<AfterSaleRespPageItemVO> convertPage(PageResult<AfterSaleDO> page);

    default PageResult<AfterSaleRespPageItemVO> convertPage(PageResult<AfterSaleDO> pageResult, Map<Long, MemberUserRespDTO> memberUsers) {
        PageResult<AfterSaleRespPageItemVO> voPageResult = convertPage(pageResult);
        // 处理会员
        voPageResult.getList().forEach(afterSale -> afterSale.setUser(convert(memberUsers.get(afterSale.getUserId()))));
        return voPageResult;
    }
}
