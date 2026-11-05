package com.frank.cloud.module.hrm.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjUtil;
import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.hrm.entity.HrmRecruitChannelDO;
import com.frank.cloud.module.hrm.entity.vo.HrmRecruitChannelDeleteReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmRecruitChannelPageReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmRecruitChannelSaveReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmRecruitChannelStatusReqVO;
import com.frank.cloud.module.hrm.mapper.HrmRecruitChannelMapper;
import com.frank.cloud.module.hrm.service.HrmEmployeeService;
import com.frank.cloud.module.hrm.service.HrmRecruitCandidateService;
import com.frank.cloud.module.hrm.service.HrmRecruitChannelService;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.service.impl.DiffParseFunction;
import com.mzt.logapi.starter.annotation.LogRecord;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.RECRUIT_CHANNEL_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.RECRUIT_CHANNEL_SYSTEM_DELETE_FORBIDDEN;
import static com.frank.cloud.module.constants.ErrorCodeConstants.RECRUIT_CHANNEL_SYSTEM_NAME_UPDATE_FORBIDDEN;
import static com.frank.cloud.module.constants.ErrorCodeConstants.RECRUIT_CHANNEL_TRANSFER_DISABLED;
import static com.frank.cloud.module.constants.ErrorCodeConstants.RECRUIT_CHANNEL_TRANSFER_SELF;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_RECRUIT_CHANNEL_CREATE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_RECRUIT_CHANNEL_CREATE_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_RECRUIT_CHANNEL_DELETE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_RECRUIT_CHANNEL_DELETE_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_RECRUIT_CHANNEL_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_RECRUIT_CHANNEL_UPDATE_STATUS_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_RECRUIT_CHANNEL_UPDATE_STATUS_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_RECRUIT_CHANNEL_UPDATE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_RECRUIT_CHANNEL_UPDATE_SUCCESS;

@Service
@Validated
public class HrmRecruitChannelServiceImpl implements HrmRecruitChannelService {

    @Resource
    private HrmRecruitChannelMapper recruitChannelMapper;

    @Resource
    private HrmEmployeeService employeeService;

    @Resource
    @Lazy
    private HrmRecruitCandidateService recruitCandidateService;

    /**
     * 创建招聘渠道
     *
     * @param createReqVO 创建招聘渠道请求
     * @return 招聘渠道 Id
     */
    @Override
    @LogRecord(type = HRM_RECRUIT_CHANNEL_TYPE, subType = HRM_RECRUIT_CHANNEL_CREATE_SUB_TYPE, bizNo = "{{#recruitChannelId}}", success = HRM_RECRUIT_CHANNEL_CREATE_SUCCESS)
    public Long createRecruitChannel(HrmRecruitChannelSaveReqVO createReqVO) {
        // 1. 插入招聘渠道
        HrmRecruitChannelDO recruitChannel = BeanUtils.toBean(createReqVO, HrmRecruitChannelDO.class).setSystemFlag(Boolean.FALSE).setStatus(CommonStatusEnum.ENABLE.getStatus());
        recruitChannelMapper.insert(recruitChannel);

        // 2. 记录操作日志上下文
        LogRecordContext.putVariable("recruitChannelId", recruitChannel.getId());
        return recruitChannel.getId();
    }

    /**
     * 更新招聘渠道
     *
     * @param updateReqVO 更新招聘渠道请求
     */
    @Override
    @LogRecord(type = HRM_RECRUIT_CHANNEL_TYPE, subType = HRM_RECRUIT_CHANNEL_UPDATE_SUB_TYPE, bizNo = "{{#updateReqVO.id}}", success = HRM_RECRUIT_CHANNEL_UPDATE_SUCCESS)
    public void updateRecruitChannel(HrmRecruitChannelSaveReqVO updateReqVO) {
        // 1. 校验招聘渠道是否存在。系统内置渠道只允许调整排序和备注
        HrmRecruitChannelDO recruitChannel = validateRecruitChannelExists(updateReqVO.getId());
        if (Boolean.TRUE.equals(recruitChannel.getSystemFlag()) && ObjUtil.notEqual(recruitChannel.getName(), updateReqVO.getName())) {
            throw exception(RECRUIT_CHANNEL_SYSTEM_NAME_UPDATE_FORBIDDEN);
        }

        // 2. 更新招聘渠道
        recruitChannelMapper.updateById(BeanUtils.toBean(updateReqVO, HrmRecruitChannelDO.class));

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable(DiffParseFunction.OLD_OBJECT, BeanUtils.toBean(recruitChannel, HrmRecruitChannelSaveReqVO.class));
    }

