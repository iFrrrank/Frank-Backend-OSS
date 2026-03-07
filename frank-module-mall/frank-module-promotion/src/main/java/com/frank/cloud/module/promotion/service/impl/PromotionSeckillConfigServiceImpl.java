package com.frank.cloud.module.promotion.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.date.LocalDateTimeUtils;
import com.frank.cloud.module.promotion.entity.PromotionSeckillConfigDO;
import com.frank.cloud.module.promotion.entity.convert.PromotionSeckillConfigConvert;
import com.frank.cloud.module.promotion.entity.vo.PromotionSeckillConfigCreateReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionSeckillConfigPageReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionSeckillConfigUpdateReqVO;
import com.frank.cloud.module.promotion.mapper.PromotionSeckillConfigMapper;
import com.frank.cloud.module.promotion.service.PromotionSeckillConfigService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalTime;
import java.util.Comparator;
import java.util.List;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.findFirst;
import static com.frank.cloud.framework.common.util.date.LocalDateTimeUtils.isBetween;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SECKILL_CONFIG_DISABLE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SECKILL_CONFIG_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SECKILL_CONFIG_TIME_CONFLICTS;

@Service
public class PromotionSeckillConfigServiceImpl implements PromotionSeckillConfigService {

    @Resource
    private PromotionSeckillConfigMapper seckillConfigMapper;

    /**
     * 创建秒杀配置
     *
     * @param createReqVO 创建秒杀配置请求
     * @return 秒杀配置 Id
     */
    @Override
    public Long createSeckillConfig(PromotionSeckillConfigCreateReqVO createReqVO) {
        // 校验秒杀配置的时间是否存在冲突
        validateSeckillConfigConflict(createReqVO.getStartTime(), createReqVO.getEndTime(), null);

        // 插入
        PromotionSeckillConfigDO seckillConfig = PromotionSeckillConfigConvert.INSTANCE.convert(createReqVO);
        seckillConfigMapper.insert(seckillConfig);
        // 返回
        return seckillConfig.getId();
    }

    /**
     * 更新秒杀配置
     *
     * @param updateReqVO 更新秒杀配置请求
     */
    @Override
    public void updateSeckillConfig(PromotionSeckillConfigUpdateReqVO updateReqVO) {
        // 校验秒杀配置是否存在
        validateSeckillConfigExists(updateReqVO.getId());
        // 校验秒杀配置的时间是否存在冲突
        validateSeckillConfigConflict(updateReqVO.getStartTime(), updateReqVO.getEndTime(), updateReqVO.getId());

        // 更新
        PromotionSeckillConfigDO updateObj = PromotionSeckillConfigConvert.INSTANCE.convert(updateReqVO);
        seckillConfigMapper.updateById(updateObj);
    }

    /**
     * 修改秒杀配置状态
     *
     * @param id     秒杀配置 Id
     * @param status 秒杀配置状态
     */
    @Override
    public void updateSeckillConfigStatus(Long id, Integer status) {
        // 校验秒杀配置是否存在
        validateSeckillConfigExists(id);

        // 更新状态
        seckillConfigMapper.updateById(new PromotionSeckillConfigDO().setId(id).setStatus(status));
    }

    /**
     * 删除秒杀配置
     *
     * @param id 秒杀配置 Id
     */
    @Override
    public void deleteSeckillConfig(Long id) {
        // 校验秒杀配置是否存在
        validateSeckillConfigExists(id);

        // 删除
        seckillConfigMapper.deleteById(id);
    }

    /**
     * 获取秒杀配置
     *
     * @param id 秒杀配置 Id
     * @return 秒杀配置
     */
    @Override
    public PromotionSeckillConfigDO getSeckillConfig(Long id) {
        return seckillConfigMapper.selectById(id);
    }

