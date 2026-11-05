package com.frank.cloud.module.promotion.service.impl;

import cn.hutool.core.date.LocalDateTimeUtil;
import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.api.ProductCategoryApi;
import com.frank.cloud.module.api.ProductSpuApi;
import com.frank.cloud.module.api.dto.ProductSpuRespDTO;
import com.frank.cloud.module.enums.PromotionProductScopeEnum;
import com.frank.cloud.module.promotion.entity.PromotionRewardActivityDO;
import com.frank.cloud.module.promotion.entity.vo.PromotionRewardActivityBaseVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionRewardActivityCreateReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionRewardActivityPageReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionRewardActivityUpdateReqVO;
import com.frank.cloud.module.promotion.mapper.PromotionRewardActivityMapper;
import com.frank.cloud.module.promotion.service.PromotionRewardActivityService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.Objects;

import static cn.hutool.core.collection.CollUtil.intersectionDistinct;
import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSet;
import static com.frank.cloud.module.constants.ErrorCodeConstants.REWARD_ACTIVITY_CLOSE_FAIL_STATUS_CLOSED;
import static com.frank.cloud.module.constants.ErrorCodeConstants.REWARD_ACTIVITY_DELETE_FAIL_STATUS_NOT_CLOSED;
import static com.frank.cloud.module.constants.ErrorCodeConstants.REWARD_ACTIVITY_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.REWARD_ACTIVITY_SCOPE_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.REWARD_ACTIVITY_UPDATE_FAIL_STATUS_CLOSED;

@Service
public class PromotionRewardActivityServiceImpl implements PromotionRewardActivityService {

    @Resource
    private PromotionRewardActivityMapper rewardActivityMapper;

    @Resource
    private ProductCategoryApi productCategoryApi;

    @Resource
    private ProductSpuApi productSpuApi;

    /**
     * 创建满减送活动
     *
     * @param createReqVO 创建满减送活动请求
     * @return 满减送活动 Id
     */
    @Override
    public Long createRewardActivity(PromotionRewardActivityCreateReqVO createReqVO) {
        // 1.1 校验商品范围是否合法
        validateProductScope(createReqVO.getProductScope(), createReqVO.getProductScopeValues());
        // 1.2 校验商品参加的活动是否存在冲突
        validateRewardActivitySpuConflicts(null, createReqVO);

        // 插入
        PromotionRewardActivityDO rewardActivity = BeanUtils.toBean(createReqVO, PromotionRewardActivityDO.class).setStatus(CommonStatusEnum.ENABLE.getStatus());
        rewardActivityMapper.insert(rewardActivity);
        // 返回
        return rewardActivity.getId();
    }

    /**
     * 更新满减送活动
     *
     * @param updateReqVO 更新满减送活动请求
     */
    @Override
    public void updateRewardActivity(PromotionRewardActivityUpdateReqVO updateReqVO) {
        // 1.1 校验存在
        PromotionRewardActivityDO dbRewardActivity = validateRewardActivityExists(updateReqVO.getId());
        // 已关闭的活动，不能修改
        if (dbRewardActivity.getStatus().equals(CommonStatusEnum.DISABLE.getStatus())) {
            throw exception(REWARD_ACTIVITY_UPDATE_FAIL_STATUS_CLOSED);
        }
        // 1.2 校验商品范围
        validateProductScope(updateReqVO.getProductScope(), updateReqVO.getProductScopeValues());
        // 1.3 校验商品是否冲突
        validateRewardActivitySpuConflicts(updateReqVO.getId(), updateReqVO);

        // 2. 更新
        PromotionRewardActivityDO updateObj = BeanUtils.toBean(updateReqVO, PromotionRewardActivityDO.class);
        rewardActivityMapper.updateById(updateObj);
    }

    /**
     * 关闭满减送活动
     *
     * @param id 满减送活动 Id
     */
    @Override
    public void closeRewardActivity(Long id) {
        // 校验满减送活动是否存在
        PromotionRewardActivityDO dbRewardActivity = validateRewardActivityExists(id);
        if (dbRewardActivity.getStatus().equals(CommonStatusEnum.DISABLE.getStatus())) {
            throw exception(REWARD_ACTIVITY_CLOSE_FAIL_STATUS_CLOSED);
        }

        // 更新
        rewardActivityMapper.updateById(new PromotionRewardActivityDO().setId(id).setStatus(CommonStatusEnum.DISABLE.getStatus()));
    }

    /**
     * 删除满减送活动
     *
     * @param id 满减送活动 Id
     */
    @Override
    public void deleteRewardActivity(Long id) {
        // 校验满减送活动是否存在
        PromotionRewardActivityDO dbRewardActivity = validateRewardActivityExists(id);
        if (dbRewardActivity.getStatus().equals(CommonStatusEnum.ENABLE.getStatus())) {
            throw exception(REWARD_ACTIVITY_DELETE_FAIL_STATUS_NOT_CLOSED);
        }

        // 删除
        rewardActivityMapper.deleteById(id);
    }

    /**
     * 获取满减送活动
     *
     * @param id 满减送活动 Id
     * @return 满减送活动
     */
    @Override
    public PromotionRewardActivityDO getRewardActivity(Long id) {
        return rewardActivityMapper.selectById(id);
    }

