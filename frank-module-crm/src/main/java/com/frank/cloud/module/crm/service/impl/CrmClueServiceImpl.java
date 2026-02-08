package com.frank.cloud.module.crm.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.lang.Assert;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.api.AdminUserApi;
import com.frank.cloud.module.crm.entity.CrmClueDO;
import com.frank.cloud.module.crm.entity.CrmFollowUpRecordDO;
import com.frank.cloud.module.crm.entity.bo.CrmCustomerCreateReqBO;
import com.frank.cloud.module.crm.entity.bo.CrmFollowUpCreateReqBO;
import com.frank.cloud.module.crm.entity.bo.CrmPermissionCreateReqBO;
import com.frank.cloud.module.crm.entity.bo.CrmPermissionTransferReqBO;
import com.frank.cloud.module.crm.entity.vo.CrmCluePageReqVO;
import com.frank.cloud.module.crm.entity.vo.CrmClueSaveReqVO;
import com.frank.cloud.module.crm.entity.vo.CrmClueTransferReqVO;
import com.frank.cloud.module.crm.framework.permission.core.annotations.CrmPermission;
import com.frank.cloud.module.crm.mapper.CrmClueMapper;
import com.frank.cloud.module.crm.service.CrmClueService;
import com.frank.cloud.module.crm.service.CrmCustomerService;
import com.frank.cloud.module.crm.service.CrmFollowUpRecordService;
import com.frank.cloud.module.crm.service.CrmPermissionService;
import com.frank.cloud.module.enums.CrmBizTypeEnum;
import com.frank.cloud.module.enums.CrmPermissionLevelEnum;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.service.impl.DiffParseFunction;
import com.mzt.logapi.starter.annotation.LogRecord;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.singleton;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CLUE_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CLUE_TRANSFORM_FAIL_ALREADY;
import static com.frank.cloud.module.constants.ErrorCodeConstants.USER_NOT_EXISTS;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CLUE_CREATE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CLUE_CREATE_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CLUE_DELETE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CLUE_DELETE_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CLUE_FOLLOW_UP_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CLUE_FOLLOW_UP_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CLUE_TRANSFER_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CLUE_TRANSFER_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CLUE_TRANSLATE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CLUE_TRANSLATE_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CLUE_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CLUE_UPDATE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CLUE_UPDATE_SUCCESS;

@Service
public class CrmClueServiceImpl implements CrmClueService {

    @Resource
    private CrmClueMapper clueMapper;

    @Resource
    private CrmCustomerService customerService;

    @Resource
    private CrmPermissionService permissionService;

    @Resource
    private CrmFollowUpRecordService followUpRecordService;

    @Resource
    private AdminUserApi adminUserApi;

