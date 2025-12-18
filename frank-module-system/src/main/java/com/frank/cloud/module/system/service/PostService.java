package com.frank.cloud.module.system.service;

import com.frank.cloud.module.system.entity.PostDO;

import java.util.Collection;

public interface PostService {

    /**
     * 获取岗位信息
     *
     * @param id 岗位 Id
     * @return 岗位信息
     */
    PostDO getPost(Long id);

    /**
     * 校验岗位是否有效。如下情况，视为无效：
     * 1. 岗位编号不存在
     * 2. 岗位被禁用
     *
     * @param ids 岗位编号数组
     */
    void validatePostList(Collection<Long> ids);
}
