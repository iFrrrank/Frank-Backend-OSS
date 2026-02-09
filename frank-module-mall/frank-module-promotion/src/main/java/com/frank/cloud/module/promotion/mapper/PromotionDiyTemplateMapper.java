package com.frank.cloud.module.promotion.mapper;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.promotion.entity.PromotionDiyTemplateDO;
import com.frank.cloud.module.promotion.entity.vo.PromotionDiyTemplatePageReqVO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface PromotionDiyTemplateMapper extends BaseMapperX<PromotionDiyTemplateDO> {

    default PromotionDiyTemplateDO selectByName(String name) {
        return selectOne(PromotionDiyTemplateDO::getName, name);
    }

    default PromotionDiyTemplateDO selectByUsed(boolean used) {
        return selectOne(PromotionDiyTemplateDO::getUsed, used);
    }

    default PageResult<PromotionDiyTemplateDO> selectPage(PromotionDiyTemplatePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<PromotionDiyTemplateDO>()
                .likeIfPresent(PromotionDiyTemplateDO::getName, reqVO.getName())
                .eqIfPresent(PromotionDiyTemplateDO::getUsed, reqVO.getUsed())
                .betweenIfPresent(PromotionDiyTemplateDO::getUsedTime, reqVO.getUsedTime())
                .betweenIfPresent(PromotionDiyTemplateDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(PromotionDiyTemplateDO::getUsed) // 排序规则1：已使用的排到最前面
                .orderByDesc(PromotionDiyTemplateDO::getId)); // 排序规则2：新创建的排到前面
    }
}
