package com.frank.cloud.module.promotion.service.impl;

import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.date.LocalDateTimeUtils;
import com.frank.cloud.module.api.MemberUserApi;
import com.frank.cloud.module.api.dto.MemberUserRespDTO;
import com.frank.cloud.module.enums.CouponStatusEnum;
import com.frank.cloud.module.enums.CouponTakeTypeEnum;
import com.frank.cloud.module.enums.CouponTemplateValidityTypeEnum;
import com.frank.cloud.module.promotion.entity.PromotionCouponDO;
import com.frank.cloud.module.promotion.entity.PromotionCouponTemplateDO;
import com.frank.cloud.module.promotion.entity.convert.PromotionCouponConvert;
import com.frank.cloud.module.promotion.entity.vo.PromotionCouponPageReqVO;
import com.frank.cloud.module.promotion.mapper.PromotionCouponMapper;
import com.frank.cloud.module.promotion.service.PromotionCouponService;
import com.frank.cloud.module.promotion.service.PromotionCouponTemplateService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMultiMap;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSet;
import static com.frank.cloud.module.constants.ErrorCodeConstants.COUPON_DELETE_FAIL_USED;
import static com.frank.cloud.module.constants.ErrorCodeConstants.COUPON_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.COUPON_TEMPLATE_CANNOT_TAKE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.COUPON_TEMPLATE_EXPIRED;
import static com.frank.cloud.module.constants.ErrorCodeConstants.COUPON_TEMPLATE_NOT_ENOUGH;
import static com.frank.cloud.module.constants.ErrorCodeConstants.COUPON_TEMPLATE_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.COUPON_TEMPLATE_USER_ALREADY_TAKE;
import static java.util.Arrays.asList;

@Service
public class PromotionCouponServiceImpl implements PromotionCouponService {

    @Resource
    private PromotionCouponTemplateService couponTemplateService;

    @Resource
    private PromotionCouponMapper couponMapper;

    @Resource
    private MemberUserApi memberUserApi;

    /**
     * 删除优惠劵
     *
     * @param id 优惠劵 Id
     */
    @Override
    @Transactional
    public void deleteCoupon(Long id) {
        // 校验存在
        PromotionCouponDO coupon = validateCouponExists(id);

        // 更新优惠劵
        int deleteCount = couponMapper.delete(id, asList(CouponStatusEnum.UNUSED.getStatus(), CouponStatusEnum.EXPIRE.getStatus()));
        if (deleteCount == 0) {
            throw exception(COUPON_DELETE_FAIL_USED);
        }

        // 减少优惠劵模板的领取数量 -1
        couponTemplateService.updateCouponTemplateTakeCount(coupon.getTemplateId(), -1);
    }

    /**
     * 获取优惠劵分页列表
     *
     * @param pageVO 优惠劵分页请求
     * @return 优惠劵分页列表
     */
    @Override
    public PageResult<PromotionCouponDO> getCouponPage(PromotionCouponPageReqVO pageVO) {
        // 获得用户 Id
        if (StrUtil.isNotEmpty(pageVO.getNickname())) {
            List<MemberUserRespDTO> users = memberUserApi.getUserListByNickname(pageVO.getNickname()).getCheckedData();
            if (CollUtil.isEmpty(users)) {
                return PageResult.empty();
            }
            pageVO.setUserIds(convertSet(users, MemberUserRespDTO::getId));
        }
        // 分页查询
        return couponMapper.selectPage(pageVO);
    }

