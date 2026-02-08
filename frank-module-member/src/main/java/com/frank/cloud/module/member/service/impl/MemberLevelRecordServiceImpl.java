package com.frank.cloud.module.member.service.impl;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.member.entity.MemberLevelRecordDO;
import com.frank.cloud.module.member.entity.vo.MemberLevelRecordPageReqVO;
import com.frank.cloud.module.member.mapper.MemberLevelRecordMapper;
import com.frank.cloud.module.member.service.MemberLevelRecordService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class MemberLevelRecordServiceImpl implements MemberLevelRecordService {

    @Resource
    private MemberLevelRecordMapper levelLogMapper;

    /**
     * 创建会员等级记录
     *
     * @param levelRecord 会员等级记录
     */
    @Override
    public void createLevelRecord(MemberLevelRecordDO levelRecord) {
        levelLogMapper.insert(levelRecord);
    }

    /**
     * 获取会员等级记录
     *
     * @param id 会员等级记录 Id
     * @return 会员等级记录
     */
    @Override
    public MemberLevelRecordDO getLevelRecord(Long id) {
        return levelLogMapper.selectById(id);
    }

    /**
     * 获取会员等级记录分页列表
     *
     * @param pageVO 会员等级记录分页请求
     * @return 会员等级记录分页列表
     */
    @Override
    public PageResult<MemberLevelRecordDO> getLevelRecordPage(MemberLevelRecordPageReqVO pageVO) {
        return levelLogMapper.selectPage(pageVO);
    }
}
