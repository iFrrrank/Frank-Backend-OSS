package com.frank.cloud.module.trade.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.trade.entity.DeliveryExpressTemplateChargeDO;
import com.frank.cloud.module.trade.entity.DeliveryExpressTemplateDO;
import com.frank.cloud.module.trade.entity.DeliveryExpressTemplateFreeDO;
import com.frank.cloud.module.trade.entity.convert.DeliveryExpressTemplateConvert;
import com.frank.cloud.module.trade.entity.vo.DeliveryExpressTemplateChargeBaseVO;
import com.frank.cloud.module.trade.entity.vo.DeliveryExpressTemplateCreateReqVO;
import com.frank.cloud.module.trade.entity.vo.DeliveryExpressTemplateDetailRespVO;
import com.frank.cloud.module.trade.entity.vo.DeliveryExpressTemplateFreeBaseVO;
import com.frank.cloud.module.trade.entity.vo.DeliveryExpressTemplatePageReqVO;
import com.frank.cloud.module.trade.entity.vo.DeliveryExpressTemplateUpdateReqVO;
import com.frank.cloud.module.trade.mapper.DeliveryExpressTemplateChargeMapper;
import com.frank.cloud.module.trade.mapper.DeliveryExpressTemplateFreeMapper;
import com.frank.cloud.module.trade.mapper.DeliveryExpressTemplateMapper;
import com.frank.cloud.module.trade.service.DeliveryExpressTemplateService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Collection;
import java.util.List;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.diffList;
import static com.frank.cloud.module.constants.ErrorCodeConstants.EXPRESS_TEMPLATE_NAME_DUPLICATE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.EXPRESS_TEMPLATE_NOT_EXISTS;

@Service
public class DeliveryExpressTemplateServiceImpl implements DeliveryExpressTemplateService {

    @Resource
    private DeliveryExpressTemplateMapper expressTemplateMapper;

    @Resource
    private DeliveryExpressTemplateChargeMapper expressTemplateChargeMapper;

    @Resource
    private DeliveryExpressTemplateFreeMapper expressTemplateFreeMapper;

    /**
     * 创建快递运费模板
     *
     * @param createReqVO 创建快递运费模板请求
     * @return 快递运费模板 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createDeliveryExpressTemplate(DeliveryExpressTemplateCreateReqVO createReqVO) {
        // 校验模板名是否唯一
        validateTemplateNameUnique(createReqVO.getName(), null);

        // 插入
        DeliveryExpressTemplateDO template = DeliveryExpressTemplateConvert.INSTANCE.convert(createReqVO);
        expressTemplateMapper.insert(template);
        // 插入运费模板计费表
        if (CollUtil.isNotEmpty(createReqVO.getCharges())) {
            expressTemplateChargeMapper.insertBatch(DeliveryExpressTemplateConvert.INSTANCE.convertTemplateChargeList(template.getId(), createReqVO.getChargeMode(), createReqVO.getCharges())
            );
        }
        // 插入运费模板包邮表
        if (CollUtil.isNotEmpty(createReqVO.getFrees())) {
            expressTemplateFreeMapper.insertBatch(DeliveryExpressTemplateConvert.INSTANCE.convertTemplateFreeList(template.getId(), createReqVO.getFrees()));
        }
        return template.getId();
    }

    /**
     * 更新快递运费模板
     *
     * @param updateReqVO 更新快递运费模板请求
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateDeliveryExpressTemplate(DeliveryExpressTemplateUpdateReqVO updateReqVO) {
        // 校验快递运费模板是否存在
        validateDeliveryExpressTemplateExists(updateReqVO.getId());
        // 校验模板名是否唯一
        validateTemplateNameUnique(updateReqVO.getName(), updateReqVO.getId());

        // 更新运费从表
        updateExpressTemplateCharge(updateReqVO.getId(), updateReqVO.getChargeMode(), updateReqVO.getCharges());
        // 更新包邮从表
        updateExpressTemplateFree(updateReqVO.getId(), updateReqVO.getFrees());
        // 更新模板主表
        DeliveryExpressTemplateDO updateObj = DeliveryExpressTemplateConvert.INSTANCE.convert(updateReqVO);
        expressTemplateMapper.updateById(updateObj);
    }

    /**
     * 删除快递运费模板
     *
     * @param id 快递运费模板 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteDeliveryExpressTemplate(Long id) {
        // 校验快递运费模板是否存在
        validateDeliveryExpressTemplateExists(id);

        // 删除主表
        expressTemplateMapper.deleteById(id);
        // 删除运费从表
        expressTemplateChargeMapper.deleteByTemplateId(id);
        // 删除包邮从表
        expressTemplateFreeMapper.deleteByTemplateId(id);
    }

    /**
     * 获取快递运费模板
     *
     * @param id 快递运费模板 Id
     * @return 快递运费模板
     */
    @Override
    public DeliveryExpressTemplateDetailRespVO getDeliveryExpressTemplate(Long id) {
        List<DeliveryExpressTemplateChargeDO> chargeList = expressTemplateChargeMapper.selectListByTemplateId(id);
        List<DeliveryExpressTemplateFreeDO> freeList = expressTemplateFreeMapper.selectListByTemplateId(id);
        DeliveryExpressTemplateDO template = expressTemplateMapper.selectById(id);
        return DeliveryExpressTemplateConvert.INSTANCE.convert(template, chargeList, freeList);
    }

