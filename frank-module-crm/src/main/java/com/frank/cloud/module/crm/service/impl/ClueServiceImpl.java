package com.frank.cloud.module.crm.service.impl;

import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.api.AdminUserApi;
import com.frank.cloud.module.crm.entity.ClueDO;
import com.frank.cloud.module.crm.entity.bo.PermissionCreateReqBO;
import com.frank.cloud.module.crm.entity.vo.ClueSaveReqVO;
import com.frank.cloud.module.crm.mapper.ClueMapper;
import com.frank.cloud.module.crm.service.ClueService;
import com.frank.cloud.module.crm.service.CustomerService;
import com.frank.cloud.module.crm.service.FollowUpRecordService;
import com.frank.cloud.module.crm.service.PermissionService;
import com.frank.cloud.module.enums.CrmBizTypeEnum;
import com.frank.cloud.module.enums.CrmPermissionLevelEnum;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.starter.annotation.LogRecord;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Objects;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CRM_CLUE_CREATE_SUB_TYPE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CRM_CLUE_CREATE_SUCCESS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CRM_CLUE_TYPE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.USER_NOT_EXISTS;

@Service
public class ClueServiceImpl implements ClueService {

    @Resource
    private ClueMapper clueMapper;

    @Resource
    private CustomerService customerService;

    @Resource
    private PermissionService permissionService;

    @Resource
    private FollowUpRecordService followUpRecordService;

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
    public Long createClue(ClueSaveReqVO createReqVO) {
        // 1.1 校验关联数据
        validateRelationDataExists(createReqVO);
        // 1.2 校验负责人是否存在
        adminUserApi.validateUser(createReqVO.getOwnerUserId());

        // 2. 插入线索
        ClueDO clue = BeanUtils.toBean(createReqVO, ClueDO.class);
        clueMapper.insert(clue);

        // 3. 创建数据权限
        PermissionCreateReqBO createReqBO = new PermissionCreateReqBO().setBizType(CrmBizTypeEnum.CRM_CLUE.getType())
                .setBizId(clue.getId()).setUserId(clue.getOwnerUserId()).setLevel(CrmPermissionLevelEnum.OWNER.getLevel());
        permissionService.createPermission(createReqBO);

        // 4. 记录操作日志上下文
        LogRecordContext.putVariable("clue", clue);
        return clue.getId();
    }

    /**
     * 校验关联数据是否存在
     *
     * @param reqVO 创建线索请求
     */
    private void validateRelationDataExists(ClueSaveReqVO reqVO) {
        // 校验负责人
        if (Objects.nonNull(reqVO.getOwnerUserId()) && Objects.isNull(adminUserApi.getUser(reqVO.getOwnerUserId()).getCheckedData())) {
            throw exception(USER_NOT_EXISTS);
        }
    }
}
