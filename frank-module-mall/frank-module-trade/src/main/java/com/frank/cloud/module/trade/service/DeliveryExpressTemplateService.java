package com.frank.cloud.module.trade.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.trade.entity.DeliveryExpressTemplateDO;
import com.frank.cloud.module.trade.entity.vo.DeliveryExpressTemplateCreateReqVO;
import com.frank.cloud.module.trade.entity.vo.DeliveryExpressTemplateDetailRespVO;
import com.frank.cloud.module.trade.entity.vo.DeliveryExpressTemplatePageReqVO;
import com.frank.cloud.module.trade.entity.vo.DeliveryExpressTemplateUpdateReqVO;

import javax.validation.Valid;
import java.util.Collection;
import java.util.List;

public interface DeliveryExpressTemplateService {

    /**
     * 创建快递运费模板
     *
     * @param createReqVO 创建快递运费模板请求
     * @return 快递运费模板 Id
     */
    Long createDeliveryExpressTemplate(@Valid DeliveryExpressTemplateCreateReqVO createReqVO);

    /**
     * 更新快递运费模板
     *
     * @param updateReqVO 更新快递运费模板请求
     */
    void updateDeliveryExpressTemplate(@Valid DeliveryExpressTemplateUpdateReqVO updateReqVO);

    /**
     * 删除快递运费模板
     *
     * @param id 快递运费模板 Id
     */
    void deleteDeliveryExpressTemplate(Long id);

    /**
     * 获取快递运费模板
     *
     * @param id 快递运费模板 Id
     * @return 快递运费模板
     */
    DeliveryExpressTemplateDetailRespVO getDeliveryExpressTemplate(Long id);

    /**
     * 获取快递运费模板列表
     *
     * @return 快递运费模板列表
     */
    List<DeliveryExpressTemplateDO> getDeliveryExpressTemplateList();

    /**
     * 获取快递运费模板列表
     *
     * @param ids 快递运费模板 Ids
     * @return 快递运费模板列表
     */
    List<DeliveryExpressTemplateDO> getDeliveryExpressTemplateList(Collection<Long> ids);

    /**
     * 获取快递运费模板分页列表
     *
     * @param pageVO 快递运费模板分页请求
     * @return 快递运费模板分页列表
     */
    PageResult<DeliveryExpressTemplateDO> getDeliveryExpressTemplatePage(@Valid DeliveryExpressTemplatePageReqVO pageVO);
}
