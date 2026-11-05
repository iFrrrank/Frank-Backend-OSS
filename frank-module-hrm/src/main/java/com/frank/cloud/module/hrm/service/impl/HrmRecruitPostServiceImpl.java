package com.frank.cloud.module.hrm.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.collection.CollectionUtils;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.api.DeptApi;
import com.frank.cloud.module.enums.HrmEmployeeEntryStatusEnum;
import com.frank.cloud.module.enums.HrmRecruitPostStatusEnum;
import com.frank.cloud.module.hrm.entity.HrmRecruitPostDO;
import com.frank.cloud.module.hrm.entity.vo.HrmRecruitPostPageReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmRecruitPostSaveReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmRecruitPostStatusReqVO;
import com.frank.cloud.module.hrm.mapper.HrmRecruitPostMapper;
import com.frank.cloud.module.hrm.service.HrmEmployeeService;
import com.frank.cloud.module.hrm.service.HrmRecruitPostService;
import com.frank.cloud.module.hrm.service.HrmRecruitPostTypeService;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.service.impl.DiffParseFunction;
import com.mzt.logapi.starter.annotation.LogRecord;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.RECRUIT_POST_NOT_EXISTS;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_RECRUIT_POST_CREATE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_RECRUIT_POST_CREATE_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_RECRUIT_POST_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_RECRUIT_POST_UPDATE_STATUS_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_RECRUIT_POST_UPDATE_STATUS_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_RECRUIT_POST_UPDATE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_RECRUIT_POST_UPDATE_SUCCESS;

@Service
@Validated
public class HrmRecruitPostServiceImpl implements HrmRecruitPostService {

    @Resource
    private HrmRecruitPostMapper recruitPostMapper;

    @Resource
    private HrmRecruitPostTypeService recruitPostTypeService;

    @Resource
    private HrmEmployeeService employeeService;

    @Resource
    private DeptApi deptApi;

    /**
     * 创建招聘职位
     *
     * @param createReqVO 创建招聘职位请求
     * @return 招聘职位 Id
     */
    @Override
    @LogRecord(type = HRM_RECRUIT_POST_TYPE, subType = HRM_RECRUIT_POST_CREATE_SUB_TYPE, bizNo = "{{#recruitPostId}}", success = HRM_RECRUIT_POST_CREATE_SUCCESS)
    public Long createRecruitPost(HrmRecruitPostSaveReqVO createReqVO) {
        // 1. 校验招聘职位关联
        validateRecruitPost(createReqVO);

        // 2. 插入招聘职位。新职位统一为招聘中状态，后续通过状态接口停止招聘
        HrmRecruitPostDO recruitPost = BeanUtils.toBean(createReqVO, HrmRecruitPostDO.class).setStatus(HrmRecruitPostStatusEnum.RECRUITING.getStatus());
        recruitPostMapper.insert(recruitPost);

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("recruitPostId", recruitPost.getId());
        return recruitPost.getId();
    }

    /**
     * 更新招聘职位
     *
     * @param updateReqVO 更新招聘职位请求
     */
    @Override
    @LogRecord(type = HRM_RECRUIT_POST_TYPE, subType = HRM_RECRUIT_POST_UPDATE_SUB_TYPE, bizNo = "{{#updateReqVO.id}}", success = HRM_RECRUIT_POST_UPDATE_SUCCESS)
    public void updateRecruitPost(HrmRecruitPostSaveReqVO updateReqVO) {
        // 1. 校验招聘职位及其关联
        HrmRecruitPostDO recruitPost = validateRecruitPostExists(updateReqVO.getId());
        validateRecruitPost(updateReqVO);

        // 2. 更新招聘职位
        recruitPostMapper.updateForEdit(BeanUtils.toBean(updateReqVO, HrmRecruitPostDO.class));

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable(DiffParseFunction.OLD_OBJECT, BeanUtils.toBean(recruitPost, HrmRecruitPostSaveReqVO.class));
    }

