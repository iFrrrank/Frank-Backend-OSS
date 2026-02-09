package com.frank.cloud.module.promotion.mapper;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.promotion.entity.PromotionDiyPageDO;
import com.frank.cloud.module.promotion.entity.vo.PromotionDiyPagePageReqVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface PromotionDiyPageMapper extends BaseMapperX<PromotionDiyPageDO> {

    default PromotionDiyPageDO selectByNameAndTemplateIdIsNull(String name) {
        return selectOne(new LambdaQueryWrapperX<PromotionDiyPageDO>().eq(PromotionDiyPageDO::getName, name).isNull(PromotionDiyPageDO::getTemplateId));
    }

    default List<PromotionDiyPageDO> selectListByTemplateId(Long templateId) {
        return selectList(PromotionDiyPageDO::getTemplateId, templateId);
    }

    default PageResult<PromotionDiyPageDO> selectPage(PromotionDiyPagePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<PromotionDiyPageDO>()
                .likeIfPresent(PromotionDiyPageDO::getName, reqVO.getName())
                .betweenIfPresent(PromotionDiyPageDO::getCreateTime, reqVO.getCreateTime())
                // 模板下面的页面，在模板中管理
                .isNull(PromotionDiyPageDO::getTemplateId)
                .orderByDesc(PromotionDiyPageDO::getId));
    }
}
