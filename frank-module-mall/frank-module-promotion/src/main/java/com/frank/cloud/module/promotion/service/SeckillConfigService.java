package com.frank.cloud.module.promotion.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.promotion.entity.SeckillConfigDO;
import com.frank.cloud.module.promotion.entity.vo.SeckillConfigCreateReqVO;
import com.frank.cloud.module.promotion.entity.vo.SeckillConfigPageReqVO;
import com.frank.cloud.module.promotion.entity.vo.SeckillConfigUpdateReqVO;

import javax.validation.Valid;
import java.util.List;

public interface SeckillConfigService {

    /**
     * 创建秒杀配置
     *
     * @param createReqVO 创建秒杀配置请求
     * @return 秒杀配置 Id
     */
    Long createSeckillConfig(@Valid SeckillConfigCreateReqVO createReqVO);

    /**
     * 更新秒杀配置
     *
     * @param updateReqVO 更新秒杀配置请求
     */
    void updateSeckillConfig(@Valid SeckillConfigUpdateReqVO updateReqVO);

    /**
     * 修改秒杀配置状态
     *
     * @param id     秒杀配置 Id
     * @param status 秒杀配置状态
     */
    void updateSeckillConfigStatus(Long id, Integer status);

    /**
     * 删除秒杀配置
     *
     * @param id 秒杀配置 Id
     */
    void deleteSeckillConfig(Long id);

    /**
     * 获取秒杀配置
     *
     * @param id 秒杀配置 Id
     * @return 秒杀配置
     */
    SeckillConfigDO getSeckillConfig(Long id);

    /**
     * 获取所有秒杀配置列表
     *
     * @return 所有秒杀配置列表
     */
    List<SeckillConfigDO> getSeckillConfigList();

    /**
     * 获取所有开启状态的秒杀配置精简列表
     *
     * @param status 秒杀配置状态
     * @return 所有开启状态的秒杀配置精简列表
     */
    List<SeckillConfigDO> getSeckillConfigListByStatus(Integer status);

    /**
     * 获取秒杀配置分页列表
     *
     * @param pageVO 秒杀配置分页请求
     * @return 秒杀配置分页列表
     */
    PageResult<SeckillConfigDO> getSeckillConfigPage(@Valid SeckillConfigPageReqVO pageVO);

    /**
     * 校验秒杀配置是否存在
     *
     * @param configIds 秒杀配置 Ids
     */
    void validateSeckillConfigExists(List<Long> configIds);
}
