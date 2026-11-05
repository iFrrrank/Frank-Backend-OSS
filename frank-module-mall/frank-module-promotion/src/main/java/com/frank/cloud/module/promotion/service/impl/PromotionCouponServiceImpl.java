package com.frank.cloud.module.promotion.service.impl;

import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.extra.spring.SpringUtil;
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
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMultiMap;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSet;
import static com.frank.cloud.framework.common.util.collection.MapUtils.findAndThen;
import static com.frank.cloud.module.constants.ErrorCodeConstants.COUPON_DELETE_FAIL_USED;
import static com.frank.cloud.module.constants.ErrorCodeConstants.COUPON_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.COUPON_STATUS_NOT_UNUSED;
import static com.frank.cloud.module.constants.ErrorCodeConstants.COUPON_STATUS_NOT_USED;
import static com.frank.cloud.module.constants.ErrorCodeConstants.COUPON_TEMPLATE_CANNOT_TAKE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.COUPON_TEMPLATE_EXPIRED;
import static com.frank.cloud.module.constants.ErrorCodeConstants.COUPON_TEMPLATE_NOT_ENOUGH;
import static com.frank.cloud.module.constants.ErrorCodeConstants.COUPON_TEMPLATE_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.COUPON_TEMPLATE_USER_ALREADY_TAKE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.COUPON_VALID_TIME_NOT_NOW;
import static java.util.Arrays.asList;

@Slf4j
@Service
@Validated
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
        // 获取用户 Id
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
     * 获取用户的优惠劵列表
     *
     * @param userId 用户 Id
     * @param status 优惠劵状态
     * @return 优惠劵列表
     */
    @Override
    public List<PromotionCouponDO> getCouponList(Long userId, Integer status) {
        return couponMapper.selectListByUserIdAndStatus(userId, status);
    }

    /**
     * 使用优惠劵
     *
     * @param id      优惠劵 Id
     * @param userId  用户 Id
     * @param orderId 订单编号
     */
    @Override
    public void useCoupon(Long id, Long userId, Long orderId) {
        // 校验状态
        PromotionCouponDO coupon = couponMapper.selectByIdAndUserId(id, userId);
        if (ObjectUtil.notEqual(coupon.getStatus(), CouponStatusEnum.UNUSED.getStatus())) {
            throw exception(COUPON_STATUS_NOT_UNUSED);
        }
        // 校验有效期；为避免定时器没跑，实际优惠劵已经过期
        if (!LocalDateTimeUtils.isBetween(coupon.getValidStartTime(), coupon.getValidEndTime())) {
            throw exception(COUPON_VALID_TIME_NOT_NOW);
        }

        // 更新状态
        int updateCount = couponMapper.updateByIdAndStatus(id, CouponStatusEnum.UNUSED.getStatus(),
                new PromotionCouponDO().setStatus(CouponStatusEnum.USED.getStatus()).setUseOrderId(orderId).setUseTime(LocalDateTime.now()));
        if (updateCount == 0) {
            throw exception(COUPON_STATUS_NOT_UNUSED);
        }
    }

    /**
     * 退还已使用的优惠券
     *
     * @param id 优惠券 Id
     */
    @Override
    public void returnUsedCoupon(Long id) {
        // 校验存在
        PromotionCouponDO coupon = couponMapper.selectById(id);
        if (coupon == null) {
            throw exception(COUPON_NOT_EXISTS);
        }
        // 校验状态
        if (ObjectUtil.notEqual(coupon.getStatus(), CouponStatusEnum.USED.getStatus())) {
            throw exception(COUPON_STATUS_NOT_USED);
        }

        // 退还
        Integer status = LocalDateTimeUtils.beforeNow(coupon.getValidEndTime()) ? CouponStatusEnum.EXPIRE.getStatus() : CouponStatusEnum.UNUSED.getStatus();
        int updateCount = couponMapper.updateByIdAndStatus(id, CouponStatusEnum.USED.getStatus(), new PromotionCouponDO().setStatus(status));
        if (updateCount == 0) {
            throw exception(COUPON_STATUS_NOT_USED);
        }
    }

    /**
     * 【管理员】给指定用户批量发送优惠券
     *
     * @param giveCoupons key: 优惠劵模版 Id，value：对应的数量
     * @param userId      用户 Id
     * @return 优惠券 Ids
     */
    @Override
    public List<Long> takeCouponsByAdmin(Map<Long, Integer> giveCoupons, Long userId) {
        if (CollUtil.isEmpty(giveCoupons)) {
            return Collections.emptyList();
        }

        List<Long> couponIds = new ArrayList<>();
        // 循环发放
        for (Map.Entry<Long, Integer> entry : giveCoupons.entrySet()) {
            try {
                for (int i = 0; i < entry.getValue(); i++) {
                    Map<Long, List<Long>> userCouponIdsMap = getSelf().takeCoupon(entry.getKey(), CollUtil.newHashSet(userId), CouponTakeTypeEnum.ADMIN);
                    findAndThen(userCouponIdsMap, userId, couponIds::addAll);
                }
            } catch (Exception e) {
                log.error("[takeCouponsByAdmin][coupon({}) 优惠券发放失败 userId({})]", entry, userId, e);
            }
        }
        return couponIds;
    }

    /**
     * 【管理员】作废指定用户的指定优惠劵
     *
     * @param giveCouponIds 赠送的优惠券 Id
     * @param userId        用户 Id
     */
    @Override
    public void invalidateCouponsByAdmin(List<Long> giveCouponIds, Long userId) {
        // 循环收回
        for (Long couponId : giveCouponIds) {
            // couponId 为空或 0 则跳过
            if (null == couponId || couponId <= 0) {
                continue;
            }
            try {
                getSelf().invalidateCoupon(couponId, userId);
            } catch (Exception e) {
                log.error("[invalidateCouponsByAdmin][couponId({}) 收回优惠券失败]", couponId, e);
            }
        }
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

    /**
     * 【管理员】收回优惠券
     *
     * @param couponId 优惠券模版 Id
     * @param userId   用户 Id
     */
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRES_NEW) // 每次调用开启一个新的事务，避免在一个大的事务里面
    public void invalidateCoupon(Long couponId, Long userId) {
        if (couponId == null || couponId <= 0) {
            return;
        }
        // 1.1 校验优惠券
        PromotionCouponDO coupon = couponMapper.selectByIdAndUserId(couponId, userId);
        if (coupon == null) {
            throw exception(COUPON_NOT_EXISTS);
        }
        // 1.2 校验模板
        PromotionCouponTemplateDO couponTemplate = couponTemplateService.getCouponTemplate(coupon.getTemplateId());
        if (couponTemplate == null) {
            throw exception(COUPON_TEMPLATE_NOT_EXISTS);
        }
        // 1.3 校验优惠券是否已经使用，如若使用则先不管
        if (ObjUtil.equal(coupon.getStatus(), CouponStatusEnum.USED.getStatus())) {
            log.info("[invalidateCoupon][coupon({}) 已经使用，无法作废]", couponId);
            return;
        }

        // 2.1 减少优惠劵模板的领取数量
        couponTemplateService.updateCouponTemplateTakeCount(couponTemplate.getId(), -1);
        // 2.2 作废优惠劵
        couponMapper.deleteById(couponId);
    }

    /**
     * 获取自身的代理对象，解决 AOP 生效问题
     *
     * @return 自己
     */
    private PromotionCouponServiceImpl getSelf() {
        return SpringUtil.getBean(getClass());
    }
}
