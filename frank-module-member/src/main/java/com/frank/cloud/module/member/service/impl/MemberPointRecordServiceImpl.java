package com.frank.cloud.module.member.service.impl;

import com.alibaba.cloud.commons.lang.StringUtils;
import com.alibaba.nacos.client.naming.utils.CollectionUtils;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.member.entity.MemberPointRecordDO;
import com.frank.cloud.module.member.entity.MemberUserDO;
import com.frank.cloud.module.member.entity.vo.MemberPointRecordPageReqVO;
import com.frank.cloud.module.member.mapper.MemberPointRecordMapper;
import com.frank.cloud.module.member.service.MemberPointRecordService;
import com.frank.cloud.module.member.service.MemberUserService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.Set;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSet;

@Service
public class MemberPointRecordServiceImpl implements MemberPointRecordService {

    @Resource
    private MemberPointRecordMapper memberPointRecordMapper;

    @Resource
    private MemberUserService memberUserService;

    /**
     * 获取用户积分记录分页列表
     *
     * @param pageVO 用户积分记录分页请求
     * @return 用户积分记录分页列表
     */
    @Override
    public PageResult<MemberPointRecordDO> getPointRecordPage(MemberPointRecordPageReqVO pageVO) {
        // 根据用户昵称查询出用户 ids
        Set<Long> userIds = null;
        if (StringUtils.isNotBlank(pageVO.getNickname())) {
            List<MemberUserDO> users = memberUserService.getUserListByNickname(pageVO.getNickname());
            // 如果查询用户结果为空直接返回无需继续查询
            if (CollectionUtils.isEmpty(users)) {
                return PageResult.empty();
            }
            userIds = convertSet(users, MemberUserDO::getId);
        }
        // 执行查询
        return memberPointRecordMapper.selectPage(pageVO, userIds);
    }
}
