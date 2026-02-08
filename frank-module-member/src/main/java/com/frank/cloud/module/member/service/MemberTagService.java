package com.frank.cloud.module.member.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.member.entity.MemberTagDO;
import com.frank.cloud.module.member.entity.vo.MemberTagCreateReqVO;
import com.frank.cloud.module.member.entity.vo.MemberTagPageReqVO;
import com.frank.cloud.module.member.entity.vo.MemberTagUpdateReqVO;

import javax.validation.Valid;
import java.util.Collection;
import java.util.List;

public interface MemberTagService {

    /**
     * 创建会员标签
     *
     * @param createReqVO 创建会员标签请求
     * @return 会员标签 Id
     */
    Long createTag(@Valid MemberTagCreateReqVO createReqVO);

    /**
     * 更新会员标签
     *
     * @param updateReqVO 更新会员标签请求
     */
    void updateTag(@Valid MemberTagUpdateReqVO updateReqVO);

    /**
     * 删除会员标签
     *
     * @param id 会员标签 Id
     */
    void deleteTag(Long id);

    /**
     * 获取会员标签
     *
     * @param id 会员标签 Id
     * @return 会员标签
     */
    MemberTagDO getTag(Long id);

    /**
     * 获取会员标签精简信息列表
     *
     * @return 会员标签精简信息列表
     */
    List<MemberTagDO> getTagList();

    /**
     * 获取会员标签列表
     *
     * @param ids 会员标签 Ids
     * @return 会员标签列表
     */
    List<MemberTagDO> getTagList(Collection<Long> ids);

    /**
     * 获取会员标签分页列表
     *
     * @param pageVO 会员标签分页请求
     * @return 会员标签分页列表
     */
    PageResult<MemberTagDO> getTagPage(@Valid MemberTagPageReqVO pageVO);
}