    /**
     * 获取满减送活动分页列表
     *
     * @param pageVO 满减送活动分页请求
     * @return 满减送活动分页列表
     */
    @Override
    public PageResult<PromotionRewardActivityDO> getRewardActivityPage(PromotionRewardActivityPageReqVO pageVO) {
        return rewardActivityMapper.selectPage(pageVO);
    }

    /**
     * 校验商品范围是否合法
     *
     * @param productScope       商品范围
     * @param productScopeValues 商品范围值
     */
    private void validateProductScope(Integer productScope, List<Long> productScopeValues) {
        if (Objects.equals(PromotionProductScopeEnum.SPU.getScope(), productScope)) {
            productSpuApi.validateSpuList(productScopeValues).checkError();
        } else if (Objects.equals(PromotionProductScopeEnum.CATEGORY.getScope(), productScope)) {
            productCategoryApi.validateCategoryList(productScopeValues).checkError();
        }
    }

    /**
     * 校验商品参加的活动是否存在冲突
     *
     * @param id             活动 Id
     * @param rewardActivity 满减送活动
     */
    private void validateRewardActivitySpuConflicts(Long id, PromotionRewardActivityBaseVO rewardActivity) {
        // 1. 获取开启的所有的活动
        List<PromotionRewardActivityDO> list = rewardActivityMapper.selectList(PromotionRewardActivityDO::getStatus, CommonStatusEnum.ENABLE.getStatus());
        if (id != null) { // 排除自己这个活动
            list.removeIf(activity -> id.equals(activity.getId()));
        }

        // 2. 完全不允许重叠
        for (PromotionRewardActivityDO item : list) {
            // 2.1 校验满减送活动时间是否冲突，如果时段不冲突那么不同的时间段内则可以存在相同的商品范围
            if (!LocalDateTimeUtil.isOverlap(item.getStartTime(), item.getEndTime(), rewardActivity.getStartTime(), rewardActivity.getEndTime())) {
                continue;
            }
            // 2.2 校验商品范围是否重叠
            // 情况一：如果与该时间段内商品范围为全部的活动冲突，或 rewardActivity 商品范围为全部，那么则直接校验不通过
            // 例如说，rewardActivity 是全部活动，结果有个 db 里的 activity 是某个分类，它也是冲突的。也就是说，当前时间段内，有且仅有只能有一个活动！
            if (PromotionProductScopeEnum.isAll(item.getProductScope()) || PromotionProductScopeEnum.isAll(rewardActivity.getProductScope())) {
                throw exception(REWARD_ACTIVITY_SCOPE_EXISTS, item.getName(), PromotionProductScopeEnum.isAll(item.getProductScope()) ? "该活动商品范围为全部已覆盖包含本活动范围" : "本活动商品范围为全部已覆盖包含了该活动商品范围");
            }
            // 情况二：如果与该时间段内商品范围为类别的活动冲突
            if (PromotionProductScopeEnum.isCategory(item.getProductScope())) {
                // 校验分类是否冲突
                if (PromotionProductScopeEnum.isCategory(rewardActivity.getProductScope())) {
                    if (!intersectionDistinct(item.getProductScopeValues(), rewardActivity.getProductScopeValues()).isEmpty()) {
                        throw exception(REWARD_ACTIVITY_SCOPE_EXISTS, item.getName(), "商品分类范围重叠");
                    }
                }
                // 校验商品分类是否冲突
                if (PromotionProductScopeEnum.isSpu(rewardActivity.getProductScope())) {
                    List<ProductSpuRespDTO> spuList = productSpuApi.getSpuList(rewardActivity.getProductScopeValues()).getCheckedData();
                    if (!intersectionDistinct(item.getProductScopeValues(), convertSet(spuList, ProductSpuRespDTO::getCategoryId)).isEmpty()) {
                        throw exception(REWARD_ACTIVITY_SCOPE_EXISTS, item.getName(), "该活动商品分类范围已包含本活动所选商品");
                    }
                }
            }
            // 情况三：如果与该时间段内商品范围为商品的活动冲突
            if (PromotionProductScopeEnum.isSpu(item.getProductScope())) {
                // 校验商品是否冲突
                if (PromotionProductScopeEnum.isSpu(rewardActivity.getProductScope())) {
                    if (!intersectionDistinct(item.getProductScopeValues(), rewardActivity.getProductScopeValues()).isEmpty()) {
                        throw exception(REWARD_ACTIVITY_SCOPE_EXISTS, item.getName(), "活动商品范围所选商品重叠");
                    }
                }
                // 校验商品分类是否冲突
                if (PromotionProductScopeEnum.isCategory(rewardActivity.getProductScope())) {
                    List<ProductSpuRespDTO> spuList = productSpuApi.getSpuList(item.getProductScopeValues()).getCheckedData();
                    if (!intersectionDistinct(rewardActivity.getProductScopeValues(), convertSet(spuList, ProductSpuRespDTO::getCategoryId)).isEmpty()) {
                        throw exception(REWARD_ACTIVITY_SCOPE_EXISTS, item.getName(), "本活动商品分类范围包含了该活动所选商品");
                    }
                }
            }
        }
    }

    /**
     * 校验满减送活动是否存在
     *
     * @param id 满减送活动 Id
     * @return 满减送活动
     */
    private PromotionRewardActivityDO validateRewardActivityExists(Long id) {
        PromotionRewardActivityDO activity = rewardActivityMapper.selectById(id);
        if (activity == null) {
            throw exception(REWARD_ACTIVITY_NOT_EXISTS);
        }
        return activity;
    }
}
