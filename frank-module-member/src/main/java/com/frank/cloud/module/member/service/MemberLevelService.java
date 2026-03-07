package com.frank.cloud.module.member.service;

import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.module.enums.MemberExperienceBizTypeEnum;
import com.frank.cloud.module.member.entity.MemberLevelDO;
import com.frank.cloud.module.member.entity.vo.MemberLevelCreateReqVO;
import com.frank.cloud.module.member.entity.vo.MemberLevelListReqVO;
import com.frank.cloud.module.member.entity.vo.MemberLevelUpdateReqVO;
import com.frank.cloud.module.member.entity.vo.MemberUserUpdateLevelReqVO;

import javax.validation.Valid;
import java.util.Collection;
import java.util.List;

public interface MemberLevelService {

    /**
     * 创建会员等级
     *
     * @param createReqVO 创建会员等级请求
     * @return 会员等级 Id
     */
    Long createLevel(@Valid MemberLevelCreateReqVO createReqVO);

    /**
     * 更新会员等级
     *
     * @param updateReqVO 更新会员等级请求
     */
    void updateLevel(@Valid MemberLevelUpdateReqVO updateReqVO);

    /**
     * 更新会员用户等级
     *
     * @param updateReqVO 更新会员用户等级请求
     */
    void updateUserLevel(@Valid MemberUserUpdateLevelReqVO updateReqVO);

    /**
     * 删除会员等级
     *
     * @param id 会员等级 Id
     */
    void deleteLevel(Long id);

    /**
     * 获取会员等级
     *
     * @param id 会员等级 Id
     * @return 会员等级
     */
    MemberLevelDO getLevel(Long id);

    /**
     * 获取开启状态的会员等级列表
     *
     * @return 会员等级列表
     */
    default List<MemberLevelDO> getEnableLevelList() {
        return getLevelListByStatus(CommonStatusEnum.ENABLE.getStatus());
    }

    /**
     * 获取指定状态的会员等级列表
     *
     * @param status 会员等级状态
     * @return 会员等级列表
     */
    List<MemberLevelDO> getLevelListByStatus(Integer status);

    /**
     * 获取会员等级列表
     *
     * @param listReqVO 获取会员等级列表请求
     * @return 会员等级列表
     */
    List<MemberLevelDO> getLevelList(@Valid MemberLevelListReqVO listReqVO);

    /**
     * 获取会员等级列表
     *
     * @param ids 会员等级 Ids
     * @return 会员等级列表
     */
    List<MemberLevelDO> getLevelList(Collection<Long> ids);

    /**
     * 增加会员经验
     *
     * @param userId     会员 Id
     * @param experience 经验数值
     * @param bizType    业务类型
     * @param bizId      业务 Id
     */
    void addExperience(Long userId, Integer experience, MemberExperienceBizTypeEnum bizType, String bizId);
}
