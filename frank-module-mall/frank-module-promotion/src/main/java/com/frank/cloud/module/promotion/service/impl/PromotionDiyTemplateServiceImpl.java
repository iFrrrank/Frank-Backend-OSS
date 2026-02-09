package com.frank.cloud.module.promotion.service.impl;

import cn.hutool.core.util.BooleanUtil;
import cn.hutool.core.util.StrUtil;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.promotion.entity.PromotionDiyTemplateDO;
import com.frank.cloud.module.promotion.entity.convert.PromotionDiyPageConvert;
import com.frank.cloud.module.promotion.entity.convert.PromotionDiyTemplateConvert;
import com.frank.cloud.module.promotion.entity.vo.PromotionDiyTemplateCreateReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionDiyTemplatePageReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionDiyTemplatePropertyUpdateRequestVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionDiyTemplateUpdateReqVO;
import com.frank.cloud.module.promotion.mapper.PromotionDiyTemplateMapper;
import com.frank.cloud.module.promotion.service.PromotionDiyPageService;
import com.frank.cloud.module.promotion.service.PromotionDiyTemplateService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.time.LocalDateTime;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.DIY_TEMPLATE_NAME_USED;
import static com.frank.cloud.module.constants.ErrorCodeConstants.DIY_TEMPLATE_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.DIY_TEMPLATE_USED_CANNOT_DELETE;

@Service
public class PromotionDiyTemplateServiceImpl implements PromotionDiyTemplateService {

    @Resource
    private PromotionDiyTemplateMapper diyTemplateMapper;

    @Resource
    private PromotionDiyPageService diyPageService;

    /**
     * 创建装修模板
     *
     * @param createReqVO 创建装修模板请求
     * @return 装修模板 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createDiyTemplate(PromotionDiyTemplateCreateReqVO createReqVO) {
        // 校验装修模板名称是否唯一
        validateNameUnique(null, createReqVO.getName());
        // 插入
        PromotionDiyTemplateDO diyTemplate = PromotionDiyTemplateConvert.INSTANCE.convert(createReqVO);
        diyTemplate.setProperty("{}");
        diyTemplateMapper.insert(diyTemplate);
        // 创建默认页面
        createDefaultPage(diyTemplate);
        // 返回
        return diyTemplate.getId();
    }

    /**
     * 更新装修模板
     *
     * @param updateReqVO 更新装修模板请求
     */
    @Override
    public void updateDiyTemplate(PromotionDiyTemplateUpdateReqVO updateReqVO) {
        // 校验装修模板是否存在
        validateDiyTemplateExists(updateReqVO.getId());
        // 校验装修模板名称是否唯一
        validateNameUnique(updateReqVO.getId(), updateReqVO.getName());
        // 更新
        PromotionDiyTemplateDO updateObj = PromotionDiyTemplateConvert.INSTANCE.convert(updateReqVO);
        diyTemplateMapper.updateById(updateObj);
    }

    /**
     * 使用装修模板
     *
     * @param id 装修模板 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void useDiyTemplate(Long id) {
        // 校验装修模板是否存在
        validateDiyTemplateExists(id);
        // 已使用的更新为未使用
        PromotionDiyTemplateDO used = diyTemplateMapper.selectByUsed(true);
        if (used != null) {
            // 如果 id 相同，说明未发生变化
            if (used.getId().equals(id)) {
                return;
            }
            this.updateTemplateUsed(used.getId(), false, null);
        }
        // 更新为已使用
        this.updateTemplateUsed(id, true, LocalDateTime.now());
    }

    /**
     * 删除装修模板
     *
     * @param id 装修模板 Id
     */
    @Override
    public void deleteDiyTemplate(Long id) {
        // 校验装修模板是否存在
        PromotionDiyTemplateDO diyTemplateDO = validateDiyTemplateExists(id);
        // 校验装修模板是否在使用中
        if (BooleanUtil.isTrue(diyTemplateDO.getUsed())) {
            throw exception(DIY_TEMPLATE_USED_CANNOT_DELETE);
        }
        // 删除
        diyTemplateMapper.deleteById(id);
    }

    /**
     * 获取装修模板
     *
     * @param id 装修模板 Id
     * @return 装修模板
     */
    @Override
    public PromotionDiyTemplateDO getDiyTemplate(Long id) {
        return diyTemplateMapper.selectById(id);
    }

    /**
     * 获取装修模板分页列表
     *
     * @param pageVO 装修模板分页请求
     * @return 装修模板分页列表
     */
    @Override
    public PageResult<PromotionDiyTemplateDO> getDiyTemplatePage(PromotionDiyTemplatePageReqVO pageVO) {
        return diyTemplateMapper.selectPage(pageVO);
    }

    /**
     * 更新装修模板属性
     *
     * @param updateReqVO 更新装修模板属性请求
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateDiyTemplateProperty(PromotionDiyTemplatePropertyUpdateRequestVO updateReqVO) {
        // 校验装修模板是否存在
        validateDiyTemplateExists(updateReqVO.getId());
        // 更新模板属性
        PromotionDiyTemplateDO updateObj = PromotionDiyTemplateConvert.INSTANCE.convert(updateReqVO);
        diyTemplateMapper.updateById(updateObj);
    }

    /**
     * 校验装修模板名称是否唯一
     *
     * @param id   装修模板 Id
     * @param name 装修模板名称
     */
    void validateNameUnique(Long id, String name) {
        if (StrUtil.isBlank(name)) {
            return;
        }
        PromotionDiyTemplateDO template = diyTemplateMapper.selectByName(name);
        if (template == null) {
            return;
        }
        // 如果 id 为空，说明不用比较是否为相同 id 的模板
        if (id == null) {
            throw exception(DIY_TEMPLATE_NAME_USED, name);
        }
        if (!template.getId().equals(id)) {
            throw exception(DIY_TEMPLATE_NAME_USED, name);
        }
    }

    /**
     * 创建装修模板下面的默认页面
     * 默认创建两个页面：首页、我的
     *
     * @param diyTemplate 模板对象
     */
    private void createDefaultPage(PromotionDiyTemplateDO diyTemplate) {
        String remark = String.format("模板【%s】自动创建", diyTemplate.getName());
        diyPageService.createDiyPage(PromotionDiyPageConvert.INSTANCE.convertCreateVo(diyTemplate.getId(), "首页", remark));
        diyPageService.createDiyPage(PromotionDiyPageConvert.INSTANCE.convertCreateVo(diyTemplate.getId(), "我的", remark));
    }

    /**
     * 校验装修模板是否存在
     *
     * @param id 装修模板 Id
     * @return 装修模板
     */
    private PromotionDiyTemplateDO validateDiyTemplateExists(Long id) {
        PromotionDiyTemplateDO diyTemplateDO = diyTemplateMapper.selectById(id);
        if (diyTemplateDO == null) {
            throw exception(DIY_TEMPLATE_NOT_EXISTS);
        }
        return diyTemplateDO;
    }

    /**
     * 更新装修模板是否使用
     *
     * @param id       装修模板 Id
     * @param used     是否使用
     * @param usedTime 使用时间
     */
    private void updateTemplateUsed(Long id, Boolean used, LocalDateTime usedTime) {
        PromotionDiyTemplateDO updateObj = new PromotionDiyTemplateDO().setId(id).setUsed(used).setUsedTime(usedTime);
        diyTemplateMapper.updateById(updateObj);
    }
}
