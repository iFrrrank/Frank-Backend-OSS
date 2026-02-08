package com.frank.cloud.module.member.service.impl;

import cn.hutool.core.util.ObjUtil;
import com.frank.cloud.module.member.entity.MemberLevelDO;
import com.frank.cloud.module.member.entity.convert.MemberLevelConvert;
import com.frank.cloud.module.member.entity.vo.MemberLevelCreateReqVO;
import com.frank.cloud.module.member.entity.vo.MemberLevelListReqVO;
import com.frank.cloud.module.member.entity.vo.MemberLevelUpdateReqVO;
import com.frank.cloud.module.member.mapper.MemberLevelMapper;
import com.frank.cloud.module.member.service.MemberExperienceRecordService;
import com.frank.cloud.module.member.service.MemberLevelRecordService;
import com.frank.cloud.module.member.service.MemberLevelService;
import com.frank.cloud.module.member.service.MemberUserService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.LEVEL_EXPERIENCE_MAX;
import static com.frank.cloud.module.constants.ErrorCodeConstants.LEVEL_EXPERIENCE_MIN;
import static com.frank.cloud.module.constants.ErrorCodeConstants.LEVEL_HAS_USER;
import static com.frank.cloud.module.constants.ErrorCodeConstants.LEVEL_NAME_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.LEVEL_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.LEVEL_VALUE_EXISTS;

@Service
public class MemberLevelServiceImpl implements MemberLevelService {

    @Resource
    private MemberLevelMapper memberLevelMapper;

    @Resource
    private MemberLevelRecordService memberLevelRecordService;

    @Resource
    private MemberExperienceRecordService memberExperienceRecordService;

    @Resource
    private MemberUserService memberUserService;

    /**
     * 创建会员等级
     *
     * @param createReqVO 创建会员等级请求
     * @return 会员等级 Id
     */
    @Override
    public Long createLevel(MemberLevelCreateReqVO createReqVO) {
        // 校验会员配置是否有效
        validateConfigValid(null, createReqVO.getName(), createReqVO.getLevel(), createReqVO.getExperience());
        // 插入
        MemberLevelDO level = MemberLevelConvert.INSTANCE.convert(createReqVO);
        memberLevelMapper.insert(level);
        // 返回
        return level.getId();
    }

    /**
     * 更新会员等级
     *
     * @param updateReqVO 更新会员等级请求
     */
    @Override
    public void updateLevel(MemberLevelUpdateReqVO updateReqVO) {
        // 校验会员等级是否存在
        validateLevelExists(updateReqVO.getId());
        // 校验会员配置是否有效
        validateConfigValid(updateReqVO.getId(), updateReqVO.getName(), updateReqVO.getLevel(), updateReqVO.getExperience());
        // 更新
        MemberLevelDO updateObj = MemberLevelConvert.INSTANCE.convert(updateReqVO);
        memberLevelMapper.updateById(updateObj);
    }

    /**
     * 删除会员等级
     *
     * @param id 会员等级 Id
     */
    @Override
    public void deleteLevel(Long id) {
        // 校验会员等级是否存在
        validateLevelExists(id);
        // 校验分组下是否有用户
        validateLevelHasUser(id);
        // 删除
        memberLevelMapper.deleteById(id);
    }

    /**
     * 获取会员等级
     *
     * @param id 会员等级 Id
     * @return 会员等级
     */
    @Override
    public MemberLevelDO getLevel(Long id) {
        return id != null && id > 0 ? memberLevelMapper.selectById(id) : null;
    }

    /**
     * 获取指定状态的会员等级列表
     *
     * @param status 会员等级状态
     * @return 会员等级列表
     */
    @Override
    public List<MemberLevelDO> getLevelListByStatus(Integer status) {
        return memberLevelMapper.selectListByStatus(status);
    }

    /**
     * 获取会员等级列表
     *
     * @param listReqVO 获取会员等级列表请求
     * @return 会员等级列表
     */
    @Override
    public List<MemberLevelDO> getLevelList(MemberLevelListReqVO listReqVO) {
        return memberLevelMapper.selectList(listReqVO);
    }

    /**
     * 校验会员配置是否有效
     *
     * @param id         会员配置 Id
     * @param name       会员名称
     * @param level      会员等级
     * @param experience 会员经验
     */
    void validateConfigValid(Long id, String name, Integer level, Integer experience) {
        List<MemberLevelDO> list = memberLevelMapper.selectList();
        // 校验会员名称是否唯一
        validateNameUnique(list, id, name);
        // 校验会员等级是否唯一
        validateLevelUnique(list, id, level);
        // 校验升级所需经验是否有效: 大于前一个等级，小于下一个级别
        validateExperienceOutRange(list, id, level, experience);
    }

    /**
     * 校验会员名称是否唯一
     *
     * @param list 会员等级列表
     * @param id   会员等级 Id
     * @param name 会员名称
     */
    void validateNameUnique(List<MemberLevelDO> list, Long id, String name) {
        for (MemberLevelDO levelDO : list) {
            if (ObjUtil.notEqual(levelDO.getName(), name)) {
                continue;
            }
            if (id == null || !id.equals(levelDO.getId())) {
                throw exception(LEVEL_NAME_EXISTS, levelDO.getName());
            }
        }
    }

    /**
     * 校验会员等级是否唯一
     *
     * @param list  会员等级列表
     * @param id    会员等级 Id
     * @param level 会员等级
     */
    void validateLevelUnique(List<MemberLevelDO> list, Long id, Integer level) {
        for (MemberLevelDO levelDO : list) {
            if (ObjUtil.notEqual(levelDO.getLevel(), level)) {
                continue;
            }

            if (id == null || !id.equals(levelDO.getId())) {
                throw exception(LEVEL_VALUE_EXISTS, levelDO.getLevel(), levelDO.getName());
            }
        }
    }

    /**
     * 校验升级所需经验是否有效：大于前一个等级，小于下一个级别
     *
     * @param list       会员等级列表
     * @param id         会员等级 Id
     * @param level      会员等级
     * @param experience 会员经验
     */
    void validateExperienceOutRange(List<MemberLevelDO> list, Long id, Integer level, Integer experience) {
        for (MemberLevelDO levelDO : list) {
            if (levelDO.getId().equals(id)) {
                continue;
            }

            if (levelDO.getLevel() < level) {
                // 经验大于前一个等级
                if (experience <= levelDO.getExperience()) {
                    throw exception(LEVEL_EXPERIENCE_MIN, levelDO.getName(), levelDO.getExperience());
                }
            } else if (levelDO.getLevel() > level) {
                // 小于下一个级别
                if (experience >= levelDO.getExperience()) {
                    throw exception(LEVEL_EXPERIENCE_MAX, levelDO.getName(), levelDO.getExperience());
                }
            }
        }
    }

    /**
     * 校验会员等级是否存在
     *
     * @param id 会员等级 Id
     */
    void validateLevelExists(Long id) {
        MemberLevelDO levelDO = memberLevelMapper.selectById(id);
        if (levelDO == null) {
            throw exception(LEVEL_NOT_EXISTS);
        }
    }

    /**
     * 校验分组下是否有用户
     *
     * @param id 会员等级 Id
     */
    void validateLevelHasUser(Long id) {
        Long count = memberUserService.getUserCountByLevelId(id);
        if (count > 0) {
            throw exception(LEVEL_HAS_USER);
        }
    }
}