    /**
     * 创建线索
     *
     * @param createReqVO 创建线索请求
     * @return 线索 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = CRM_CLUE_TYPE, subType = CRM_CLUE_CREATE_SUB_TYPE, bizNo = "{{#clue.id}}", success = CRM_CLUE_CREATE_SUCCESS)
    public Long createClue(CrmClueSaveReqVO createReqVO) {
        // 1.1 校验关联数据
        validateRelationDataExists(createReqVO);
        // 1.2 校验负责人是否存在
        adminUserApi.validateUser(createReqVO.getOwnerUserId());

        // 2. 插入线索
        CrmClueDO clue = BeanUtils.toBean(createReqVO, CrmClueDO.class);
        clueMapper.insert(clue);

        // 3. 创建数据权限
        CrmPermissionCreateReqBO createReqBO = new CrmPermissionCreateReqBO().setBizType(CrmBizTypeEnum.CRM_CLUE.getType())
                .setBizId(clue.getId()).setUserId(clue.getOwnerUserId()).setLevel(CrmPermissionLevelEnum.OWNER.getLevel());
        permissionService.createPermission(createReqBO);

        // 4. 记录操作日志上下文
        LogRecordContext.putVariable("clue", clue);
        return clue.getId();
    }

    /**
     * 更新线索
     *
     * @param updateReqVO 更新线索请求
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = CRM_CLUE_TYPE, subType = CRM_CLUE_UPDATE_SUB_TYPE, bizNo = "{{#updateReqVO.id}}", success = CRM_CLUE_UPDATE_SUCCESS)
    @CrmPermission(bizType = CrmBizTypeEnum.CRM_CLUE, bizId = "#updateReqVO.id", level = CrmPermissionLevelEnum.OWNER)
    public void updateClue(CrmClueSaveReqVO updateReqVO) {
        Assert.notNull(updateReqVO.getId(), "线索 Id 不能为空");
        // 1.1 校验线索是否存在
        CrmClueDO oldClue = validateClueExists(updateReqVO.getId());
        // 1.2 校验关联数据
        validateRelationDataExists(updateReqVO);

        // 2. 更新线索
        CrmClueDO updateObj = BeanUtils.toBean(updateReqVO, CrmClueDO.class);
        clueMapper.updateById(updateObj);

        // 3. 记录操作日志上下文
        // 避免操作日志出现“删除负责人”的情况
        updateReqVO.setOwnerUserId(oldClue.getOwnerUserId());
        LogRecordContext.putVariable(DiffParseFunction.OLD_OBJECT, BeanUtils.toBean(oldClue, CrmClueSaveReqVO.class));
        LogRecordContext.putVariable("clueName", oldClue.getName());
    }

    /**
     * 删除线索
     *
     * @param id 线索 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = CRM_CLUE_TYPE, subType = CRM_CLUE_DELETE_SUB_TYPE, bizNo = "{{#id}}", success = CRM_CLUE_DELETE_SUCCESS)
    @CrmPermission(bizType = CrmBizTypeEnum.CRM_CLUE, bizId = "#id", level = CrmPermissionLevelEnum.OWNER)
    public void deleteClue(Long id) {
        // 1. 校验存在
        CrmClueDO clue = validateClueExists(id);

        // 2. 删除
        clueMapper.deleteById(id);

        // 3. 删除数据权限
        permissionService.deletePermission(CrmBizTypeEnum.CRM_CLUE.getType(), id);

        // 4. 删除跟进
        followUpRecordService.deleteFollowUpRecordByBiz(CrmBizTypeEnum.CRM_CLUE.getType(), id);

        // 5. 记录操作日志上下文
        LogRecordContext.putVariable("clueName", clue.getName());
    }

    /**
     * 获取线索
     *
     * @param id 线索 Id
     * @return 线索
     */
    @Override
    @CrmPermission(bizType = CrmBizTypeEnum.CRM_CLUE, bizId = "#id", level = CrmPermissionLevelEnum.READ)
    public CrmClueDO getClue(Long id) {
        return clueMapper.selectById(id);
    }

    /**
     * 获取线索分页列表
     *
     * @param pageVO 线索分页请求
     * @param userId 用户 Id
     * @return 线索分页列表
     */
    @Override
    public PageResult<CrmClueDO> getCluePage(CrmCluePageReqVO pageVO, Long userId) {
        return clueMapper.selectPage(pageVO, userId);
    }

