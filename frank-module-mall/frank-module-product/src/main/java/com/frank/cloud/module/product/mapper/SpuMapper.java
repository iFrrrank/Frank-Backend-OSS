package com.frank.cloud.module.product.mapper;

import cn.hutool.core.util.ObjectUtil;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.constants.ProductConstants;
import com.frank.cloud.module.enums.SpuStatusEnum;
import com.frank.cloud.module.product.entity.SpuDO;
import com.frank.cloud.module.product.entity.vo.SpuPageReqVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface SpuMapper extends BaseMapperX<SpuDO> {

    @Select("SELECT * FROM product_spu WHERE id = #{id}")
    SpuDO selectByIdIncludeDeleted(@Param("id") Long id);

    /**
     * 添加后台 Tab 选项的查询条件
     *
     * @param tabType 标签类型
     * @param query   查询条件
     */
    static void appendTabQuery(Integer tabType, LambdaQueryWrapperX<SpuDO> query) {
        // 出售中商品
        if (ObjectUtil.equals(SpuPageReqVO.FOR_SALE, tabType)) {
            query.eqIfPresent(SpuDO::getStatus, SpuStatusEnum.ENABLE.getStatus());
        }
        // 仓储中商品
        if (ObjectUtil.equals(SpuPageReqVO.IN_WAREHOUSE, tabType)) {
            query.eqIfPresent(SpuDO::getStatus, SpuStatusEnum.DISABLE.getStatus());
        }
        // 已售空商品
        if (ObjectUtil.equals(SpuPageReqVO.SOLD_OUT, tabType)) {
            query.eqIfPresent(SpuDO::getStock, 0);
        }
        // 警戒库存
        if (ObjectUtil.equals(SpuPageReqVO.ALERT_STOCK, tabType)) {
            // 如果库存触发警戒库存且状态为回收站的话则不在警戒库存列表展示
            query.le(SpuDO::getStock, ProductConstants.ALERT_STOCK).notIn(SpuDO::getStatus, SpuStatusEnum.RECYCLE.getStatus());
        }
        // 回收站
        if (ObjectUtil.equals(SpuPageReqVO.RECYCLE_BIN, tabType)) {
            query.eqIfPresent(SpuDO::getStatus, SpuStatusEnum.RECYCLE.getStatus());
        }
    }

    /**
     * 获取商品 SPU 分页列表
     *
     * @param reqVO 商品 SPU 分页请求
     * @return 商品 SPU 分页列表
     */
    default PageResult<SpuDO> selectPage(SpuPageReqVO reqVO) {
        Integer tabType = reqVO.getTabType();
        LambdaQueryWrapperX<SpuDO> queryWrapper = new LambdaQueryWrapperX<SpuDO>()
                .likeIfPresent(SpuDO::getName, reqVO.getName())
                .eqIfPresent(SpuDO::getCategoryId, reqVO.getCategoryId())
                .betweenIfPresent(SpuDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(SpuDO::getSort)
                .orderByDesc(SpuDO::getId);
        appendTabQuery(tabType, queryWrapper);
        return selectPage(reqVO, queryWrapper);
    }
}
