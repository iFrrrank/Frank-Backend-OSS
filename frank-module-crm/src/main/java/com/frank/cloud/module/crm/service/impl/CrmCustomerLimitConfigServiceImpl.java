package com.frank.cloud.module.crm.service.impl;

import cn.hutool.core.lang.Assert;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.api.AdminUserApi;
import com.frank.cloud.module.api.DeptApi;
import com.frank.cloud.module.api.dto.AdminUserRespDTO;
import com.frank.cloud.module.crm.entity.CrmCustomerLimitConfigDO;
import com.frank.cloud.module.crm.entity.vo.CrmCustomerLimitConfigPageReqVO;
import com.frank.cloud.module.crm.entity.vo.CrmCustomerLimitConfigSaveReqVO;
import com.frank.cloud.module.crm.mapper.CrmCustomerLimitConfigMapper;
import com.frank.cloud.module.crm.service.CrmCustomerLimitConfigService;
import com.frank.cloud.module.enums.CrmCustomerLimitConfigTypeEnum;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.service.impl.DiffParseFunction;
import com.mzt.logapi.starter.annotation.LogRecord;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collection;
import java.util.List;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CUSTOMER_LIMIT_CONFIG_NOT_EXISTS;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CUSTOMER_LIMIT_CONFIG_CREATE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CUSTOMER_LIMIT_CONFIG_CREATE_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CUSTOMER_LIMIT_CONFIG_DELETE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CUSTOMER_LIMIT_CONFIG_DELETE_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CUSTOMER_LIMIT_CONFIG_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CUSTOMER_LIMIT_CONFIG_UPDATE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CUSTOMER_LIMIT_CONFIG_UPDATE_SUCCESS;

@Service
public class CrmCustomerLimitConfigServiceImpl implements CrmCustomerLimitConfigService {

    @Resource
    private CrmCustomerLimitConfigMapper customerLimitConfigMapper;

    @Resource
    private DeptApi deptApi;

    @Resource
    private AdminUserApi adminUserApi;

    /**
     * 创建客户限制配置
     *
     * @param createReqVO 创建客户限制配置请求
     * @return 客户限制配置 Id
     */
    @Override
    @LogRecord(type = CRM_CUSTOMER_LIMIT_CONFIG_TYPE, subType = CRM_CUSTOMER_LIMIT_CONFIG_CREATE_SUB_TYPE, bizNo = "{{#limitId}}", success = CRM_CUSTOMER_LIMIT_CONFIG_CREATE_SUCCESS)
    public Long createCustomerLimitConfig(CrmCustomerLimitConfigSaveReqVO createReqVO) {
        validateUserAndDept(createReqVO.getUserIds(), createReqVO.getDeptIds());
        // 插入
        CrmCustomerLimitConfigDO limitConfig = BeanUtils.toBean(createReqVO, CrmCustomerLimitConfigDO.class);
        customerLimitConfigMapper.insert(limitConfig);

        // 记录操作日志上下文
        LogRecordContext.putVariable("limitType", CrmCustomerLimitConfigTypeEnum.getNameByType(limitConfig.getType()));
        LogRecordContext.putVariable("limitId", limitConfig.getId());
        return limitConfig.getId();
    }

    /**
     * 更新客户限制配置
     *
     * @param updateReqVO 更新客户限制配置请求
     */
    @Override
    @LogRecord(type = CRM_CUSTOMER_LIMIT_CONFIG_TYPE, subType = CRM_CUSTOMER_LIMIT_CONFIG_UPDATE_SUB_TYPE, bizNo = "{{#updateReqVO.id}}", success = CRM_CUSTOMER_LIMIT_CONFIG_UPDATE_SUCCESS)
    public void updateCustomerLimitConfig(CrmCustomerLimitConfigSaveReqVO updateReqVO) {
        // 校验存在
        CrmCustomerLimitConfigDO oldLimitConfig = validateCustomerLimitConfigExists(updateReqVO.getId());
        validateUserAndDept(updateReqVO.getUserIds(), updateReqVO.getDeptIds());
        // 更新
        CrmCustomerLimitConfigDO updateObj = BeanUtils.toBean(updateReqVO, CrmCustomerLimitConfigDO.class);
        customerLimitConfigMapper.updateById(updateObj);

        // 记录操作日志上下文
        LogRecordContext.putVariable(DiffParseFunction.OLD_OBJECT, BeanUtils.toBean(oldLimitConfig, CrmCustomerLimitConfigSaveReqVO.class));

    }

    /**
     * 删除客户限制配置
     *
     * @param id 客户限制配置 Id
     */
    @Override
    @LogRecord(type = CRM_CUSTOMER_LIMIT_CONFIG_TYPE, subType = CRM_CUSTOMER_LIMIT_CONFIG_DELETE_SUB_TYPE, bizNo = "{{#id}}", success = CRM_CUSTOMER_LIMIT_CONFIG_DELETE_SUCCESS)
    public void deleteCustomerLimitConfig(Long id) {
        // 校验存在
        CrmCustomerLimitConfigDO limitConfig = validateCustomerLimitConfigExists(id);
        // 删除
        customerLimitConfigMapper.deleteById(id);

        // 记录操作日志上下文
        LogRecordContext.putVariable("limitType", CrmCustomerLimitConfigTypeEnum.getNameByType(limitConfig.getType()));
    }

    /**
     * 获取客户限制配置
     *
     * @param id 客户限制配置 Id
     * @return 客户限制配置
     */
    @Override
    public CrmCustomerLimitConfigDO getCustomerLimitConfig(Long id) {
        return customerLimitConfigMapper.selectById(id);
    }

    /**
     * 获取客户限制配置分页列表
     *
     * @param pageVO 客户限制配置分页请求
     * @return 客户限制配置分页列表
     */
    @Override
    public PageResult<CrmCustomerLimitConfigDO> getCustomerLimitConfigPage(CrmCustomerLimitConfigPageReqVO pageVO) {
        return customerLimitConfigMapper.selectPage(pageVO);
    }

    /**
     * 查询用户对应的配置列表
     *
     * @param type   类型
     * @param userId 用户 Id
     * @return 客户限制配置
     */
    @Override
    public List<CrmCustomerLimitConfigDO> getCustomerLimitConfigListByUserId(Integer type, Long userId) {
        AdminUserRespDTO user = adminUserApi.getUser(userId).getCheckedData();
        Assert.notNull(user, "用户({})不存在", userId);
        return customerLimitConfigMapper.selectListByTypeAndUserIdAndDeptId(type, userId, user.getDeptId());
    }

    /**
     * 校验用户和部门
     *
     * @param userIds 用户 Ids
     * @param deptIds 部门 Ids
     */
    private void validateUserAndDept(Collection<Long> userIds, Collection<Long> deptIds) {
        deptApi.validateDeptList(deptIds).checkError();
        adminUserApi.validateUserList(userIds).checkError();
    }

    /**
     * 校验客户限制配置是否存在
     *
     * @param id 客户限制配置 Id
     * @return 客户限制配置
     */
    private CrmCustomerLimitConfigDO validateCustomerLimitConfigExists(Long id) {
        CrmCustomerLimitConfigDO limitConfigDO = customerLimitConfigMapper.selectById(id);
        if (limitConfigDO == null) {
            throw exception(CUSTOMER_LIMIT_CONFIG_NOT_EXISTS);
        }
        return limitConfigDO;
    }
}