    /**
     * 领取优惠券
     *
     * @param templateId 优惠券模板 Id
     * @param userIds    用户 Ids
     * @param takeType   优惠券领取方式
     * @return key: userId, value: 优惠券 Ids
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Map<Long, List<Long>> takeCoupon(Long templateId, Set<Long> userIds, CouponTakeTypeEnum takeType) {
        PromotionCouponTemplateDO template = couponTemplateService.getCouponTemplate(templateId);
        return takeCoupon(template, userIds, takeType);
    }

    /**
     * 领取优惠券
     *
     * @param template 优惠券模板
     * @param userIds  用户 Ids
     * @param takeType 优惠券领取方式
     * @return key: userId, value: 优惠券 Ids
     */
    private Map<Long, List<Long>> takeCoupon(PromotionCouponTemplateDO template, Set<Long> userIds, CouponTakeTypeEnum takeType) {
        // 1. 过滤掉达到领取限制的用户
        removeTakeLimitUser(userIds, template);
        // 2. 校验优惠券是否可以领取
        validateCouponTemplateCanTake(template, userIds, takeType);

        // 3. 批量保存优惠劵
        List<PromotionCouponDO> couponList = convertList(userIds, userId -> PromotionCouponConvert.INSTANCE.convert(template, userId));
        couponMapper.insertBatch(couponList);

        // 4. 增加优惠劵模板的领取数量
        couponTemplateService.updateCouponTemplateTakeCount(template.getId(), userIds.size());
        return convertMultiMap(couponList, PromotionCouponDO::getUserId, PromotionCouponDO::getId);
    }

    /**
     * 校验优惠券是否存在
     *
     * @param id 优惠券 Id
     * @return 优惠券
     */
    private PromotionCouponDO validateCouponExists(Long id) {
        PromotionCouponDO coupon = couponMapper.selectById(id);
        if (coupon == null) {
            throw exception(COUPON_NOT_EXISTS);
        }
        return coupon;
    }

    /**
     * 领取优惠券：过滤掉达到领取限制的用户
     *
     * @param userIds        用户 Ids
     * @param couponTemplate 优惠劵模版
     */
    private void removeTakeLimitUser(Set<Long> userIds, PromotionCouponTemplateDO couponTemplate) {
        if (couponTemplate.getTakeLimitCount() <= 0) {
            return;
        }
        // 查询已领过券的用户
        List<PromotionCouponDO> alreadyTakeCoupons = couponMapper.selectListByTemplateIdAndUserId(couponTemplate.getId(), userIds);
        if (CollUtil.isEmpty(alreadyTakeCoupons)) {
            return;
        }
        // 移除达到领取限制的用户
        Map<Long, Integer> userTakeCountMap = CollStreamUtil.groupBy(alreadyTakeCoupons, PromotionCouponDO::getUserId, Collectors.summingInt(c -> 1));
        userIds.removeIf(userId -> MapUtil.getInt(userTakeCountMap, userId, 0) >= couponTemplate.getTakeLimitCount());
    }

    /**
     * 校验优惠券是否可以领取
     *
     * @param couponTemplate 优惠券模板
     * @param userIds        领取人 Ids
     * @param takeType       优惠券领取方式
     */
    private void validateCouponTemplateCanTake(PromotionCouponTemplateDO couponTemplate, Set<Long> userIds, CouponTakeTypeEnum takeType) {
        // 如果所有用户都领取过，则抛出异常
        if (CollUtil.isEmpty(userIds)) {
            throw exception(COUPON_TEMPLATE_USER_ALREADY_TAKE);
        }
        // 校验模板
        if (couponTemplate == null) {
            throw exception(COUPON_TEMPLATE_NOT_EXISTS);
        }
        // 校验领取方式
        if (ObjUtil.notEqual(couponTemplate.getTakeType(), takeType.getType())) {
            throw exception(COUPON_TEMPLATE_CANNOT_TAKE);
        }
        // 校验发放数量不能过小（仅在 CouponTakeTypeEnum.USER 用户领取时）&& 校验不限制领取数 && 校验不限制发放数量
        if (CouponTakeTypeEnum.isUser(couponTemplate.getTakeType())
                && ObjUtil.notEqual(couponTemplate.getTakeLimitCount(), PromotionCouponTemplateDO.TAKE_LIMIT_COUNT_MAX)
                && ObjUtil.notEqual(couponTemplate.getTotalCount(), PromotionCouponTemplateDO.TOTAL_COUNT_MAX)) {
            throw exception(COUPON_TEMPLATE_NOT_ENOUGH);
        }
        // 校验"固定日期"的有效期类型是否过期
        if (CouponTemplateValidityTypeEnum.DATE.getType().equals(couponTemplate.getValidityType())) {
            if (LocalDateTimeUtils.beforeNow(couponTemplate.getValidEndTime())) {
                throw exception(COUPON_TEMPLATE_EXPIRED);
            }
        }
    }
}
