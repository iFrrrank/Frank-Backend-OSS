package com.frank.cloud.module.hrm.service.impl;

import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.hrm.entity.HrmEmployeeContactDO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeContactSaveReqVO;
import com.frank.cloud.module.hrm.mapper.HrmEmployeeContactMapper;
import com.frank.cloud.module.hrm.service.HrmEmployeeContactService;
import com.frank.cloud.module.hrm.service.HrmEmployeeService;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.service.impl.DiffParseFunction;
import com.mzt.logapi.starter.annotation.LogRecord;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.List;

import static cn.hutool.core.util.ObjectUtil.notEqual;
import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.EMPLOYEE_CONTACT_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.EMPLOYEE_RESOURCE_BELONG_INVALID;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_EMPLOYEE_CONTACT_CREATE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_EMPLOYEE_CONTACT_CREATE_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_EMPLOYEE_CONTACT_DELETE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_EMPLOYEE_CONTACT_DELETE_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_EMPLOYEE_CONTACT_UPDATE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_EMPLOYEE_CONTACT_UPDATE_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_EMPLOYEE_TYPE;

@Service
@Validated
public class HrmEmployeeContactServiceImpl implements HrmEmployeeContactService {

    @Resource
    private HrmEmployeeContactMapper contactMapper;

    @Resource
    private HrmEmployeeService employeeService;

    /**
     * 创建员工联系人
     *
     * @param reqVO 创建员工联系人请求
     * @return 员工联系人 Id
     */
    @Override
    @LogRecord(type = HRM_EMPLOYEE_TYPE, subType = HRM_EMPLOYEE_CONTACT_CREATE_SUB_TYPE, bizNo = "{{#reqVO.employeeId}}", success = HRM_EMPLOYEE_CONTACT_CREATE_SUCCESS)
    public Long createContact(HrmEmployeeContactSaveReqVO reqVO) {
        // 1. 校验员工
        employeeService.validateEmployeeExists(reqVO.getEmployeeId());

        // 2. 创建联系人
        HrmEmployeeContactDO contact = BeanUtils.toBean(reqVO, HrmEmployeeContactDO.class);
        contactMapper.insert(contact);

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("contact", contact);
        return contact.getId();
    }

    /**
     * 更新员工联系人
     *
     * @param reqVO 更新员工联系人请求
     */
    @Override
    @LogRecord(type = HRM_EMPLOYEE_TYPE, subType = HRM_EMPLOYEE_CONTACT_UPDATE_SUB_TYPE, bizNo = "{{#reqVO.employeeId}}", success = HRM_EMPLOYEE_CONTACT_UPDATE_SUCCESS)
    public void updateContact(HrmEmployeeContactSaveReqVO reqVO) {
        // 1. 校验员工和联系人
        employeeService.validateEmployeeExists(reqVO.getEmployeeId());
        HrmEmployeeContactDO contact = validateContactExists(reqVO.getId());
        if (notEqual(contact.getEmployeeId(), reqVO.getEmployeeId())) {
            throw exception(EMPLOYEE_RESOURCE_BELONG_INVALID, "联系人");
        }

        // 2. 更新联系人
        contactMapper.updateById(BeanUtils.toBean(reqVO, HrmEmployeeContactDO.class).setEmployeeId(null));

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable(DiffParseFunction.OLD_OBJECT, BeanUtils.toBean(contact, HrmEmployeeContactSaveReqVO.class));
    }

    /**
     * 删除员工联系人
     *
     * @param id 联系人 Id
     */
    @Override
    @LogRecord(type = HRM_EMPLOYEE_TYPE, subType = HRM_EMPLOYEE_CONTACT_DELETE_SUB_TYPE, bizNo = "{{#contact.employeeId}}", success = HRM_EMPLOYEE_CONTACT_DELETE_SUCCESS)
    public void deleteContact(Long id) {
        // 1. 校验员工联系人存在
        HrmEmployeeContactDO contact = validateContactExists(id);

        // 2. 删除员工联系人
        contactMapper.deleteById(id);

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("contact", contact);
    }

    /**
     * 校验员工联系人是否存在
     *
     * @param id 联系人 Id
     * @return 联系人
     */
    @Override
    public HrmEmployeeContactDO validateContactExists(Long id) {
        HrmEmployeeContactDO contact = contactMapper.selectById(id);
        if (contact == null) {
            throw exception(EMPLOYEE_CONTACT_NOT_EXISTS);
        }
        return contact;
    }

    /**
     * 获取员工联系人列表
     *
     * @param employeeId 员工 Id
     * @return 联系人列表
     */
    @Override
    public List<HrmEmployeeContactDO> getContactListByEmployeeId(Long employeeId) {
        return contactMapper.selectListByEmployeeId(employeeId);
    }
}