    /**
     * 获取所有秒杀配置列表
     *
     * @return 所有秒杀配置列表
     */
    @Override
    public List<PromotionSeckillConfigDO> getSeckillConfigList() {
        return seckillConfigMapper.selectList();
    }

    /**
     * 获取所有开启状态的秒杀配置精简列表
     *
     * @param status 秒杀配置状态
     * @return 所有开启状态的秒杀配置精简列表
     */
    @Override
    public List<PromotionSeckillConfigDO> getSeckillConfigListByStatus(Integer status) {
        List<PromotionSeckillConfigDO> list = seckillConfigMapper.selectListByStatus(status);
        list.sort(Comparator.comparing(PromotionSeckillConfigDO::getStartTime));
        return list;
    }

    /**
     * 获取秒杀配置分页列表
     *
     * @param pageVO 秒杀配置分页请求
     * @return 秒杀配置分页列表
     */
    @Override
    public PageResult<PromotionSeckillConfigDO> getSeckillConfigPage(PromotionSeckillConfigPageReqVO pageVO) {
        return seckillConfigMapper.selectPage(pageVO);
    }

    /**
     * 获取当前的秒杀时段
     * 要求必须处于开启状态、且在当前时间段内
     *
     * @return 秒杀时段
     */
    @Override
    public PromotionSeckillConfigDO getCurrentSeckillConfig() {
        List<PromotionSeckillConfigDO> list = seckillConfigMapper.selectList(PromotionSeckillConfigDO::getStatus, CommonStatusEnum.ENABLE.getStatus());
        return findFirst(list, config -> isBetween(config.getStartTime(), config.getEndTime()));
    }

    /**
     * 校验秒杀配置是否存在
     *
     * @param configIds 秒杀配置 Ids
     */
    @Override
    public void validateSeckillConfigExists(List<Long> configIds) {
        if (CollUtil.isEmpty(configIds)) {
            return;
        }
        // 1. 如果有数量不匹配，说明有不存在的，则抛出 SECKILL_CONFIG_NOT_EXISTS 业务异常
        List<PromotionSeckillConfigDO> configs = seckillConfigMapper.selectByIds(configIds);
        if (configs.size() != configIds.size()) {
            throw exception(SECKILL_CONFIG_NOT_EXISTS);
        }

        // 2. 如果存在关闭，则抛出 SECKILL_CONFIG_DISABLE 业务异常
        configs.forEach(config -> {
            if (ObjectUtil.equal(config.getStatus(), CommonStatusEnum.DISABLE.getStatus())) {
                throw exception(SECKILL_CONFIG_DISABLE);
            }
        });
    }

    /**
     * 校验秒杀配置是否存在
     *
     * @param id 秒杀配置 Id
     */
    private void validateSeckillConfigExists(Long id) {
        if (seckillConfigMapper.selectById(id) == null) {
            throw exception(SECKILL_CONFIG_NOT_EXISTS);
        }
    }

    /**
     * 校验秒杀配置的时间是否存在冲突
     *
     * @param startTimeStr 开始时间
     * @param endTimeStr   结束时间
     */
    private void validateSeckillConfigConflict(String startTimeStr, String endTimeStr, Long id) {
        // 1. 查询出所有的时段配置
        LocalTime startTime = LocalTime.parse(startTimeStr);
        LocalTime endTime = LocalTime.parse(endTimeStr);
        List<PromotionSeckillConfigDO> configs = seckillConfigMapper.selectList();
        // 更新时排除自己
        if (id != null) {
            configs.removeIf(item -> ObjectUtil.equal(item.getId(), id));
        }

        // 2. 判断是否有重叠的时间
        boolean hasConflict = configs.stream().anyMatch(config -> LocalDateTimeUtils.isOverlap(startTime, endTime, LocalTime.parse(config.getStartTime()), LocalTime.parse(config.getEndTime())));
        if (hasConflict) {
            throw exception(SECKILL_CONFIG_TIME_CONFLICTS);
        }
    }
}
