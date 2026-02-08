package com.frank.cloud.module.member.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.alibaba.cloud.commons.lang.StringUtils;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.member.entity.MemberSignInRecordDO;
import com.frank.cloud.module.member.entity.MemberUserDO;
import com.frank.cloud.module.member.entity.vo.MemberSignInRecordPageReqVO;
import com.frank.cloud.module.member.mapper.MemberSignInRecordMapper;
import com.frank.cloud.module.member.service.MemberLevelService;
import com.frank.cloud.module.member.service.MemberPointRecordService;
import com.frank.cloud.module.member.service.MemberSignInConfigService;
import com.frank.cloud.module.member.service.MemberSignInRecordService;
import com.frank.cloud.module.member.service.MemberUserService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.Set;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSet;

@Service
public class MemberSignInRecordServiceImpl implements MemberSignInRecordService {

    @Resource
    private MemberSignInRecordMapper signInRecordMapper;

    @Resource
    private MemberSignInConfigService signInConfigService;

    @Resource
    private MemberPointRecordService pointRecordService;

    @Resource
    private MemberLevelService memberLevelService;

    @Resource
    private MemberUserService memberUserService;

    /**
     * 获取签到记录分页列表
     *
     * @param pageReqVO 签到记录分页请求
     * @return 签到记录分页列表
     */
    @Override
    public PageResult<MemberSignInRecordDO> getSignInRecordPage(MemberSignInRecordPageReqVO pageReqVO) {
        // 根据用户昵称查询出用户 Ids
        Set<Long> userIds = null;
        if (StringUtils.isNotBlank(pageReqVO.getNickname())) {
            List<MemberUserDO> users = memberUserService.getUserListByNickname(pageReqVO.getNickname());
            // 如果查询用户结果为空直接返回无需继续查询
            if (CollUtil.isEmpty(users)) {
                return PageResult.empty();
            }
            userIds = convertSet(users, MemberUserDO::getId);
        }
        // 分页查询
        return signInRecordMapper.selectPage(pageReqVO, userIds);
    }
}
