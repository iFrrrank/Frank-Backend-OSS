package com.frank.cloud.module.member.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.ObjectUtil;
import com.frank.cloud.module.enums.MemberExperienceBizTypeEnum;
import com.frank.cloud.module.member.entity.MemberLevelDO;
import com.frank.cloud.module.member.entity.MemberLevelRecordDO;
import com.frank.cloud.module.member.entity.MemberUserDO;
import com.frank.cloud.module.member.entity.convert.MemberLevelConvert;
import com.frank.cloud.module.member.entity.convert.MemberLevelRecordConvert;
import com.frank.cloud.module.member.entity.vo.MemberLevelCreateReqVO;
import com.frank.cloud.module.member.entity.vo.MemberLevelListReqVO;
import com.frank.cloud.module.member.entity.vo.MemberLevelUpdateReqVO;
import com.frank.cloud.module.member.entity.vo.MemberUserUpdateLevelReqVO;
import com.frank.cloud.module.member.mapper.MemberLevelMapper;
import com.frank.cloud.module.member.service.MemberExperienceRecordService;
import com.frank.cloud.module.member.service.MemberLevelRecordService;
import com.frank.cloud.module.member.service.MemberLevelService;
import com.frank.cloud.module.member.service.MemberUserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.LEVEL_EXPERIENCE_MAX;
import static com.frank.cloud.module.constants.ErrorCodeConstants.LEVEL_EXPERIENCE_MIN;
import static com.frank.cloud.module.constants.ErrorCodeConstants.LEVEL_HAS_USER;
import static com.frank.cloud.module.constants.ErrorCodeConstants.LEVEL_NAME_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.LEVEL_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.LEVEL_VALUE_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.USER_NOT_EXISTS;

@Slf4j
@Service
@Validated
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
     * 更新会员用户等级
     *
     * @param updateReqVO 更新会员用户等级请求
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateUserLevel(MemberUserUpdateLevelReqVO updateReqVO) {
        MemberUserDO user = memberUserService.getUser(updateReqVO.getId());
        if (user == null) {
            throw exception(USER_NOT_EXISTS);
        }
        // 等级未发生变化
        if (ObjUtil.equal(user.getLevelId(), updateReqVO.getLevelId())) {
            return;
        }

        // 1. 记录等级变动
        MemberLevelRecordDO levelRecord = new MemberLevelRecordDO().setUserId(user.getId()).setRemark(updateReqVO.getReason());
        MemberLevelDO memberLevel = null;
        if (updateReqVO.getLevelId() == null) {
            // 取消用户等级时，需要扣减经验
            levelRecord.setExperience(-user.getExperience());
            levelRecord.setUserExperience(0);
            levelRecord.setDescription("管理员取消了等级");
        } else {
            // 复制等级配置
            memberLevel = validateLevelExists(updateReqVO.getLevelId());
            MemberLevelRecordConvert.INSTANCE.copyTo(memberLevel, levelRecord);
            // 变动经验值 = 等级的升级经验 - 会员当前的经验；正数为增加经验，负数为扣减经验
            levelRecord.setExperience(memberLevel.getExperience() - user.getExperience());
            // 会员当前的经验 = 等级的升级经验
            levelRecord.setUserExperience(memberLevel.getExperience());
            levelRecord.setDescription("管理员调整为：" + memberLevel.getName());
        }
        memberLevelRecordService.createLevelRecord(levelRecord);

        // 2. 记录会员经验变动
        memberExperienceRecordService.createExperienceRecord(user.getId(), levelRecord.getExperience(), levelRecord.getUserExperience(),
                MemberExperienceBizTypeEnum.ADMIN, String.valueOf(MemberExperienceBizTypeEnum.ADMIN.getType()));

        // 3. 更新会员表上的等级编号、经验值
        memberUserService.updateUserLevel(user.getId(), updateReqVO.getLevelId(), levelRecord.getUserExperience());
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
     * 获取会员等级列表
     *
     * @param ids 会员等级 Ids
     * @return 会员等级列表
     */
    @Override
    public List<MemberLevelDO> getLevelList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return Collections.emptyList();
        }
        return memberLevelMapper.selectByIds(ids);
    }

    /**
     * 增加会员经验
     *
     * @param userId     会员 Id
     * @param experience 经验数值
     * @param bizType    业务类型
     * @param bizId      业务 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void addExperience(Long userId, Integer experience, MemberExperienceBizTypeEnum bizType, String bizId) {
        if (experience == 0) {
            return;
        }
        if (!bizType.isAdd() && experience > 0) {
            experience = -experience;
        }

        // 1. 创建经验记录
        MemberUserDO user = memberUserService.getUser(userId);
        Integer userExperience = ObjUtil.defaultIfNull(user.getExperience(), 0);
        // 防止扣出负数
        userExperience = NumberUtil.max(userExperience + experience, 0);
        MemberLevelRecordDO levelRecord = new MemberLevelRecordDO().setUserId(user.getId()).setExperience(experience).setUserExperience(userExperience).setLevelId(user.getLevelId());
        memberExperienceRecordService.createExperienceRecord(userId, experience, userExperience, bizType, bizId);

        // 2.1 保存等级变更记录
        MemberLevelDO newLevel = calculateNewLevel(user, userExperience);
        if (newLevel != null) {
            MemberLevelRecordConvert.INSTANCE.copyTo(newLevel, levelRecord);
            memberLevelRecordService.createLevelRecord(levelRecord);

            // 2.2 TODO：给会员发送等级变动消息
        }

        // 3. 更新会员表上的等级编号、经验值
        memberUserService.updateUserLevel(user.getId(), levelRecord.getLevelId(), userExperience);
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
    MemberLevelDO validateLevelExists(Long id) {
        MemberLevelDO levelDO = memberLevelMapper.selectById(id);
        if (levelDO == null) {
            throw exception(LEVEL_NOT_EXISTS);
        }
        return levelDO;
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

    /**
     * 计算会员等级
     *
     * @param user           会员用户
     * @param userExperience 会员用户当前的经验值
     * @return 会员新的等级（null 表示无变化）
     */
    private MemberLevelDO calculateNewLevel(MemberUserDO user, int userExperience) {
        List<MemberLevelDO> list = getEnableLevelList();
        if (CollUtil.isEmpty(list)) {
            log.warn("计算会员等级失败：会员等级配置不存在");
            return null;
        }

        MemberLevelDO matchLevel = list.stream()
                .filter(level -> userExperience >= level.getExperience())
                .max(Comparator.nullsFirst(Comparator.comparing(MemberLevelDO::getLevel)))
                .orElse(null);
        if (matchLevel == null) {
            log.warn("计算会员等级失败：未找到会员{}经验{}对应的等级配置", user.getId(), userExperience);
            return null;
        }

        // 等级没有变化
        if (ObjectUtil.equal(matchLevel.getId(), user.getLevelId())) {
            return null;
        }

        return matchLevel;
    }
}
