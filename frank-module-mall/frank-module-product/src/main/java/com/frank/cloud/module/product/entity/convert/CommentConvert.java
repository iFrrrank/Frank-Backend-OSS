package com.frank.cloud.module.product.entity.convert;

import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.product.entity.CommentDO;
import com.frank.cloud.module.product.entity.SkuDO;
import com.frank.cloud.module.product.entity.SpuDO;
import com.frank.cloud.module.product.entity.vo.CommentCreateReqVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Mapper
public interface CommentConvert {

    CommentConvert INSTANCE = Mappers.getMapper(CommentConvert.class);

    default CommentDO convert(CommentCreateReqVO createReq, SpuDO spu, SkuDO sku) {
        CommentDO comment = BeanUtils.toBean(createReq, CommentDO.class)
                .setVisible(true).setUserId(0L).setAnonymous(false)
                .setScores(convertScores(createReq.getDescriptionScores(), createReq.getBenefitScores()));
        if (spu != null) {
            comment.setSpuId(spu.getId()).setSpuName(spu.getName());
        }
        if (sku != null) {
            comment.setSkuPicUrl(sku.getPicUrl()).setSkuProperties(sku.getProperties());
        }
        return comment;
    }

    default Integer convertScores(Integer descriptionScores, Integer benefitScores) {
        // 计算评价最终综合评分 最终星数 = （商品评星 + 服务评星） / 2
        BigDecimal sumScore = new BigDecimal(descriptionScores + benefitScores);
        BigDecimal divide = sumScore.divide(BigDecimal.valueOf(2L), 0, RoundingMode.DOWN);
        return divide.intValue();
    }
}
