package com.frank.cloud.module.member.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.ListUtil;
import cn.hutool.core.util.StrUtil;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.member.entity.MemberTagDO;
import com.frank.cloud.module.member.entity.convert.MemberTagConvert;
import com.frank.cloud.module.member.entity.vo.MemberTagCreateReqVO;
import com.frank.cloud.module.member.entity.vo.MemberTagPageReqVO;
import com.frank.cloud.module.member.entity.vo.MemberTagUpdateReqVO;
import com.frank.cloud.module.member.mapper.MemberTagMapper;
import com.frank.cloud.module.member.service.MemberTagService;
import com.frank.cloud.module.member.service.MemberUserService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collection;
import java.util.List;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.TAG_HAS_USER;
import static com.frank.cloud.module.constants.ErrorCodeConstants.TAG_NAME_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.TAG_NOT_EXISTS;

@Service
public class MemberTagServiceImpl implements MemberTagService {

    @Resource
    private MemberTagMapper memberTagMapper;

    @Resource
    private MemberUserService memberUserService;

    /**
     * 创建会员标签
     *
     * @param createReqVO 创建会员标签请求
     * @return 会员标签 Id
     */
    @Override
    public Long createTag(MemberTagCreateReqVO createReqVO) {
        // 校验会员标签名称是否唯一
        validateTagNameUnique(null, createReqVO.getName());
        // 插入
        MemberTagDO tag = MemberTagConvert.INSTANCE.convert(createReqVO);
        memberTagMapper.insert(tag);
        // 返回
        return tag.getId();
    }

    /**
     * 更新会员标签
     *
     * @param updateReqVO 更新会员标签请求
     */
    @Override
    public void updateTag(MemberTagUpdateReqVO updateReqVO) {
        // 校验会员标签是否存在
        validateTagExists(updateReqVO.getId());
        // 校验会员标签名称是否唯一
        validateTagNameUnique(updateReqVO.getId(), updateReqVO.getName());
        // 更新
        MemberTagDO updateObj = MemberTagConvert.INSTANCE.convert(updateReqVO);
        memberTagMapper.updateById(updateObj);
    }

    /**
     * 删除会员标签
     *
     * @param id 会员标签 Id
     */
    @Override
    public void deleteTag(Long id) {
        // 校验会员标签是否存在
        validateTagExists(id);
        // 校验会员标签下是否有用户
        validateTagHasUser(id);
        // 删除
        memberTagMapper.deleteById(id);
    }

    /**
     * 获取会员标签
     *
     * @param id 会员标签 Id
     * @return 会员标签
     */
    @Override
    public MemberTagDO getTag(Long id) {
        return memberTagMapper.selectById(id);
    }

    /**
     * 获取会员标签精简信息列表
     *
     * @return 会员标签精简信息列表
     */
    @Override
    public List<MemberTagDO> getTagList() {
        return memberTagMapper.selectList();
    }

    /**
     * 获取会员标签列表
     *
     * @param ids 会员标签 Ids
     * @return 会员标签列表
     */
    @Override
    public List<MemberTagDO> getTagList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return ListUtil.empty();
        }
        return memberTagMapper.selectByIds(ids);
    }

    /**
     * 获取会员标签分页列表
     *
     * @param pageVO 会员标签分页请求
     * @return 会员标签分页列表
     */
    @Override
    public PageResult<MemberTagDO> getTagPage(MemberTagPageReqVO pageVO) {
        return memberTagMapper.selectPage(pageVO);
    }

    /**
     * 校验会员标签名称是否唯一
     *
     * @param id   会员标签 Id
     * @param name 会员标签名称
     */
    private void validateTagNameUnique(Long id, String name) {
        if (StrUtil.isBlank(name)) {
            return;
        }
        MemberTagDO tag = memberTagMapper.selectByName(name);
        if (tag == null) {
            return;
        }

        // 如果 id 为空，说明不用比较是否为相同 id 的标签
        if (id == null) {
            throw exception(TAG_NAME_EXISTS);
        }
        if (!tag.getId().equals(id)) {
            throw exception(TAG_NAME_EXISTS);
        }
    }

    /**
     * 校验会员标签是否存在
     *
     * @param id 会员标签 Id
     */
    private void validateTagExists(Long id) {
        if (memberTagMapper.selectById(id) == null) {
            throw exception(TAG_NOT_EXISTS);
        }
    }

    /**
     * 校验会员标签下是否有用户
     *
     * @param id 会员标签 Id
     */
    void validateTagHasUser(Long id) {
        Long count = memberUserService.getUserCountByTagId(id);
        if (count > 0) {
            throw exception(TAG_HAS_USER);
        }
    }
}
