package com.frank.cloud.module.promotion.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.ListUtil;
import cn.hutool.core.util.StrUtil;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.promotion.entity.DiyPageDO;
import com.frank.cloud.module.promotion.entity.convert.DiyPageConvert;
import com.frank.cloud.module.promotion.entity.vo.DiyPageCreateReqVO;
import com.frank.cloud.module.promotion.entity.vo.DiyPagePageReqVO;
import com.frank.cloud.module.promotion.entity.vo.DiyPagePropertyUpdateRequestVO;
import com.frank.cloud.module.promotion.entity.vo.DiyPageUpdateReqVO;
import com.frank.cloud.module.promotion.mapper.DiyPageMapper;
import com.frank.cloud.module.promotion.service.DiyPageService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collection;
import java.util.List;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.DIY_PAGE_NAME_USED;
import static com.frank.cloud.module.constants.ErrorCodeConstants.DIY_PAGE_NOT_EXISTS;

@Service
public class DiyPageServiceImpl implements DiyPageService {

    @Resource
    private DiyPageMapper diyPageMapper;

    /**
     * 创建装修页面
     *
     * @param createReqVO 创建装修页面请求
     * @return 装修页面 Id
     */
    @Override
    public Long createDiyPage(DiyPageCreateReqVO createReqVO) {
        // 校验名称唯一
        validateNameUnique(null, createReqVO.getTemplateId(), createReqVO.getName());
        // 插入
        DiyPageDO diyPage = DiyPageConvert.INSTANCE.convert(createReqVO);
        diyPage.setProperty("{}");
        diyPageMapper.insert(diyPage);
        return diyPage.getId();
    }

    /**
     * 更新装修页面
     *
     * @param updateReqVO 更新装修页面请求
     */
    @Override
    public void updateDiyPage(DiyPageUpdateReqVO updateReqVO) {
        // 校验装修页面是否存在
        validateDiyPageExists(updateReqVO.getId());
        // 校验装修页面名称是否唯一
        validateNameUnique(updateReqVO.getId(), updateReqVO.getTemplateId(), updateReqVO.getName());
        // 更新
        DiyPageDO updateObj = DiyPageConvert.INSTANCE.convert(updateReqVO);
        diyPageMapper.updateById(updateObj);
    }

    /**
     * 删除装修页面
     *
     * @param id 装修页面 Id
     */
    @Override
    public void deleteDiyPage(Long id) {
        // 校验装修页面是否存在
        validateDiyPageExists(id);
        // 删除
        diyPageMapper.deleteById(id);
    }

    /**
     * 获取装修页面
     *
     * @param id 装修页面 Id
     * @return 装修页面
     */
    @Override
    public DiyPageDO getDiyPage(Long id) {
        return diyPageMapper.selectById(id);
    }

    /**
     * 获取装修页面列表
     *
     * @param ids 装修页面 Ids
     * @return 装修页面列表
     */
    @Override
    public List<DiyPageDO> getDiyPageList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return ListUtil.empty();
        }
        return diyPageMapper.selectByIds(ids);
    }

    /**
     * 获取装修页面分页列表
     *
     * @param pageVO 装修页面分页请求
     * @return 装修页面分页列表
     */
    @Override
    public PageResult<DiyPageDO> getDiyPagePage(DiyPagePageReqVO pageVO) {
        return diyPageMapper.selectPage(pageVO);
    }

    /**
     * 更新装修页面属性
     *
     * @param updateReqVO 更新装修页面属性请求
     */
    @Override
    public void updateDiyPageProperty(DiyPagePropertyUpdateRequestVO updateReqVO) {
        // 校验装修页面是否存在
        validateDiyPageExists(updateReqVO.getId());
        // 更新
        DiyPageDO updateObj = DiyPageConvert.INSTANCE.convert(updateReqVO);
        diyPageMapper.updateById(updateObj);
    }

    /**
     * 获取模板所属的页面列表
     *
     * @param templateId 装修模板 Id
     * @return 装修页面列表
     */
    @Override
    public List<DiyPageDO> getDiyPageByTemplateId(Long templateId) {
        return diyPageMapper.selectListByTemplateId(templateId);
    }

    /**
     * 校验装修页面在同一个装修模版下的名字是否是唯一的
     *
     * @param id         装修页面 Id
     * @param templateId 装修模版 Id
     * @param name       装修页面名字
     */
    void validateNameUnique(Long id, Long templateId, String name) {
        if (templateId != null || StrUtil.isBlank(name)) {
            return;
        }
        DiyPageDO page = diyPageMapper.selectByNameAndTemplateIdIsNull(name);
        if (page == null) {
            return;
        }
        // 如果 id 为空，说明不用比较是否为相同 id 的页面
        if (id == null) {
            throw exception(DIY_PAGE_NAME_USED, name);
        }
        if (!page.getId().equals(id)) {
            throw exception(DIY_PAGE_NAME_USED, name);
        }
    }

    /**
     * 校验装修页面是否存在
     *
     * @param id 装修页面 Id
     */
    private void validateDiyPageExists(Long id) {
        if (diyPageMapper.selectById(id) == null) {
            throw exception(DIY_PAGE_NOT_EXISTS);
        }
    }
}
