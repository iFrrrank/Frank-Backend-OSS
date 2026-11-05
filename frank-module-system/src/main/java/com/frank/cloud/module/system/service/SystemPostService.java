package com.frank.cloud.module.system.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.system.entity.SystemPostDO;
import com.frank.cloud.module.system.entity.vo.SystemPostPageReqVO;
import com.frank.cloud.module.system.entity.vo.SystemPostSaveReqVO;
import org.springframework.lang.Nullable;

import java.util.Collection;
import java.util.List;

public interface SystemPostService {

    /**
     * 创建岗位
     *
     * @param createReqVO 创建岗位请求
     * @return 岗位 Id
     */
    Long createPost(SystemPostSaveReqVO createReqVO);

    /**
     * 修改岗位
     *
     * @param updateReqVO 修改岗位请求
     */
    void updatePost(SystemPostSaveReqVO updateReqVO);

    /**
     * 删除岗位
     *
     * @param id 岗位 Id
     */
    void deletePost(Long id);

    /**
     * 批量删除岗位
     *
     * @param ids 岗位 Id 列表
     */
    void deletePostList(List<Long> ids);

    /**
     * 获取岗位列表
     *
     * @param ids 岗位编号数组
     * @return 部门列表
     */
    List<SystemPostDO> getPostList(@Nullable Collection<Long> ids);

    /**
     * 获取符合条件的岗位列表
     *
     * @param ids      岗位编号数组。如果为空，不进行筛选
     * @param statuses 状态数组。如果为空，不进行筛选
     * @return 部门列表
     */
    List<SystemPostDO> getPostList(@Nullable Collection<Long> ids, @Nullable Collection<Integer> statuses);

    /**
     * 获取岗位分页列表
     *
     * @param pageReqVO 获取岗位分页列表请求
     * @return 岗位分页列表
     */
    PageResult<SystemPostDO> getPostPage(SystemPostPageReqVO pageReqVO);

    /**
     * 获取岗位信息
     *
     * @param id 岗位 Id
     * @return 岗位信息
     */
    SystemPostDO getPost(Long id);

    /**
     * 校验岗位是否有效。如下情况，视为无效：
     * 1. 岗位编号不存在
     * 2. 岗位被禁用
     *
     * @param ids 岗位编号数组
     */
    void validatePostList(Collection<Long> ids);
}