    /**
     * 线索转移
     *
     * @param reqVO  线索转移请求
     * @param userId 用户 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = CRM_CLUE_TYPE, subType = CRM_CLUE_TRANSFER_SUB_TYPE, bizNo = "{{#reqVO.id}}", success = CRM_CLUE_TRANSFER_SUCCESS)
    @CrmPermission(bizType = CrmBizTypeEnum.CRM_CLUE, bizId = "#reqVO.id", level = CrmPermissionLevelEnum.OWNER)
    public void transferClue(CrmClueTransferReqVO reqVO, Long userId) {
        // 1 校验线索是否存在
        CrmClueDO clue = validateClueExists(reqVO.getId());

        // 2.1 数据权限转移
        permissionService.transferPermission(new CrmPermissionTransferReqBO(userId, CrmBizTypeEnum.CRM_CLUE.getType(), reqVO.getId(), reqVO.getNewOwnerUserId(), reqVO.getOldOwnerPermissionLevel()));
        // 2.2 设置新的负责人
        clueMapper.updateById(new CrmClueDO().setId(reqVO.getId()).setOwnerUserId(reqVO.getNewOwnerUserId()));

        // 3. 记录转移日志
        LogRecordContext.putVariable("clue", clue);
    }

    /**
     * 线索转化为客户
     *
     * @param id     线索 Id
     * @param userId 用户 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = CRM_CLUE_TYPE, subType = CRM_CLUE_TRANSLATE_SUB_TYPE, bizNo = "{{#id}}", success = CRM_CLUE_TRANSLATE_SUCCESS)
    @CrmPermission(bizType = CrmBizTypeEnum.CRM_CLUE, bizId = "#id", level = CrmPermissionLevelEnum.OWNER)
    public void transformClue(Long id, Long userId) {
        // 1.1 校验线索都存在
        CrmClueDO clue = validateClueExists(id);
        // 1.2 存在已经转化的
        if (clue.getTransformStatus()) {
            throw exception(CLUE_TRANSFORM_FAIL_ALREADY);
        }

        // 2.1 遍历线索（未转化的线索），创建对应的客户
        Long customerId = customerService.createCustomer(BeanUtils.toBean(clue, CrmCustomerCreateReqBO.class), userId);
        // 2.2 更新线索
        clueMapper.updateById(new CrmClueDO().setId(id).setTransformStatus(Boolean.TRUE).setCustomerId(customerId));
        // 2.3 复制跟进记录
        List<CrmFollowUpRecordDO> followUpRecords = followUpRecordService.getFollowUpRecordByBiz(CrmBizTypeEnum.CRM_CLUE.getType(), singleton(clue.getId()));
        if (CollUtil.isNotEmpty(followUpRecords)) {
            followUpRecordService.createFollowUpRecordBatch(convertList(followUpRecords, record ->
                    BeanUtils.toBean(record, CrmFollowUpCreateReqBO.class).setBizType(CrmBizTypeEnum.CRM_CUSTOMER.getType()).setBizId(customerId)));
        }

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("clueName", clue.getName());
    }

    /**
     * 获取分配给我的、待跟进的线索数量
     *
     * @param userId 用户 Id
     * @return 线索数量
     */
    @Override
    public Long getFollowClueCount(Long userId) {
        return clueMapper.selectCountByFollow(userId);
    }

    /**
     * 更新线索相关的跟进信息
     *
     * @param id                 线索 Id
     * @param contactNextTime    下次联系时间
     * @param contactLastContent 最后联系内容
     */
    @Override
    @LogRecord(type = CRM_CLUE_TYPE, subType = CRM_CLUE_FOLLOW_UP_SUB_TYPE, bizNo = "{{#id}}", success = CRM_CLUE_FOLLOW_UP_SUCCESS)
    public void updateClueFollowUp(Long id, LocalDateTime contactNextTime, String contactLastContent) {
        // 校验线索是否存在
        CrmClueDO oldClue = validateClueExists(id);

        // 更新线索
        clueMapper.updateById(new CrmClueDO().setId(id).setFollowUpStatus(true).setContactNextTime(contactNextTime)
                .setContactLastTime(LocalDateTime.now()).setContactLastContent(contactLastContent));

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("clueName", oldClue.getName());
    }

    /**
     * 校验关联数据是否存在
     *
     * @param reqVO 创建线索请求
     */
    private void validateRelationDataExists(CrmClueSaveReqVO reqVO) {
        // 校验负责人
        if (Objects.nonNull(reqVO.getOwnerUserId()) && Objects.isNull(adminUserApi.getUser(reqVO.getOwnerUserId()).getCheckedData())) {
            throw exception(USER_NOT_EXISTS);
        }
    }

    /**
     * 校验线索是否存在
     *
     * @param id 线索 Id
     * @return 线索
     */
    private CrmClueDO validateClueExists(Long id) {
        CrmClueDO crmClueDO = clueMapper.selectById(id);
        if (crmClueDO == null) {
            throw exception(CLUE_NOT_EXISTS);
        }
        return crmClueDO;
    }
}
