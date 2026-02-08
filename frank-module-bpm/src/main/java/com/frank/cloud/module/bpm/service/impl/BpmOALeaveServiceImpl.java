package com.frank.cloud.module.bpm.service.impl;

import cn.hutool.core.date.LocalDateTimeUtil;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.api.BpmProcessInstanceApi;
import com.frank.cloud.module.api.dto.BpmProcessInstanceCreateReqDTO;
import com.frank.cloud.module.bpm.entity.BpmOALeaveDO;
import com.frank.cloud.module.bpm.entity.vo.BpmOALeaveCreateReqVO;
import com.frank.cloud.module.bpm.entity.vo.BpmOALeavePageReqVO;
import com.frank.cloud.module.bpm.mapper.BpmOALeaveMapper;
import com.frank.cloud.module.bpm.service.BpmOALeaveService;
import com.frank.cloud.module.enums.BpmTaskStatusEnum;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.Map;

@SuppressWarnings("checkstyle:AbbreviationAsWordInName")
@Service
public class BpmOALeaveServiceImpl implements BpmOALeaveService {

    /**
     * OA 请假对应的流程定义 KEY
     */
    public static final String PROCESS_KEY = "oa_leave";

    @Resource
    private BpmOALeaveMapper oaLeaveMapper;

    @Resource
    private BpmProcessInstanceApi processInstanceApi;

    /**
     * 创建请假申请
     *
     * @param userId      用户 Id
     * @param createReqVO 请假申请
     * @return 请假 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createLeave(Long userId, BpmOALeaveCreateReqVO createReqVO) {
        // 插入 OA 请假单
        long day = LocalDateTimeUtil.between(createReqVO.getStartTime(), createReqVO.getEndTime()).toDays();
        BpmOALeaveDO leave = BeanUtils.toBean(createReqVO, BpmOALeaveDO.class).setUserId(userId).setDay(day).setStatus(BpmTaskStatusEnum.RUNNING.getStatus());
        oaLeaveMapper.insert(leave);

        // 发起 BPM 流程
        Map<String, Object> processInstanceVariables = new HashMap<>();
        processInstanceVariables.put("day", day);
        String processInstanceId = processInstanceApi.createProcessInstance(userId,
                new BpmProcessInstanceCreateReqDTO().setProcessDefinitionKey(PROCESS_KEY)
                        .setVariables(processInstanceVariables).setBusinessKey(String.valueOf(leave.getId()))
                        .setStartUserSelectAssignees(createReqVO.getStartUserSelectAssignees())).getCheckedData();

        // 将工作流的 Id，更新到 OA 请假单中
        oaLeaveMapper.updateById(new BpmOALeaveDO().setId(leave.getId()).setProcessInstanceId(processInstanceId));
        return leave.getId();
    }

    /**
     * 获取请假详情
     *
     * @param id 请假 Id
     * @return 请假详情
     */
    @Override
    public BpmOALeaveDO getLeave(Long id) {
        return oaLeaveMapper.selectById(id);
    }

    /**
     * 获取请假申请分页列表
     *
     * @param userId    用户 Id
     * @param pageReqVO 请假申请分页请求
     * @return 请假申请分页列表
     */
    @Override
    public PageResult<BpmOALeaveDO> getLeavePage(Long userId, BpmOALeavePageReqVO pageReqVO) {
        return oaLeaveMapper.selectPage(userId, pageReqVO);
    }
}
