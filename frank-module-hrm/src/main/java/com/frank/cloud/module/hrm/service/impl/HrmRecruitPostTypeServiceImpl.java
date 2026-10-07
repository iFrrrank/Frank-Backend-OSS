package com.frank.cloud.module.hrm.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.frank.cloud.module.hrm.entity.HrmRecruitPostTypeDO;
import com.frank.cloud.module.hrm.mapper.HrmRecruitPostTypeMapper;
import com.frank.cloud.module.hrm.service.HrmRecruitPostTypeService;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.RECRUIT_POST_TYPE_NOT_EXISTS;

@Service
@Validated
public class HrmRecruitPostTypeServiceImpl implements HrmRecruitPostTypeService {

    @Resource
    private HrmRecruitPostTypeMapper recruitPostTypeMapper;

    /**
     * 校验招聘职位类型是否存在
     *
     * @param id 招聘职位类型 Id
     */
    @Override
    public void validateRecruitPostTypeExists(Long id) {
        if (id == null) {
            return;
        }
        if (recruitPostTypeMapper.selectById(id) == null) {
            throw exception(RECRUIT_POST_TYPE_NOT_EXISTS);
        }
    }

    /**
     * 获取指定编号的招聘职位类型列表
     *
     * @param ids 招聘职位类型编号集合
     * @return 招聘职位类型列表
     */
    @Override
    public List<HrmRecruitPostTypeDO> getRecruitPostTypeListByIds(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return Collections.emptyList();
        }
        return recruitPostTypeMapper.selectByIds(ids);
    }

    /**
     * 获取招聘职位类型列表
     *
     * @param status 招聘职位状态
     * @return 招聘职位类型列表
     */
    @Override
    public List<HrmRecruitPostTypeDO> getRecruitPostTypeList(Integer status) {
        return recruitPostTypeMapper.selectListByStatus(status);
    }
}
