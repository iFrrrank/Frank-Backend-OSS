package com.frank.cloud.module.member.service.impl;

import com.frank.cloud.module.member.entity.MemberSignInConfigDO;
import com.frank.cloud.module.member.entity.convert.MemberSignInConfigConvert;
import com.frank.cloud.module.member.entity.vo.MemberSignInConfigCreateReqVO;
import com.frank.cloud.module.member.entity.vo.MemberSignInConfigUpdateReqVO;
import com.frank.cloud.module.member.mapper.MemberSignInConfigMapper;
import com.frank.cloud.module.member.service.MemberSignInConfigService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Comparator;
import java.util.List;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SIGN_IN_CONFIG_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SIGN_IN_CONFIG_NOT_EXISTS;

@Service
public class MemberSignInConfigServiceImpl implements MemberSignInConfigService {

    @Resource
    private MemberSignInConfigMapper memberSignInConfigMapper;

    /**
     * 创建签到规则
     *
     * @param createReqVO 创建签到规则请求
     * @return 签到规则 Id
     */
    @Override
    public Long createSignInConfig(MemberSignInConfigCreateReqVO createReqVO) {
        // 判断是否重复插入签到天数
        validateSignInConfigDayDuplicate(createReqVO.getDay(), null);
        // 插入
        MemberSignInConfigDO signInConfig = MemberSignInConfigConvert.INSTANCE.convert(createReqVO);
        memberSignInConfigMapper.insert(signInConfig);
        // 返回
        return signInConfig.getId();
    }

    /**
     * 更新签到规则
     *
     * @param updateReqVO 更新签到规则请求
     */
    @Override
    public void updateSignInConfig(MemberSignInConfigUpdateReqVO updateReqVO) {
        // 校验签到规则是否存在
        validateSignInConfigExists(updateReqVO.getId());
        // 判断是否重复插入签到天数
        validateSignInConfigDayDuplicate(updateReqVO.getDay(), updateReqVO.getId());

        // 判断更新
        MemberSignInConfigDO updateObj = MemberSignInConfigConvert.INSTANCE.convert(updateReqVO);
        memberSignInConfigMapper.updateById(updateObj);
    }

    /**
     * 删除签到规则
     *
     * @param id 签到规则 Id
     */
    @Override
    public void deleteSignInConfig(Long id) {
        // 校验签到规则是否存在
        validateSignInConfigExists(id);
        // 删除
        memberSignInConfigMapper.deleteById(id);
    }

    /**
     * 获取签到规则
     *
     * @param id 签到规则 Id
     * @return 签到规则
     */
    @Override
    public MemberSignInConfigDO getSignInConfig(Long id) {
        return memberSignInConfigMapper.selectById(id);
    }

    /**
     * 获取签到规则列表
     *
     * @return 签到规则列表
     */
    @Override
    public List<MemberSignInConfigDO> getSignInConfigList() {
        List<MemberSignInConfigDO> list = memberSignInConfigMapper.selectList();
        list.sort(Comparator.comparing(MemberSignInConfigDO::getDay));
        return list;
    }

    /**
     * 判断是否重复插入签到天数（校验 day 是否重复）
     *
     * @param day 签到天数
     * @param id  签到规则 Id
     */
    private void validateSignInConfigDayDuplicate(Integer day, Long id) {
        MemberSignInConfigDO config = memberSignInConfigMapper.selectByDay(day);
        // 1. 新增时，config 非空，则说明重复
        if (id == null && config != null) {
            throw exception(SIGN_IN_CONFIG_EXISTS);
        }
        // 2. 更新时，如果 config 非空，且 id 不相等，则说明重复
        if (id != null && config != null && !config.getId().equals(id)) {
            throw exception(SIGN_IN_CONFIG_EXISTS);
        }
    }

    /**
     * 校验签到规则是否存在
     *
     * @param id 签到规则 Id
     */
    private void validateSignInConfigExists(Long id) {
        if (memberSignInConfigMapper.selectById(id) == null) {
            throw exception(SIGN_IN_CONFIG_NOT_EXISTS);
        }
    }
}