    /**
     * 更新招聘渠道状态
     *
     * @param statusReqVO 更新招聘渠道状态请求
     */
    @Override
    @LogRecord(type = HRM_RECRUIT_CHANNEL_TYPE, subType = HRM_RECRUIT_CHANNEL_UPDATE_STATUS_SUB_TYPE, bizNo = "{{#statusReqVO.id}}", success = HRM_RECRUIT_CHANNEL_UPDATE_STATUS_SUCCESS)
    public void updateRecruitChannelStatus(HrmRecruitChannelStatusReqVO statusReqVO) {
        // 1. 校验招聘渠道是否存在
        HrmRecruitChannelDO recruitChannel = validateRecruitChannelExists(statusReqVO.getId());

        // 2. 更新招聘渠道状态
        recruitChannelMapper.updateById(new HrmRecruitChannelDO().setId(statusReqVO.getId()).setStatus(statusReqVO.getStatus()));

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("recruitChannel", recruitChannel);
    }

    /**
     * 删除招聘渠道，并迁移关联的员工和候选人
     *
     * @param deleteReqVO 删除招聘渠道请求
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = HRM_RECRUIT_CHANNEL_TYPE, subType = HRM_RECRUIT_CHANNEL_DELETE_SUB_TYPE, bizNo = "{{#deleteReqVO.id}}", success = HRM_RECRUIT_CHANNEL_DELETE_SUCCESS)
    public void deleteRecruitChannel(HrmRecruitChannelDeleteReqVO deleteReqVO) {
        // 1.1 校验待删除招聘渠道
        HrmRecruitChannelDO recruitChannel = validateRecruitChannelExists(deleteReqVO.getId());
        if (Boolean.TRUE.equals(recruitChannel.getSystemFlag())) {
            throw exception(RECRUIT_CHANNEL_SYSTEM_DELETE_FORBIDDEN);
        }
        if (ObjUtil.equals(deleteReqVO.getId(), deleteReqVO.getTransferChannelId())) {
            throw exception(RECRUIT_CHANNEL_TRANSFER_SELF);
        }
        // 1.2 校验承接招聘渠道
        HrmRecruitChannelDO transferRecruitChannel = validateRecruitChannelExists(deleteReqVO.getTransferChannelId());
        if (!CommonStatusEnum.isEnable(transferRecruitChannel.getStatus())) {
            throw exception(RECRUIT_CHANNEL_TRANSFER_DISABLED);
        }

        // 2. 迁移员工、候选人的招聘渠道后，删除原渠道
        employeeService.updateEmployeeChannelByChannelId(recruitChannel.getId(), transferRecruitChannel.getId());
        recruitCandidateService.updateRecruitCandidateChannelByChannelId(recruitChannel.getId(), transferRecruitChannel.getId());
        recruitChannelMapper.deleteById(recruitChannel.getId());

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("recruitChannel", recruitChannel);
        LogRecordContext.putVariable("transferRecruitChannel", transferRecruitChannel);
    }

    /**
     * 获取招聘渠道
     *
     * @param id 招聘渠道 Id
     * @return 招聘渠道详情
     */
    @Override
    public HrmRecruitChannelDO getRecruitChannel(Long id) {
        return recruitChannelMapper.selectById(id);
    }

    /**
     * 获取招聘渠道分页列表
     *
     * @param pageReqVO 招聘渠道分页请求
     * @return 招聘渠道分页列表
     */
    @Override
    public PageResult<HrmRecruitChannelDO> getRecruitChannelPage(HrmRecruitChannelPageReqVO pageReqVO) {
        return recruitChannelMapper.selectPage(pageReqVO);
    }

    /**
     * 校验招聘渠道是否存在
     *
     * @param id 招聘渠道 Id
     * @return 招聘渠道
     */
    @Override
    public HrmRecruitChannelDO validateRecruitChannelExists(Long id) {
        HrmRecruitChannelDO recruitChannel = recruitChannelMapper.selectById(id);
        if (recruitChannel == null) {
            throw exception(RECRUIT_CHANNEL_NOT_EXISTS);
        }
        return recruitChannel;
    }

    /**
     * 获取招聘渠道列表
     *
     * @param ids 招聘渠道 Ids
     * @return 招聘渠道列表
     */
    @Override
    public List<HrmRecruitChannelDO> getRecruitChannelList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return Collections.emptyList();
        }
        return recruitChannelMapper.selectByIds(ids);
    }

    /**
     * 获取招聘渠道精简列表
     *
     * @return 招聘渠道精简列表
     */
    @Override
    public List<HrmRecruitChannelDO> getRecruitChannelSimpleList() {
        return recruitChannelMapper.selectListByStatus(CommonStatusEnum.ENABLE.getStatus());
    }
}