    /**
     * 获取招聘职位
     *
     * @param id 招聘职位 Id
     * @return 招聘职位详情
     */
    @Override
    public HrmRecruitPostDO getRecruitPost(Long id) {
        return recruitPostMapper.selectById(id);
    }

    /**
     * 校验招聘职位是否存在
     *
     * @param id 招聘职位编号
     * @return 招聘职位
     */
    @Override
    public HrmRecruitPostDO validateRecruitPostExists(Long id) {
        HrmRecruitPostDO recruitPost = recruitPostMapper.selectById(id);
        if (recruitPost == null) {
            throw exception(RECRUIT_POST_NOT_EXISTS);
        }
        return recruitPost;
    }

    /**
     * 获取招聘职位列表
     *
     * @param ids 招聘职位编号集合
     * @return 招聘职位列表
     */
    @Override
    public List<HrmRecruitPostDO> getRecruitPostList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return Collections.emptyList();
        }
        return recruitPostMapper.selectByIds(ids);
    }

    /**
     * 获取招聘职位分页列表
     *
     * @param pageReqVO 招聘职位分页请求
     * @return 招聘职位分页列表
     */
    @Override
    public PageResult<HrmRecruitPostDO> getRecruitPostPage(HrmRecruitPostPageReqVO pageReqVO) {
        return recruitPostMapper.selectPage(pageReqVO);
    }

    /**
     * 获取招聘职位精简列表
     *
     * @return 招聘职位精简列表
     */
    @Override
    public List<HrmRecruitPostDO> getRecruitPostSimpleList() {
        return recruitPostMapper.selectListByStatus(HrmRecruitPostStatusEnum.RECRUITING.getStatus());
    }

    /**
     * 更新招聘职位状态
     *
     * @param reqVO 更新招聘职位状态请求
     */
    @Override
    @LogRecord(type = HRM_RECRUIT_POST_TYPE, subType = HRM_RECRUIT_POST_UPDATE_STATUS_SUB_TYPE, bizNo = "{{#reqVO.id}}", success = HRM_RECRUIT_POST_UPDATE_STATUS_SUCCESS)
    public void updateRecruitPostStatus(HrmRecruitPostStatusReqVO reqVO) {
        // 1. 校验招聘职位是否存在
        HrmRecruitPostDO recruitPost = validateRecruitPostExists(reqVO.getId());

        // 2. 更新招聘职位状态
        HrmRecruitPostDO updateObj = BeanUtils.toBean(reqVO, HrmRecruitPostDO.class);
        if (HrmRecruitPostStatusEnum.STOPPED.getStatus().equals(reqVO.getStatus())) {
            updateObj.setStopReason(reqVO.getStopReason());
        } else {
            updateObj.setStopReason("");
        }
        recruitPostMapper.updateById(updateObj);

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("recruitPost", recruitPost);
    }

    /**
     * 获取招聘职位状态统计列表
     *
     * @param pageReqVO 获取招聘职位状态数量请求
     * @return 状态与数量的映射
     */
    @Override
    public Map<Integer, Long> getRecruitPostStatusCount(HrmRecruitPostPageReqVO pageReqVO) {
        return recruitPostMapper.selectCountMapByStatus(pageReqVO);
    }

    private void validateRecruitPost(HrmRecruitPostSaveReqVO reqVO) {
        // 1. 校验职位类型和用人部门存在
        recruitPostTypeService.validateRecruitPostTypeExists(reqVO.getPostTypeId());
        if (reqVO.getDeptId() != null) {
            deptApi.validateDeptList(Collections.singleton(reqVO.getDeptId())).checkError();
        }

        // 2. 校验招聘负责人和面试官存在
        Set<Long> employeeIds = new HashSet<>(CollUtil.emptyIfNull(reqVO.getInterviewEmployeeIds()));
        CollectionUtils.addIfNotNull(employeeIds, reqVO.getOwnerEmployeeId());
        employeeService.validateEmployeeListByEntryStatus(employeeIds, HrmEmployeeEntryStatusEnum.ACTIVE.getStatus());
    }
}