    /**
     * 获取快递运费模板列表
     *
     * @return 快递运费模板列表
     */
    @Override
    public List<DeliveryExpressTemplateDO> getDeliveryExpressTemplateList() {
        return expressTemplateMapper.selectList();
    }

    /**
     * 获取快递运费模板列表
     *
     * @param ids 快递运费模板 Ids
     * @return 快递运费模板列表
     */
    @Override
    public List<DeliveryExpressTemplateDO> getDeliveryExpressTemplateList(Collection<Long> ids) {
        return expressTemplateMapper.selectByIds(ids);
    }

    /**
     * 获取快递运费模板分页列表
     *
     * @param pageVO 快递运费模板分页请求
     * @return 快递运费模板分页列表
     */
    @Override
    public PageResult<DeliveryExpressTemplateDO> getDeliveryExpressTemplatePage(DeliveryExpressTemplatePageReqVO pageVO) {
        return expressTemplateMapper.selectPage(pageVO);
    }

    /**
     * 校验运费模板名是否唯一
     *
     * @param name 模板名称
     * @param id   运费模板编号（可以为 null）
     */
    private void validateTemplateNameUnique(String name, Long id) {
        DeliveryExpressTemplateDO template = expressTemplateMapper.selectByName(name);
        if (template == null) {
            return;
        }
        // 如果 id 为空
        if (id == null) {
            throw exception(EXPRESS_TEMPLATE_NAME_DUPLICATE);
        }
        if (!template.getId().equals(id)) {
            throw exception(EXPRESS_TEMPLATE_NAME_DUPLICATE);
        }
    }

    /**
     * 校验快递运费模板是否存在
     *
     * @param id 快递运费模板 Id
     */
    private void validateDeliveryExpressTemplateExists(Long id) {
        if (expressTemplateMapper.selectById(id) == null) {
            throw exception(EXPRESS_TEMPLATE_NOT_EXISTS);
        }
    }

    /**
     * 更新运费从表
     *
     * @param templateId 快递运费模板 Id
     * @param chargeMode 收费模式
     * @param charges    收费
     */
    private void updateExpressTemplateCharge(Long templateId, Integer chargeMode, List<DeliveryExpressTemplateChargeBaseVO> charges) {
        // 第一步，对比新老数据，获得添加、修改、删除的列表
        List<DeliveryExpressTemplateChargeDO> oldList = expressTemplateChargeMapper.selectListByTemplateId(templateId);
        List<DeliveryExpressTemplateChargeDO> newList = DeliveryExpressTemplateConvert.INSTANCE.convertTemplateChargeList(templateId, chargeMode, charges);
        List<List<DeliveryExpressTemplateChargeDO>> diffList = diffList(oldList, newList, (oldVal, newVal) -> {
            boolean same = ObjectUtil.equal(oldVal.getId(), newVal.getId());
            if (same) {
                newVal.setChargeMode(chargeMode); // 更新下收费模式
            }
            return same;
        });

        // 第二步，批量添加、修改、删除
        if (CollUtil.isNotEmpty(diffList.get(0))) {
            expressTemplateChargeMapper.insertBatch(diffList.get(0));
        }
        if (CollUtil.isNotEmpty(diffList.get(1))) {
            expressTemplateChargeMapper.updateBatch(diffList.get(1));
        }
        if (CollUtil.isNotEmpty(diffList.get(2))) {
            expressTemplateChargeMapper.deleteByIds(convertList(diffList.get(2), DeliveryExpressTemplateChargeDO::getId));
        }
    }

    /**
     * 更新包邮从表
     *
     * @param templateId 快递运费模板 Id
     * @param frees      运费
     */
    private void updateExpressTemplateFree(Long templateId, List<DeliveryExpressTemplateFreeBaseVO> frees) {
        // 第一步，对比新老数据，获得添加、修改、删除的列表
        List<DeliveryExpressTemplateFreeDO> oldList = expressTemplateFreeMapper.selectListByTemplateId(templateId);
        List<DeliveryExpressTemplateFreeDO> newList = DeliveryExpressTemplateConvert.INSTANCE.convertTemplateFreeList(templateId, frees);
        List<List<DeliveryExpressTemplateFreeDO>> diffList = diffList(oldList, newList,
                (oldVal, newVal) -> ObjectUtil.equal(oldVal.getId(), newVal.getId()));

        // 第二步，批量添加、修改、删除
        if (CollUtil.isNotEmpty(diffList.get(0))) {
            expressTemplateFreeMapper.insertBatch(diffList.get(0));
        }
        if (CollUtil.isNotEmpty(diffList.get(1))) {
            expressTemplateFreeMapper.updateBatch(diffList.get(1));
        }
        if (CollUtil.isNotEmpty(diffList.get(2))) {
            expressTemplateFreeMapper.deleteByIds(convertList(diffList.get(2), DeliveryExpressTemplateFreeDO::getId));
        }
    }
}
