package com.frank.cloud.module.system.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.system.entity.SystemPostDO;
import com.frank.cloud.module.system.entity.vo.SystemPostPageReqVO;
import com.frank.cloud.module.system.entity.vo.SystemPostSaveReqVO;
import com.frank.cloud.module.system.mapper.SystemPostMapper;
import com.frank.cloud.module.system.service.SystemPostService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;
import static com.frank.cloud.module.constants.ErrorCodeConstants.POST_CODE_DUPLICATE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.POST_NAME_DUPLICATE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.POST_NOT_ENABLE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.POST_NOT_FOUND;

@Service
public class SystemPostServiceImpl implements SystemPostService {

    @Resource
    private SystemPostMapper postMapper;

    /**
     * 创建岗位
     *
     * @param createReqVO 创建岗位请求
     * @return 岗位 Id
     */
    @Override
    public Long createPost(SystemPostSaveReqVO createReqVO) {
        // 校验正确性
        validatePostForCreateOrUpdate(null, createReqVO.getName(), createReqVO.getCode());
        // 插入岗位
        SystemPostDO post = BeanUtils.toBean(createReqVO, SystemPostDO.class);
        postMapper.insert(post);
        return post.getId();
    }

    /**
     * 修改岗位
     *
     * @param updateReqVO 修改岗位请求
     */
    @Override
    public void updatePost(SystemPostSaveReqVO updateReqVO) {
        // 校验正确性
        validatePostForCreateOrUpdate(updateReqVO.getId(), updateReqVO.getName(), updateReqVO.getCode());
        // 更新岗位
        SystemPostDO updateObj = BeanUtils.toBean(updateReqVO, SystemPostDO.class);
        postMapper.updateById(updateObj);
    }

    /**
     * 删除岗位
     *
     * @param id 岗位 Id
     */
    @Override
    public void deletePost(Long id) {
        // 校验是否存在
        validatePostExists(id);
        // 删除岗位
        postMapper.deleteById(id);
    }

    /**
     * 批量删除岗位
     *
     * @param ids 岗位 Id 列表
     */
    @Override
    public void deletePostList(List<Long> ids) {
        postMapper.deleteByIds(ids);
    }

    /**
     * 获取岗位列表
     *
     * @param ids 岗位编号数组
     * @return 部门列表
     */
    @Override
    public List<SystemPostDO> getPostList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return Collections.emptyList();
        }
        return postMapper.selectByIds(ids);
    }

    /**
     * 获取符合条件的岗位列表
     *
     * @param ids      岗位编号数组。如果为空，不进行筛选
     * @param statuses 状态数组。如果为空，不进行筛选
     * @return 部门列表
     */
    @Override
    public List<SystemPostDO> getPostList(Collection<Long> ids, Collection<Integer> statuses) {
        return postMapper.selectList(ids, statuses);
    }

    /**
     * 获取岗位分页列表
     *
     * @param pageReqVO 获取岗位分页列表请求
     * @return 岗位分页列表
     */
    @Override
    public PageResult<SystemPostDO> getPostPage(SystemPostPageReqVO pageReqVO) {
        return postMapper.selectPage(pageReqVO);
    }

    /**
     * 获取岗位信息
     *
     * @param id 岗位 Id
     * @return 岗位信息
     */
    @Override
    public SystemPostDO getPost(Long id) {
        return postMapper.selectById(id);
    }

    /**
     * 校验岗位们是否有效。如下情况，视为无效：
     * 1. 岗位编号不存在
     * 2. 岗位被禁用
     *
     * @param ids 岗位编号数组
     */
    @Override
    public void validatePostList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return;
        }
        // 获取岗位信息
        List<SystemPostDO> posts = postMapper.selectByIds(ids);
        Map<Long, SystemPostDO> postMap = convertMap(posts, SystemPostDO::getId);
        // 校验
        ids.forEach(id -> {
            SystemPostDO post = postMap.get(id);
            if (post == null) {
                throw exception(POST_NOT_FOUND);
            }
            if (!CommonStatusEnum.ENABLE.getStatus().equals(post.getStatus())) {
                throw exception(POST_NOT_ENABLE, post.getName());
            }
        });
    }

    /**
     * 校验正确性
     *
     * @param id   岗位 Id
     * @param name 岗位名称
     * @param code 岗位编码
     */
    private void validatePostForCreateOrUpdate(Long id, String name, String code) {
        // 校验岗位是否存在
        validatePostExists(id);
        // 校验岗位名称是否唯一
        validatePostNameUnique(id, name);
        // 校验岗位编码是否唯一
        validatePostCodeUnique(id, code);
    }

    /**
     * 校验岗位是否存在
     *
     * @param id 岗位 Id
     */
    private void validatePostExists(Long id) {
        if (id == null) {
            return;
        }
        if (postMapper.selectById(id) == null) {
            throw exception(POST_NOT_FOUND);
        }
    }

    /**
     * 校验岗位名称是否唯一
     *
     * @param id   岗位 Id
     * @param name 岗位名称
     */
    private void validatePostNameUnique(Long id, String name) {
        SystemPostDO post = postMapper.selectByName(name);
        if (post == null) {
            return;
        }
        // 如果 id 为空，说明不用比较是否为相同 id 的岗位
        if (id == null) {
            throw exception(POST_NAME_DUPLICATE);
        }
        if (!post.getId().equals(id)) {
            throw exception(POST_NAME_DUPLICATE);
        }
    }

    /**
     * 校验岗位编码是否唯一
     *
     * @param id   岗位 Id
     * @param code 岗位编码
     */
    private void validatePostCodeUnique(Long id, String code) {
        SystemPostDO post = postMapper.selectByCode(code);
        if (post == null) {
            return;
        }
        // 如果 id 为空，说明不用比较是否为相同 id 的岗位
        if (id == null) {
            throw exception(POST_CODE_DUPLICATE);
        }
        if (!post.getId().equals(id)) {
            throw exception(POST_CODE_DUPLICATE);
        }
    }
}
