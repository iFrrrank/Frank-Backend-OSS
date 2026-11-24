package com.frank.cloud.module.constants;

/**
 * 操作日志枚举
 * 目的：统一管理，也减少 Service 里各种“复杂”字符串
 */
public interface LogRecordConstants {

    /**
     * System 操作日志枚举
     */
    // ======================= SYSTEM_USER 用户 =======================
    String SYSTEM_USER_TYPE = "管理后台 - 用户";
    String SYSTEM_USER_CREATE_SUB_TYPE = "创建用户";
    String SYSTEM_USER_CREATE_SUCCESS = "创建了用户【{{#user.nickname}}】";
    String SYSTEM_USER_UPDATE_SUB_TYPE = "更新用户";
    String SYSTEM_USER_UPDATE_SUCCESS = "更新了用户【{{#user.nickname}}】: {_DIFF{#updateReqVO}}";
    String SYSTEM_USER_DELETE_SUB_TYPE = "删除用户";
    String SYSTEM_USER_DELETE_SUCCESS = "删除了用户【{{#user.nickname}}】";
    String SYSTEM_USER_UPDATE_PASSWORD_SUB_TYPE = "重置用户密码";
    String SYSTEM_USER_UPDATE_PASSWORD_SUCCESS = "将用户【{{#user.nickname}}】的密码从【{{#user.password}}】重置为【{{#newPassword}}】";

    // ======================= SYSTEM_ROLE 角色 =======================
    String SYSTEM_ROLE_TYPE = "管理后台 - 角色";
    String SYSTEM_ROLE_CREATE_SUB_TYPE = "创建角色";
    String SYSTEM_ROLE_CREATE_SUCCESS = "创建了角色【{{#role.name}}】";
    String SYSTEM_ROLE_UPDATE_SUB_TYPE = "更新角色";
    String SYSTEM_ROLE_UPDATE_SUCCESS = "更新了角色【{{#role.name}}】: {_DIFF{#updateReqVO}}";
    String SYSTEM_ROLE_DELETE_SUB_TYPE = "删除角色";
    String SYSTEM_ROLE_DELETE_SUCCESS = "删除了角色【{{#role.name}}】";

    /**
     * CRM 操作日志枚举
     */
    // ======================= CRM_CLUE 线索 =======================
    String CRM_CLUE_TYPE = "CRM 线索";
    String CRM_CLUE_CREATE_SUB_TYPE = "创建线索";
    String CRM_CLUE_CREATE_SUCCESS = "创建了线索{{#clue.name}}";
    String CRM_CLUE_UPDATE_SUB_TYPE = "更新线索";
    String CRM_CLUE_UPDATE_SUCCESS = "更新了线索【{{#clueName}}】: {_DIFF{#updateReqVO}}";
    String CRM_CLUE_DELETE_SUB_TYPE = "删除线索";
    String CRM_CLUE_DELETE_SUCCESS = "删除了线索【{{#clueName}}】";
    String CRM_CLUE_TRANSFER_SUB_TYPE = "转移线索";
    String CRM_CLUE_TRANSFER_SUCCESS = "将线索【{{#clue.name}}】的负责人从【{getAdminUserById{#clue.ownerUserId}}】变更为了【{getAdminUserById{#reqVO.newOwnerUserId}}】";
    String CRM_CLUE_TRANSLATE_SUB_TYPE = "线索转化为客户";
    String CRM_CLUE_TRANSLATE_SUCCESS = "将线索【{{#clueName}}】转化为客户";
    String CRM_CLUE_FOLLOW_UP_SUB_TYPE = "线索跟进";
    String CRM_CLUE_FOLLOW_UP_SUCCESS = "线索跟进【{{#clueName}}】";

    // ======================= CRM_CUSTOMER 客户 =======================
    String CRM_CUSTOMER_TYPE = "CRM 客户";
    String CRM_CUSTOMER_CREATE_SUB_TYPE = "创建客户";
    String CRM_CUSTOMER_CREATE_SUCCESS = "创建了客户{{#customer.name}}";
    String CRM_CUSTOMER_UPDATE_SUB_TYPE = "更新客户";
    String CRM_CUSTOMER_UPDATE_SUCCESS = "更新了客户【{{#customerName}}】: {_DIFF{#updateReqVO}}";
    String CRM_CUSTOMER_DELETE_SUB_TYPE = "删除客户";
    String CRM_CUSTOMER_DELETE_SUCCESS = "删除了客户【{{#customerName}}】";
    String CRM_CUSTOMER_TRANSFER_SUB_TYPE = "转移客户";
    String CRM_CUSTOMER_TRANSFER_SUCCESS = "将客户【{{#customer.name}}】的负责人从【{getAdminUserById{#customer.ownerUserId}}】变更为了【{getAdminUserById{#reqVO.newOwnerUserId}}】";
    String CRM_CUSTOMER_LOCK_SUB_TYPE = "{{#customer.lockStatus ? '解锁客户' : '锁定客户'}}";
    String CRM_CUSTOMER_LOCK_SUCCESS = "{{#customer.lockStatus ? '将客户【' + #customer.name + '】解锁' : '将客户【' + #customer.name + '】锁定'}}";
    String CRM_CUSTOMER_POOL_SUB_TYPE = "客户放入公海";
    String CRM_CUSTOMER_POOL_SUCCESS = "将客户【{{#customerName}}】放入了公海";
    String CRM_CUSTOMER_RECEIVE_SUB_TYPE = "{{#ownerUserName != null ? '分配客户' : '领取客户'}}";
    String CRM_CUSTOMER_RECEIVE_SUCCESS = "{{#ownerUserName != null ? '将客户【' + #customer.name + '】分配给【' + #ownerUserName + '】' : '领取客户【' + #customer.name + '】'}}";
    String CRM_CUSTOMER_IMPORT_SUB_TYPE = "{{#isUpdate ? '导入并更新客户' : '导入客户'}}";
    String CRM_CUSTOMER_IMPORT_SUCCESS = "{{#isUpdate ? '导入并更新了客户【'+ #customer.name +'】' : '导入了客户【'+ #customer.name +'】'}}";
    String CRM_CUSTOMER_UPDATE_DEAL_STATUS_SUB_TYPE = "更新客户成交状态";
    String CRM_CUSTOMER_UPDATE_DEAL_STATUS_SUCCESS = "更新了客户【{{#customerName}}】的成交状态为【{{#dealStatus ? '已成交' : '未成交'}}】";
    String CRM_CUSTOMER_FOLLOW_UP_SUB_TYPE = "客户跟进";
    String CRM_CUSTOMER_FOLLOW_UP_SUCCESS = "客户跟进【{{#customerName}}】";

    // ======================= CRM_CUSTOMER_LIMIT_CONFIG 客户限制配置 =======================
    String CRM_CUSTOMER_LIMIT_CONFIG_TYPE = "CRM 客户限制配置";
    String CRM_CUSTOMER_LIMIT_CONFIG_CREATE_SUB_TYPE = "创建客户限制配置";
    String CRM_CUSTOMER_LIMIT_CONFIG_CREATE_SUCCESS = "创建了【{{#limitType}}】类型的客户限制配置";
    String CRM_CUSTOMER_LIMIT_CONFIG_UPDATE_SUB_TYPE = "更新客户限制配置";
    String CRM_CUSTOMER_LIMIT_CONFIG_UPDATE_SUCCESS = "更新了客户限制配置: {_DIFF{#updateReqVO}}";
    String CRM_CUSTOMER_LIMIT_CONFIG_DELETE_SUB_TYPE = "删除客户限制配置";
    String CRM_CUSTOMER_LIMIT_CONFIG_DELETE_SUCCESS = "删除了【{{#limitType}}】类型的客户限制配置";

    // ======================= CRM_CUSTOMER_POOL_CONFIG 客户公海规则 =======================
    String CRM_CUSTOMER_POOL_CONFIG_TYPE = "CRM 客户公海规则";
    String CRM_CUSTOMER_POOL_CONFIG_SUB_TYPE = "{{#isPoolConfigUpdate ? '更新客户公海规则' : '创建客户公海规则'}}";
    String CRM_CUSTOMER_POOL_CONFIG_SUCCESS = "{{#isPoolConfigUpdate ? '更新了客户公海规则' : '创建了客户公海规则'}}";

    // ======================= CRM_CONTACT 联系人 =======================
    String CRM_CONTACT_TYPE = "CRM 联系人";
    String CRM_CONTACT_CREATE_SUB_TYPE = "创建联系人";
    String CRM_CONTACT_CREATE_SUCCESS = "创建了联系人{{#contact.name}}";
    String CRM_CONTACT_UPDATE_SUB_TYPE = "更新联系人";
    String CRM_CONTACT_UPDATE_SUCCESS = "更新了联系人【{{#contactName}}】: {_DIFF{#updateReqVO}}";
    String CRM_CONTACT_DELETE_SUB_TYPE = "删除联系人";
    String CRM_CONTACT_DELETE_SUCCESS = "删除了联系人【{{#contactName}}】";
    String CRM_CONTACT_TRANSFER_SUB_TYPE = "转移联系人";
    String CRM_CONTACT_TRANSFER_SUCCESS = "将联系人【{{#contact.name}}】的负责人从【{getAdminUserById{#contact.ownerUserId}}】变更为了【{getAdminUserById{#reqVO.newOwnerUserId}}】";
    String CRM_CONTACT_FOLLOW_UP_SUB_TYPE = "联系人跟进";
    String CRM_CONTACT_FOLLOW_UP_SUCCESS = "联系人跟进【{{#contactName}}】";
    String CRM_CONTACT_UPDATE_OWNER_USER_SUB_TYPE = "更新联系人负责人";
    String CRM_CONTACT_UPDATE_OWNER_USER_SUCCESS = "将联系人【{{#contact.name}}】的负责人从【{getAdminUserById{#contact.ownerUserId}}】变更为了【{getAdminUserById{#ownerUserId}}】";

    // ======================= CRM_BUSINESS 商机 =======================
    String CRM_BUSINESS_TYPE = "CRM 商机";
    String CRM_BUSINESS_CREATE_SUB_TYPE = "创建商机";
    String CRM_BUSINESS_CREATE_SUCCESS = "创建了商机{{#business.name}}";
    String CRM_BUSINESS_UPDATE_SUB_TYPE = "更新商机";
    String CRM_BUSINESS_UPDATE_SUCCESS = "更新了商机【{{#businessName}}】: {_DIFF{#updateReqVO}}";
    String CRM_BUSINESS_DELETE_SUB_TYPE = "删除商机";
    String CRM_BUSINESS_DELETE_SUCCESS = "删除了商机【{{#businessName}}】";
    String CRM_BUSINESS_TRANSFER_SUB_TYPE = "转移商机";
    String CRM_BUSINESS_TRANSFER_SUCCESS = "将商机【{{#business.name}}】的负责人从【{getAdminUserById{#business.ownerUserId}}】变更为了【{getAdminUserById{#reqVO.newOwnerUserId}}】";
    String CRM_BUSINESS_FOLLOW_UP_SUB_TYPE = "商机跟进";
    String CRM_BUSINESS_FOLLOW_UP_SUCCESS = "商机跟进【{{#businessName}}】";
    String CRM_BUSINESS_UPDATE_STATUS_SUB_TYPE = "更新商机状态";
    String CRM_BUSINESS_UPDATE_STATUS_SUCCESS = "更新了商机【{{#businessName}}】的状态从【{{#oldStatusName}}】变更为了【{{#newStatusName}}】";

    // ======================= CRM_CONTRACT_CONFIG 合同配置 =======================
    String CRM_CONTRACT_CONFIG_TYPE = "CRM 合同配置";
    String CRM_CONTRACT_CONFIG_SUB_TYPE = "{{#isPoolConfigUpdate ? '更新合同配置' : '创建合同配置'}}";
    String CRM_CONTRACT_CONFIG_SUCCESS = "{{#isPoolConfigUpdate ? '更新了合同配置' : '创建了合同配置'}}";

    // ======================= CRM_CONTRACT 合同 =======================
    String CRM_CONTRACT_TYPE = "CRM 合同";
    String CRM_CONTRACT_CREATE_SUB_TYPE = "创建合同";
    String CRM_CONTRACT_CREATE_SUCCESS = "创建了合同{{#contract.name}}";
    String CRM_CONTRACT_UPDATE_SUB_TYPE = "更新合同";
    String CRM_CONTRACT_UPDATE_SUCCESS = "更新了合同【{{#contractName}}】: {_DIFF{#updateReqVO}}";
    String CRM_CONTRACT_DELETE_SUB_TYPE = "删除合同";
    String CRM_CONTRACT_DELETE_SUCCESS = "删除了合同【{{#contractName}}】";
    String CRM_CONTRACT_TRANSFER_SUB_TYPE = "转移合同";
    String CRM_CONTRACT_TRANSFER_SUCCESS = "将合同【{{#contract.name}}】的负责人从【{getAdminUserById{#contract.ownerUserId}}】变更为了【{getAdminUserById{#reqVO.newOwnerUserId}}】";
    String CRM_CONTRACT_SUBMIT_SUB_TYPE = "提交合同审批";
    String CRM_CONTRACT_SUBMIT_SUCCESS = "提交合同【{{#contractName}}】审批成功";
    String CRM_CONTRACT_FOLLOW_UP_SUB_TYPE = "合同跟进";
    String CRM_CONTRACT_FOLLOW_UP_SUCCESS = "合同跟进【{{#contractName}}】";

    // ======================= CRM_PRODUCT 产品 =======================
    String CRM_PRODUCT_TYPE = "CRM 产品";
    String CRM_PRODUCT_CREATE_SUB_TYPE = "创建产品";
    String CRM_PRODUCT_CREATE_SUCCESS = "创建了产品【{{#createReqVO.name}}】";
    String CRM_PRODUCT_UPDATE_SUB_TYPE = "更新产品";
    String CRM_PRODUCT_UPDATE_SUCCESS = "更新了产品【{{#updateReqVO.name}}】: {_DIFF{#updateReqVO}}";
    String CRM_PRODUCT_DELETE_SUB_TYPE = "删除产品";
    String CRM_PRODUCT_DELETE_SUCCESS = "删除了产品【{{#product.name}}】";

    // ======================= CRM_PRODUCT_CATEGORY 产品分类 =======================
    String CRM_PRODUCT_CATEGORY_TYPE = "CRM 产品分类";
    String CRM_PRODUCT_CATEGORY_CREATE_SUB_TYPE = "创建产品分类";
    String CRM_PRODUCT_CATEGORY_CREATE_SUCCESS = "创建了产品分类【{{#createReqVO.name}}】";
    String CRM_PRODUCT_CATEGORY_UPDATE_SUB_TYPE = "更新产品分类";
    String CRM_PRODUCT_CATEGORY_UPDATE_SUCCESS = "更新了产品分类【{{#updateReqVO.name}}】: {_DIFF{#updateReqVO}}";
    String CRM_PRODUCT_CATEGORY_DELETE_SUB_TYPE = "删除产品分类";
    String CRM_PRODUCT_CATEGORY_DELETE_SUCCESS = "删除了产品分类【{{#productCategory.name}}】";

    // ======================= CRM_RECEIVABLE 回款 =======================
    String CRM_RECEIVABLE_TYPE = "CRM 回款";
    String CRM_RECEIVABLE_CREATE_SUB_TYPE = "创建回款";
    String CRM_RECEIVABLE_CREATE_SUCCESS = "创建了合同【{getContractById{#receivable.contractId}}】的{{#period != null ? '【第'+ #period +'期】' : '编号为【'+ #receivable.no +'】的'}}回款";
    String CRM_RECEIVABLE_UPDATE_SUB_TYPE = "更新回款";
    String CRM_RECEIVABLE_UPDATE_SUCCESS = "更新了合同【{getContractById{#receivable.contractId}}】的{{#period != null ? '【第'+ #period +'期】' : '编号为【'+ #receivable.no +'】的'}}回款: {_DIFF{#updateReqVO}}";
    String CRM_RECEIVABLE_DELETE_SUB_TYPE = "删除回款";
    String CRM_RECEIVABLE_DELETE_SUCCESS = "删除了合同【{getContractById{#receivable.contractId}}】的{{#period != null ? '【第'+ #period +'期】' : '编号为【'+ #receivable.no +'】的'}}回款";
    String CRM_RECEIVABLE_SUBMIT_SUB_TYPE = "提交回款审批";
    String CRM_RECEIVABLE_SUBMIT_SUCCESS = "提交编号为【{{#receivableNo}}】的回款审批成功";

    // ======================= CRM_RECEIVABLE_PLAN 回款计划 =======================
    String CRM_RECEIVABLE_PLAN_TYPE = "CRM 回款计划";
    String CRM_RECEIVABLE_PLAN_CREATE_SUB_TYPE = "创建回款计划";
    String CRM_RECEIVABLE_PLAN_CREATE_SUCCESS = "创建了合同【{getContractById{#receivablePlan.contractId}}】的第【{{#receivablePlan.period}}】期回款计划";
    String CRM_RECEIVABLE_PLAN_UPDATE_SUB_TYPE = "更新回款计划";
    String CRM_RECEIVABLE_PLAN_UPDATE_SUCCESS = "更新了合同【{getContractById{#receivablePlan.contractId}}】的第【{{#receivablePlan.period}}】期回款计划: {_DIFF{#updateReqVO}}";
    String CRM_RECEIVABLE_PLAN_DELETE_SUB_TYPE = "删除回款计划";
    String CRM_RECEIVABLE_PLAN_DELETE_SUCCESS = "删除了合同【{getContractById{#receivablePlan.contractId}}】的第【{{#receivablePlan.period}}】期回款计划";

    // ======================= HRM_EMPLOYEE 员工档案 =======================
    String HRM_EMPLOYEE_TYPE = "HRM 员工档案";
    String HRM_EMPLOYEE_CREATE_SUB_TYPE = "创建员工档案";
    String HRM_EMPLOYEE_CREATE_SUCCESS = "创建了员工档案【{{#employee.name}}】";
    String HRM_EMPLOYEE_CREATE_FROM_USER_LIST_SUB_TYPE = "从后台用户创建员工档案";
    String HRM_EMPLOYEE_ARCHIVE_FILL_MESSAGE_SUB_TYPE = "发送填写员工档案通知";
    String HRM_EMPLOYEE_UPDATE_SUB_TYPE = "更新员工档案";
    String HRM_EMPLOYEE_UPDATE_SUCCESS = "更新了员工档案【{{#updateReqVO.name}}】: {_DIFF{#updateReqVO}}";
    String HRM_EMPLOYEE_PROFILE_UPDATE_SUB_TYPE = "员工更新个人档案";
    String HRM_EMPLOYEE_PROFILE_UPDATE_SUCCESS = "员工更新了个人档案【{{#updateReqVO.name}}】: {_DIFF{#updateReqVO}}";
    String HRM_EMPLOYEE_DELETE_SUB_TYPE = "删除员工档案";
    String HRM_EMPLOYEE_DELETE_SUCCESS = "删除了员工档案【{{#employee.name}}】";
    String HRM_EMPLOYEE_FILE_UPDATE_SUB_TYPE = "更新员工材料附件";
    String HRM_EMPLOYEE_FILE_UPDATE_SUCCESS = "更新了员工档案【{{#employee.name}}】的材料附件";
    String HRM_EMPLOYEE_CONFIRM_ENTRY_SUB_TYPE = "确认员工入职";
    String HRM_EMPLOYEE_CONFIRM_ENTRY_SUCCESS = "确认员工【{{#employee.name}}】入职";
    String HRM_EMPLOYEE_REHIRE_SUB_TYPE = "办理员工再入职";
    String HRM_EMPLOYEE_REHIRE_SUCCESS = "办理员工【{{#employee.name}}】再入职";
    String HRM_EMPLOYEE_REGULAR_SUB_TYPE = "办理员工转正";
    String HRM_EMPLOYEE_REGULAR_SUCCESS = "办理员工【{{#employee.name}}】转正，生效时间：【{{#reqVO.effectTime}}】";
    String HRM_EMPLOYEE_TRANSFER_SUB_TYPE = "办理员工调岗";
    String HRM_EMPLOYEE_TRANSFER_SUCCESS = "办理员工【{{#employee.name}}】调岗，生效时间：【{{#reqVO.effectTime}}】";
    String HRM_EMPLOYEE_PROMOTE_SUB_TYPE = "办理员工晋升";
    String HRM_EMPLOYEE_PROMOTE_SUCCESS = "办理员工【{{#employee.name}}】晋升，生效时间：【{{#reqVO.effectTime}}】";
    String HRM_EMPLOYEE_DEMOTE_SUB_TYPE = "办理员工降级";
    String HRM_EMPLOYEE_DEMOTE_SUCCESS = "办理员工【{{#employee.name}}】降级，生效时间：【{{#reqVO.effectTime}}】";
    String HRM_EMPLOYEE_FULL_TIME_SUB_TYPE = "办理员工转为全职";
    String HRM_EMPLOYEE_FULL_TIME_SUCCESS = "办理员工【{{#employee.name}}】转为全职，生效时间：【{{#reqVO.effectTime}}】";
    String HRM_EMPLOYEE_QUIT_SUB_TYPE = "设置员工离职";
    String HRM_EMPLOYEE_QUIT_SUCCESS = "设置员工【{{#employee.name}}】离职，计划离职时间：【{{#reqVO.planQuitTime}}】";
    String HRM_EMPLOYEE_CANCEL_QUIT_SUB_TYPE = "取消员工离职";
    String HRM_EMPLOYEE_CANCEL_QUIT_SUCCESS = "取消员工【{{#employee.name}}】的离职安排，原因：【{{#reqVO.reason}}】";
    String HRM_EMPLOYEE_SALARY_CARD_SAVE_SUB_TYPE = "保存员工工资卡";
    String HRM_EMPLOYEE_SALARY_CARD_SAVE_SUCCESS = "保存了员工【{{#employee.name}}】的工资卡: {_DIFF{#reqVO}}";
    String HRM_EMPLOYEE_SALARY_CARD_DELETE_SUB_TYPE = "删除员工工资卡";
    String HRM_EMPLOYEE_SALARY_CARD_DELETE_SUCCESS = "删除了员工【{{#employee.name}}】的工资卡";
    String HRM_EMPLOYEE_EDUCATION_EXPERIENCE_CREATE_SUB_TYPE = "新增员工教育经历";
    String HRM_EMPLOYEE_EDUCATION_EXPERIENCE_CREATE_SUCCESS = "新增了员工教育经历【{{#educationExperience.id}}】";
    String HRM_EMPLOYEE_EDUCATION_EXPERIENCE_UPDATE_SUB_TYPE = "更新员工教育经历";
    String HRM_EMPLOYEE_EDUCATION_EXPERIENCE_UPDATE_SUCCESS = "更新了员工教育经历【{{#reqVO.id}}】: {_DIFF{#reqVO}}";
    String HRM_EMPLOYEE_EDUCATION_EXPERIENCE_DELETE_SUB_TYPE = "删除员工教育经历";
    String HRM_EMPLOYEE_EDUCATION_EXPERIENCE_DELETE_SUCCESS = "删除了员工教育经历【{{#educationExperience.id}}】";
    String HRM_EMPLOYEE_WORK_EXPERIENCE_CREATE_SUB_TYPE = "新增员工工作经历";
    String HRM_EMPLOYEE_WORK_EXPERIENCE_CREATE_SUCCESS = "新增了员工工作经历【{{#workExperience.id}}】";
    String HRM_EMPLOYEE_WORK_EXPERIENCE_UPDATE_SUB_TYPE = "更新员工工作经历";
    String HRM_EMPLOYEE_WORK_EXPERIENCE_UPDATE_SUCCESS = "更新了员工工作经历【{{#reqVO.id}}】: {_DIFF{#reqVO}}";
    String HRM_EMPLOYEE_WORK_EXPERIENCE_DELETE_SUB_TYPE = "删除员工工作经历";
    String HRM_EMPLOYEE_WORK_EXPERIENCE_DELETE_SUCCESS = "删除了员工工作经历【{{#workExperience.id}}】";
    String HRM_EMPLOYEE_TRAINING_EXPERIENCE_CREATE_SUB_TYPE = "新增员工培训经历";
    String HRM_EMPLOYEE_TRAINING_EXPERIENCE_CREATE_SUCCESS = "新增了员工培训经历【{{#trainingExperience.id}}】";
    String HRM_EMPLOYEE_TRAINING_EXPERIENCE_UPDATE_SUB_TYPE = "更新员工培训经历";
    String HRM_EMPLOYEE_TRAINING_EXPERIENCE_UPDATE_SUCCESS = "更新了员工培训经历【{{#reqVO.id}}】: {_DIFF{#reqVO}}";
    String HRM_EMPLOYEE_TRAINING_EXPERIENCE_DELETE_SUB_TYPE = "删除员工培训经历";
    String HRM_EMPLOYEE_TRAINING_EXPERIENCE_DELETE_SUCCESS = "删除了员工培训经历【{{#trainingExperience.id}}】";
    String HRM_EMPLOYEE_CERTIFICATE_CREATE_SUB_TYPE = "新增员工证书";
    String HRM_EMPLOYEE_CERTIFICATE_CREATE_SUCCESS = "新增了员工证书【{{#certificate.id}}】";
    String HRM_EMPLOYEE_CERTIFICATE_UPDATE_SUB_TYPE = "更新员工证书";
    String HRM_EMPLOYEE_CERTIFICATE_UPDATE_SUCCESS = "更新了员工证书【{{#reqVO.id}}】: {_DIFF{#reqVO}}";
    String HRM_EMPLOYEE_CERTIFICATE_DELETE_SUB_TYPE = "删除员工证书";
    String HRM_EMPLOYEE_CERTIFICATE_DELETE_SUCCESS = "删除了员工证书【{{#certificate.id}}】";
    String HRM_EMPLOYEE_CONTACT_CREATE_SUB_TYPE = "新增员工联系人";
    String HRM_EMPLOYEE_CONTACT_CREATE_SUCCESS = "新增了员工联系人【{{#contact.id}}】";
    String HRM_EMPLOYEE_CONTACT_UPDATE_SUB_TYPE = "更新员工联系人";
    String HRM_EMPLOYEE_CONTACT_UPDATE_SUCCESS = "更新了员工联系人【{{#reqVO.id}}】: {_DIFF{#reqVO}}";
    String HRM_EMPLOYEE_CONTACT_DELETE_SUB_TYPE = "删除员工联系人";
    String HRM_EMPLOYEE_CONTACT_DELETE_SUCCESS = "删除了员工联系人【{{#contact.id}}】";
    String HRM_EMPLOYEE_CONTRACT_CREATE_SUB_TYPE = "新增员工合同";
    String HRM_EMPLOYEE_CONTRACT_CREATE_SUCCESS = "新增了员工合同【{{#contract.id}}】";
    String HRM_EMPLOYEE_CONTRACT_UPDATE_SUB_TYPE = "更新员工合同";
    String HRM_EMPLOYEE_CONTRACT_UPDATE_SUCCESS = "更新了员工合同【{{#reqVO.id}}】: {_DIFF{#reqVO}}";
    String HRM_EMPLOYEE_CONTRACT_DELETE_SUB_TYPE = "删除员工合同";
    String HRM_EMPLOYEE_CONTRACT_DELETE_SUCCESS = "删除了员工合同【{{#contract.id}}】";

    // ======================= HRM_EMPLOYEE_CONFIG 员工字段配置 =======================
    String HRM_EMPLOYEE_CONFIG_TYPE = "HRM 员工字段配置";
    String HRM_EMPLOYEE_CREATE_FIELD_CONFIG_UPDATE_SUB_TYPE = "更新新建员工字段配置";
    String HRM_EMPLOYEE_CREATE_FIELD_CONFIG_UPDATE_SUCCESS = "更新了【{{#configGroupName}}】: {_DIFF{#reqVO}}";
    String HRM_EMPLOYEE_ARCHIVE_FIELD_CONFIG_UPDATE_SUB_TYPE = "更新员工档案字段配置";
    String HRM_EMPLOYEE_ARCHIVE_FIELD_CONFIG_UPDATE_SUCCESS = "更新了员工档案字段配置: {_DIFF{#reqVO}}";

    // ======================= HRM_INSURANCE_EMPLOYEE_INFO 员工参保信息 =======================
    String HRM_INSURANCE_EMPLOYEE_INFO_TYPE = "HRM 员工参保信息";
    String HRM_INSURANCE_EMPLOYEE_INFO_SAVE_SUB_TYPE = "保存员工参保信息";
    String HRM_INSURANCE_EMPLOYEE_INFO_SAVE_SUCCESS = "保存了员工【{{#employee.name}}】的参保信息: {_DIFF{#reqVO}}";
    String HRM_INSURANCE_EMPLOYEE_INFO_UPDATE_SCHEME_SUB_TYPE = "设置员工参保方案";
    String HRM_INSURANCE_EMPLOYEE_INFO_UPDATE_SCHEME_SUCCESS = "将员工【{{#employee.name}}】的参保方案从【{{#oldSchemeName}}】变更为【{{#newSchemeName}}】";

    // ======================= HRM_INSURANCE_SCHEME 社保方案 =======================
    String HRM_INSURANCE_SCHEME_TYPE = "HRM 社保方案";
    String HRM_INSURANCE_SCHEME_CREATE_SUB_TYPE = "创建社保方案";
    String HRM_INSURANCE_SCHEME_CREATE_SUCCESS = "创建了社保方案【{{#insuranceScheme.name}}】";
    String HRM_INSURANCE_SCHEME_UPDATE_SUB_TYPE = "更新社保方案";
    String HRM_INSURANCE_SCHEME_UPDATE_SUCCESS = "更新了社保方案【{{#insuranceScheme.name}}】";
    String HRM_INSURANCE_SCHEME_DELETE_SUB_TYPE = "删除社保方案";
    String HRM_INSURANCE_SCHEME_DELETE_SUCCESS = "删除了社保方案【{{#insuranceScheme.name}}】";

    // ======================= HRM_INSURANCE_MONTH 月度社保表 =======================
    String HRM_INSURANCE_MONTH_TYPE = "HRM 月度社保表";
    String HRM_INSURANCE_MONTH_CREATE_SUB_TYPE = "创建月度社保表";
    String HRM_INSURANCE_MONTH_CREATE_SUCCESS = "创建了月度社保表【{{#monthRecord.title}}】";
    String HRM_INSURANCE_MONTH_DELETE_SUB_TYPE = "删除月度社保表";
    String HRM_INSURANCE_MONTH_DELETE_SUCCESS = "删除了月度社保表【{{#monthRecord.title}}】";
    String HRM_INSURANCE_MONTH_EMPLOYEE_CREATE_SUB_TYPE = "添加月度参保员工";
    String HRM_INSURANCE_MONTH_EMPLOYEE_CREATE_SUCCESS = "向月度社保表【{{#monthRecord.title}}】添加了【{{#reqVO.employeeIds.size()}}】名员工";
    String HRM_INSURANCE_MONTH_EMPLOYEE_UPDATE_SUB_TYPE = "调整员工月度参保方案";
    String HRM_INSURANCE_MONTH_EMPLOYEE_UPDATE_SUCCESS = "将员工月度社保记录【{{#employeeRecord.id}}】调整为参保方案【{{#scheme.name}}】";
    String HRM_INSURANCE_MONTH_EMPLOYEE_STOP_SUB_TYPE = "批量停止员工参保";
    String HRM_INSURANCE_MONTH_EMPLOYEE_STOP_SUCCESS = "停止了月度社保表【{{#monthRecord.title}}】中的【{{#ids.size()}}】名员工参保";

    // ======================= HRM_ATTENDANCE_GROUP 考勤组 =======================
    String HRM_ATTENDANCE_GROUP_TYPE = "HRM 考勤组";
    String HRM_ATTENDANCE_GROUP_CREATE_SUB_TYPE = "创建考勤组";
    String HRM_ATTENDANCE_GROUP_CREATE_SUCCESS = "创建了考勤组【{{#attendanceGroup.name}}】";
    String HRM_ATTENDANCE_GROUP_UPDATE_SUB_TYPE = "更新考勤组";
    String HRM_ATTENDANCE_GROUP_UPDATE_SUCCESS = "更新了考勤组【{{#updateReqVO.name}}】: {_DIFF{#updateReqVO}}";
    String HRM_ATTENDANCE_GROUP_DELETE_SUB_TYPE = "删除考勤组";
    String HRM_ATTENDANCE_GROUP_DELETE_SUCCESS = "删除了考勤组【{{#attendanceGroup.name}}】";

    // ======================= HRM_RECRUIT_POST 招聘职位 =======================
    String HRM_RECRUIT_POST_TYPE = "HRM 招聘职位";
    String HRM_RECRUIT_POST_CREATE_SUB_TYPE = "创建招聘职位";
    String HRM_RECRUIT_POST_CREATE_SUCCESS = "创建了招聘职位【{{#createReqVO.postName}}】";
    String HRM_RECRUIT_POST_UPDATE_SUB_TYPE = "更新招聘职位";
    String HRM_RECRUIT_POST_UPDATE_SUCCESS = "更新了招聘职位【{{#updateReqVO.postName}}】: {_DIFF{#updateReqVO}}";
    String HRM_RECRUIT_POST_UPDATE_STATUS_SUB_TYPE = "更新招聘职位状态";
    String HRM_RECRUIT_POST_UPDATE_STATUS_SUCCESS = "将招聘职位【{{#recruitPost.postName}}】的状态从"
            + "【{getRecruitPostStatusName{#recruitPost.status}}】变更为了【{getRecruitPostStatusName{#reqVO.status}}】";

    // ======================= HRM_RECRUIT_CHANNEL 招聘渠道 =======================
    String HRM_RECRUIT_CHANNEL_TYPE = "HRM 招聘渠道";
    String HRM_RECRUIT_CHANNEL_CREATE_SUB_TYPE = "创建招聘渠道";
    String HRM_RECRUIT_CHANNEL_CREATE_SUCCESS = "创建了招聘渠道【{{#createReqVO.name}}】";
    String HRM_RECRUIT_CHANNEL_UPDATE_SUB_TYPE = "更新招聘渠道";
    String HRM_RECRUIT_CHANNEL_UPDATE_SUCCESS = "更新了招聘渠道【{{#updateReqVO.name}}】: {_DIFF{#updateReqVO}}";
    String HRM_RECRUIT_CHANNEL_UPDATE_STATUS_SUB_TYPE = "更新招聘渠道状态";
    String HRM_RECRUIT_CHANNEL_UPDATE_STATUS_SUCCESS = "将招聘渠道【{{#recruitChannel.name}}】的状态从"
            + "【{getHrmCommonStatusName{#recruitChannel.status}}】变更为了【{getHrmCommonStatusName{#statusReqVO.status}}】";
    String HRM_RECRUIT_CHANNEL_DELETE_SUB_TYPE = "删除招聘渠道";
    String HRM_RECRUIT_CHANNEL_DELETE_SUCCESS = "删除了招聘渠道【{{#recruitChannel.name}}】，并将关联员工和候选人转移至【{{#transferRecruitChannel.name}}】";

    // ======================= HRM_RECRUIT_CONFIG 招聘设置 =======================
    String HRM_RECRUIT_CONFIG_TYPE = "HRM 招聘设置";
    String HRM_RECRUIT_ELIMINATE_REASON_UPDATE_SUB_TYPE = "更新招聘淘汰原因";
    String HRM_RECRUIT_ELIMINATE_REASON_UPDATE_SUCCESS = "更新了招聘淘汰原因: {_DIFF{#saveReqVO}}";

    // ======================= HRM_RECRUIT_CANDIDATE 招聘候选人 =======================
    String HRM_RECRUIT_CANDIDATE_TYPE = "HRM 招聘候选人";
    String HRM_RECRUIT_CANDIDATE_CREATE_SUB_TYPE = "创建招聘候选人";
    String HRM_RECRUIT_CANDIDATE_CREATE_SUCCESS = "创建了招聘候选人【{{#createReqVO.name}}】";
    String HRM_RECRUIT_CANDIDATE_UPDATE_SUB_TYPE = "更新招聘候选人";
    String HRM_RECRUIT_CANDIDATE_UPDATE_SUCCESS = "更新了招聘候选人【{{#updateReqVO.name}}】: {_DIFF{#updateReqVO}}";
    String HRM_RECRUIT_CANDIDATE_DELETE_SUB_TYPE = "删除招聘候选人";
    String HRM_RECRUIT_CANDIDATE_DELETE_SUCCESS = "删除了招聘候选人【{{#recruitCandidate.name}}】";
    String HRM_RECRUIT_CANDIDATE_UPDATE_STATUS_SUB_TYPE = "更新招聘候选人状态";
    String HRM_RECRUIT_CANDIDATE_UPDATE_STATUS_SUCCESS = "将招聘候选人【{{#recruitCandidate.name}}】的状态从"
            + "【{getRecruitCandidateStatusName{#recruitCandidate.status}}】变更为了【{getRecruitCandidateStatusName{#reqVO.status}}】";
    String HRM_RECRUIT_CANDIDATE_ARRANGE_INTERVIEW_SUB_TYPE = "安排招聘面试";
    String HRM_RECRUIT_CANDIDATE_ARRANGE_INTERVIEW_SUCCESS = "为招聘候选人【{{#recruitCandidate.name}}】安排了第【{{#recruitInterview.stageNumber}}】轮面试";
    String HRM_RECRUIT_CANDIDATE_UPDATE_INTERVIEW_SUB_TYPE = "更改招聘面试安排";
    String HRM_RECRUIT_CANDIDATE_UPDATE_INTERVIEW_SUCCESS = "更改了招聘候选人【{{#recruitCandidate.name}}】第【{{#recruitInterview.stageNumber}}】轮面试安排: {_DIFF{#updateReqVO}}";
    String HRM_RECRUIT_CANDIDATE_INTERVIEW_RESULT_SUB_TYPE =
            "{{#reqVO.result == 2 ? '面试通过' : (#reqVO.result == 3 ? '面试未通过' : (#reqVO.result == 4 ? '取消面试' : '登记面试结果'))}}";
    String HRM_RECRUIT_CANDIDATE_INTERVIEW_RESULT_SUCCESS = "将招聘候选人【{{#recruitCandidate.name}}】第"
            + "【{{#recruitInterview.stageNumber}}】轮面试结果设置为"
            + "【{getRecruitInterviewResultName{#reqVO.result}}】"
            + "{{#reqVO.result == 4 ? '，取消原因：【' + #reqVO.cancelReason + '】' : "
            + "(#reqVO.evaluate != null && !#reqVO.evaluate.isEmpty() ? '，面试评价：【' + #reqVO.evaluate + '】' : '')}}";
    String HRM_RECRUIT_CANDIDATE_UPDATE_POST_SUB_TYPE = "更新招聘候选人应聘职位";
    String HRM_RECRUIT_CANDIDATE_UPDATE_POST_SUCCESS = "将招聘候选人【{{#recruitCandidate.name}}】的应聘职位变更为【{{#recruitPost.postName}}】";
    String HRM_RECRUIT_CANDIDATE_UPDATE_CHANNEL_SUB_TYPE = "更新招聘候选人招聘渠道";
    String HRM_RECRUIT_CANDIDATE_UPDATE_CHANNEL_SUCCESS = "将招聘候选人【{{#recruitCandidate.name}}】的招聘渠道变更为【{{#recruitChannel.name}}】";
    String HRM_RECRUIT_CANDIDATE_ELIMINATE_SUB_TYPE = "淘汰招聘候选人";
    String HRM_RECRUIT_CANDIDATE_ELIMINATE_SUCCESS = "淘汰了招聘候选人【{{#recruitCandidate.name}}】，原因：【{{#reqVO.eliminate}}】";
    String HRM_RECRUIT_CANDIDATE_CONVERT_EMPLOYEE_SUB_TYPE = "招聘候选人转员工";
    String HRM_RECRUIT_CANDIDATE_CONVERT_EMPLOYEE_SUCCESS = "将招聘候选人【{{#recruitCandidate.name}}】转为员工，员工编号为【{{#employeeId}}】";

    // ======================= HRM_SALARY_MONTH 月度工资表 =======================
    String HRM_SALARY_MONTH_TYPE = "HRM 月度工资表";
    String HRM_SALARY_MONTH_CREATE_SUB_TYPE = "创建月度工资表";
    String HRM_SALARY_MONTH_CREATE_SUCCESS = "创建了月度工资表【{{#salaryMonthRecord.title}}】";
    String HRM_SALARY_MONTH_COMPUTE_SUB_TYPE = "核算月度工资表";
    String HRM_SALARY_MONTH_COMPUTE_SUCCESS = "核算了月度工资表【{{#salaryMonthRecord.title}}】";
    String HRM_SALARY_MONTH_DELETE_SUB_TYPE = "删除月度工资表";
    String HRM_SALARY_MONTH_DELETE_SUCCESS = "删除了月度工资表【{{#salaryMonthRecord.title}}】";
    String HRM_SALARY_MONTH_EMPLOYEE_UPDATE_SUB_TYPE = "在线修改员工月度工资";
    String HRM_SALARY_MONTH_EMPLOYEE_UPDATE_SUCCESS = "在线修改了月度工资表【{{#salaryMonthRecord.title}}】，影响【{{#employeeCount}}】名员工，"
            + "员工编号【{{#employeeScope}}】，变更薪资项【{{#changedOptionSummary}}】";

    // ======================= HRM_SALARY_CONFIG 计薪配置 =======================
    String HRM_SALARY_CONFIG_TYPE = "HRM 计薪配置";
    String HRM_SALARY_CONFIG_UPDATE_SUB_TYPE = "更新计薪配置";
    String HRM_SALARY_CONFIG_UPDATE_SUCCESS = "更新了计薪配置: {_DIFF{#updateReqVO}}";

    // ======================= HRM_SALARY_GROUP 薪资组 =======================
    String HRM_SALARY_GROUP_TYPE = "HRM 薪资组";
    String HRM_SALARY_GROUP_CREATE_SUB_TYPE = "创建薪资组";
    String HRM_SALARY_GROUP_CREATE_SUCCESS = "创建了薪资组【{{#salaryGroup.name}}】";
    String HRM_SALARY_GROUP_UPDATE_SUB_TYPE = "更新薪资组";
    String HRM_SALARY_GROUP_UPDATE_SUCCESS = "更新了薪资组【{{#updateReqVO.name}}】: {_DIFF{#updateReqVO}}";
    String HRM_SALARY_GROUP_DELETE_SUB_TYPE = "删除薪资组";
    String HRM_SALARY_GROUP_DELETE_SUCCESS = "删除了薪资组【{{#salaryGroup.name}}】";

    // ======================= HRM_SALARY_OPTION 薪资项 =======================
    String HRM_SALARY_OPTION_TYPE = "HRM 薪资项";
    String HRM_SALARY_OPTION_CREATE_SUB_TYPE = "创建薪资项";
    String HRM_SALARY_OPTION_CREATE_SUCCESS = "创建了薪资项【{{#salaryOption.name}}】";
    String HRM_SALARY_OPTION_UPDATE_ENABLED_SUB_TYPE = "更新薪资项启用状态";
    String HRM_SALARY_OPTION_UPDATE_ENABLED_SUCCESS = "将薪资项【{{#salaryOption.name}}】设置为【{{#enabled ? '启用' : '停用'}}】";
    String HRM_SALARY_OPTION_UPDATE_VISIBLE_SUB_TYPE = "更新薪资项显示状态";
    String HRM_SALARY_OPTION_UPDATE_VISIBLE_SUCCESS = "将薪资项【{{#salaryOption.name}}】设置为【{{#visible ? '显示' : '隐藏'}}】";
    String HRM_SALARY_OPTION_DELETE_SUB_TYPE = "删除薪资项";
    String HRM_SALARY_OPTION_DELETE_SUCCESS = "删除了薪资项【{{#salaryOption.name}}】";

    // ======================= HRM_SALARY_TAX_RULE 薪资计税规则 =======================
    String HRM_SALARY_TAX_RULE_TYPE = "HRM 薪资计税规则";
    String HRM_SALARY_TAX_RULE_CREATE_SUB_TYPE = "创建薪资计税规则";
    String HRM_SALARY_TAX_RULE_CREATE_SUCCESS = "创建了薪资计税规则【{{#salaryTaxRule.name}}】";
    String HRM_SALARY_TAX_RULE_UPDATE_SUB_TYPE = "更新薪资计税规则";
    String HRM_SALARY_TAX_RULE_UPDATE_SUCCESS = "更新了薪资计税规则【{{#salaryTaxRule.name}}】: {_DIFF{#updateReqVO}}";
    String HRM_SALARY_TAX_RULE_DELETE_SUB_TYPE = "删除薪资计税规则";
    String HRM_SALARY_TAX_RULE_DELETE_SUCCESS = "删除了薪资计税规则【{{#salaryTaxRule.name}}】";

    // ======================= HRM_SALARY_EMPLOYEE 员工薪资 =======================
    String HRM_SALARY_EMPLOYEE_TYPE = "HRM 员工薪资";
    String HRM_SALARY_EMPLOYEE_SET_SUB_TYPE = "员工定薪调薪";
    String HRM_SALARY_EMPLOYEE_SET_SUCCESS = "保存了员工【{{#employee.name}}】的定薪调薪记录";
    String HRM_SALARY_EMPLOYEE_BATCH_SET_SUB_TYPE = "批量调薪";
    String HRM_SALARY_EMPLOYEE_BATCH_SET_SUCCESS = "批量调薪完成，成功【{{#batchResult.successEmployeeIds.size()}}】人，"
            + "失败【{{#batchResult.failureEmployeeReasons.size()}}】人";

    // ======================= HRM_SALARY_SLIP 工资条 =======================
    String HRM_SALARY_SLIP_TYPE = "HRM 工资条";
    String HRM_SALARY_SLIP_SEND_SUB_TYPE = "发放工资条";
    String HRM_SALARY_SLIP_SEND_SUCCESS = "发放了【{{#salarySlipSendRecord.year}}】年【{{#salarySlipSendRecord.month}}】月工资条，共【{{#salarySlipSendRecord.sendEmployeeCount}}】人";
    String HRM_SALARY_SLIP_DELETE_SUB_TYPE = "删除工资条发放记录";
    String HRM_SALARY_SLIP_DELETE_SUCCESS = "删除了【{{#salarySlipSendRecord.year}}】年【{{#salarySlipSendRecord.month}}】月工资条发放记录";

    // ======================= HRM_PERFORMANCE_PLAN 绩效计划 =======================
    String HRM_PERFORMANCE_PLAN_TYPE = "HRM 绩效计划";
    String HRM_PERFORMANCE_PLAN_CREATE_SUB_TYPE = "创建绩效计划";
    String HRM_PERFORMANCE_PLAN_CREATE_SUCCESS = "创建了绩效计划【{{#performancePlan.name}}】";
    String HRM_PERFORMANCE_PLAN_UPDATE_SUB_TYPE = "更新绩效计划";
    String HRM_PERFORMANCE_PLAN_UPDATE_SUCCESS = "更新了绩效计划【{{#performancePlan.name}}】";
    String HRM_PERFORMANCE_PLAN_DELETE_SUB_TYPE = "删除绩效计划";
    String HRM_PERFORMANCE_PLAN_DELETE_SUCCESS = "删除了绩效计划【{{#performancePlan.name}}】";
    String HRM_PERFORMANCE_PLAN_START_SUB_TYPE = "启动绩效计划";
    String HRM_PERFORMANCE_PLAN_START_SUCCESS = "启动了绩效计划【{{#performancePlan.name}}】";
    String HRM_PERFORMANCE_PLAN_OPEN_SCORING_SUB_TYPE = "开启绩效评分";
    String HRM_PERFORMANCE_PLAN_OPEN_SCORING_SUCCESS = "开启了绩效计划【{{#performancePlan.name}}】的评分";
    String HRM_PERFORMANCE_PLAN_INTERVIEW_SUB_TYPE = "发起绩效面谈";
    String HRM_PERFORMANCE_PLAN_INTERVIEW_SUCCESS = "发起了绩效计划【{{#performancePlan.name}}】的绩效面谈";
    String HRM_PERFORMANCE_PLAN_ARCHIVE_SUB_TYPE = "归档绩效计划";
    String HRM_PERFORMANCE_PLAN_ARCHIVE_SUCCESS = "归档了绩效计划【{{#performancePlan.name}}】";
    String HRM_PERFORMANCE_PLAN_TERMINATE_SUB_TYPE = "终止绩效计划";
    String HRM_PERFORMANCE_PLAN_TERMINATE_SUCCESS = "终止了绩效计划【{{#performancePlan.name}}】";

    // ======================= HRM_PERFORMANCE 绩效考核 =======================
    String HRM_PERFORMANCE_TYPE = "HRM 绩效考核";
    String HRM_PERFORMANCE_FILL_QUOTA_SUB_TYPE = "提交绩效指标";
    String HRM_PERFORMANCE_FILL_QUOTA_SUCCESS = "提交了绩效指标";
    String HRM_PERFORMANCE_SCORE_SUB_TYPE = "提交绩效评分";
    String HRM_PERFORMANCE_SCORE_SUCCESS = "提交了绩效评分";
    String HRM_PERFORMANCE_REJECT_SCORE_SUB_TYPE = "驳回绩效评分";
    String HRM_PERFORMANCE_REJECT_SCORE_SUCCESS = "驳回了上一绩效评分阶段，原因：【{{#reqVO.reason}}】";
    String HRM_PERFORMANCE_CONFIRM_TARGET_SUB_TYPE = "{{#reqVO.pass == 1 ? '确认绩效目标' : '驳回绩效目标'}}";
    String HRM_PERFORMANCE_CONFIRM_TARGET_SUCCESS = "{{#reqVO.pass == 1 ? '确认了绩效目标' : '驳回了绩效目标'}}"
            + "{{#reqVO.comment != null && !#reqVO.comment.isEmpty() ? '，意见：【' + #reqVO.comment + '】' : ''}}";
    String HRM_PERFORMANCE_CONFIRM_RESULT_SUB_TYPE = "确认绩效结果";
    String HRM_PERFORMANCE_CONFIRM_RESULT_SUCCESS = "确认了绩效结果";
    String HRM_PERFORMANCE_APPEAL_SUB_TYPE = "提交绩效申诉";
    String HRM_PERFORMANCE_APPEAL_SUCCESS = "提交了绩效申诉，原因：【{{#reqVO.appealReason}}】";
    String HRM_PERFORMANCE_RESULT_AUDIT_SUB_TYPE = "{{#reqVO.pass == 1 ? '通过绩效结果审核' : '驳回绩效结果审核'}}";
    String HRM_PERFORMANCE_RESULT_AUDIT_SUCCESS = "{{#reqVO.pass == 1 ? '通过了绩效结果审核' : '驳回了绩效结果审核'}}"
            + "{{#reqVO.comment != null && !#reqVO.comment.isEmpty() ? '，意见：【' + #reqVO.comment + '】' : ''}}";
    String HRM_PERFORMANCE_APPEAL_HANDLE_SUB_TYPE = "{{#reqVO.pass == 1 ? '通过绩效申诉' : '驳回绩效申诉'}}";
    String HRM_PERFORMANCE_APPEAL_HANDLE_SUCCESS = "{{#reqVO.pass == 1 ? '通过了绩效申诉' : '驳回了绩效申诉'}}"
            + "{{#reqVO.comment != null && !#reqVO.comment.isEmpty() ? '，意见：【' + #reqVO.comment + '】' : ''}}";
    String HRM_PERFORMANCE_APPEAL_TIMEOUT_HANDLE_SUB_TYPE = "{{#appealPass ? '自动通过绩效申诉' : '自动驳回绩效申诉'}}";
    String HRM_PERFORMANCE_APPEAL_TIMEOUT_HANDLE_SUCCESS = "{{#appealPass ? '申诉确认超期，系统自动通过了绩效申诉' : '申诉确认超期，系统自动驳回了绩效申诉'}}";

    // ========== FMS 财务管理模块 ==========
    // ======================= FMS_ACCOUNT_SET 账套 =======================

        String FMS_ACCOUNT_SET_TYPE = "FMS 账套";
        String FMS_ACCOUNT_SET_CREATE_SUB_TYPE = "创建账套";
        String FMS_ACCOUNT_SET_CREATE_SUCCESS = "创建了账套【{{#createReqVO.companyName}}】";
        String FMS_ACCOUNT_SET_UPDATE_SUB_TYPE = "更新账套";
        String FMS_ACCOUNT_SET_UPDATE_SUCCESS =
                "更新了账套【{{#updateReqVO.companyName}}】: {_DIFF{#updateReqVO}}";
        String FMS_ACCOUNT_SET_INITIALIZE_SUB_TYPE = "初始化账套";
        String FMS_ACCOUNT_SET_INITIALIZE_SUCCESS = "初始化了账套【{{#accountSet.companyName}}】";
        String FMS_ACCOUNT_SET_MEMBER_UPDATE_SUB_TYPE = "更新账套成员";
        String FMS_ACCOUNT_SET_MEMBER_UPDATE_SUCCESS =
                "更新了账套【{{#accountSet.companyName}}】的成员授权";

        // ======================= FMS_FINANCE_PARAMETER 财务参数 =======================

        String FMS_FINANCE_PARAMETER_TYPE = "FMS 财务参数";
        String FMS_FINANCE_PARAMETER_UPDATE_SUB_TYPE = "更新财务参数";
        String FMS_FINANCE_PARAMETER_UPDATE_SUCCESS =
                "更新了账套【{{#accountSet.companyName}}】的财务参数: {_DIFF{#updateReqVO}}";

        // ======================= FMS_SUBJECT 科目 =======================

        String FMS_SUBJECT_TYPE = "FMS 科目";
        String FMS_SUBJECT_CREATE_SUB_TYPE = "创建科目";
        String FMS_SUBJECT_CREATE_SUCCESS = "创建了科目【{{#createReqVO.code}} {{#createReqVO.name}}】";
        String FMS_SUBJECT_UPDATE_SUB_TYPE = "更新科目";
        String FMS_SUBJECT_UPDATE_SUCCESS = "更新了科目【{{#updateReqVO.code}} {{#updateReqVO.name}}】";
        String FMS_SUBJECT_DELETE_SUB_TYPE = "删除科目";
        String FMS_SUBJECT_DELETE_SUCCESS = "删除了【{{#subjects.size()}}】个科目";
        String FMS_SUBJECT_STATUS_SUB_TYPE = "更新科目状态";
        String FMS_SUBJECT_STATUS_SUCCESS = "更新了科目状态";

        // ======================= FMS_AUXILIARY 辅助核算 =======================

        String FMS_AUXILIARY_TYPE = "FMS 辅助核算";
        String FMS_AUXILIARY_TYPE_CREATE_SUB_TYPE = "创建辅助核算分类";
        String FMS_AUXILIARY_TYPE_CREATE_SUCCESS = "创建了辅助核算分类【{{#createReqVO.name}}】";
        String FMS_AUXILIARY_TYPE_UPDATE_SUB_TYPE = "更新辅助核算分类";
        String FMS_AUXILIARY_TYPE_UPDATE_SUCCESS = "更新了辅助核算分类【{{#updateReqVO.name}}】";
        String FMS_AUXILIARY_TYPE_DELETE_SUB_TYPE = "删除辅助核算分类";
        String FMS_AUXILIARY_TYPE_DELETE_SUCCESS = "删除了辅助核算分类【{{#auxiliaryType.name}}】";

        String FMS_AUXILIARY_ITEM_TYPE = "FMS 辅助核算项目";
        String FMS_AUXILIARY_ITEM_CREATE_SUB_TYPE = "创建辅助核算项目";
        String FMS_AUXILIARY_ITEM_CREATE_SUCCESS = "创建了辅助核算项目【{{#createReqVO.code}} {{#createReqVO.name}}】";
        String FMS_AUXILIARY_ITEM_UPDATE_SUB_TYPE = "更新辅助核算项目";
        String FMS_AUXILIARY_ITEM_UPDATE_SUCCESS = "更新了辅助核算项目【{{#updateReqVO.code}} {{#updateReqVO.name}}】";
        String FMS_AUXILIARY_ITEM_DELETE_SUB_TYPE = "删除辅助核算项目";
        String FMS_AUXILIARY_ITEM_DELETE_SUCCESS = "删除了辅助核算项目【{{#auxiliaryItem.code}} {{#auxiliaryItem.name}}】";
        String FMS_AUXILIARY_ITEM_STATUS_SUB_TYPE = "更新辅助核算项目状态";
        String FMS_AUXILIARY_ITEM_STATUS_SUCCESS = "更新了辅助核算项目状态";

        // ======================= FMS_VOUCHER 凭证 =======================

        String FMS_VOUCHER_TYPE = "FMS 凭证";
        String FMS_VOUCHER_CREATE_SUB_TYPE = "创建凭证";
        String FMS_VOUCHER_CREATE_SUCCESS = "创建了凭证【{{#voucherId}}】";
        String FMS_VOUCHER_UPDATE_SUB_TYPE = "更新凭证";
        String FMS_VOUCHER_UPDATE_SUCCESS = "更新了凭证【{{#updateReqVO.id}}】";
        String FMS_VOUCHER_ATTACHMENT_UPDATE_SUB_TYPE = "更新凭证附件";
        String FMS_VOUCHER_ATTACHMENT_UPDATE_SUCCESS = "更新了凭证【{{#updateReqVO.id}}】的附件";
        String FMS_VOUCHER_DELETE_SUB_TYPE = "删除凭证";
        String FMS_VOUCHER_DELETE_SUCCESS = "删除了凭证【{{#voucher.id}}】";
        String FMS_VOUCHER_REVIEW_SUB_TYPE = "审核凭证";
        String FMS_VOUCHER_REVIEW_SUCCESS = "更新了凭证审核状态";
        String FMS_VOUCHER_TIDY_SUB_TYPE = "整理凭证";
        String FMS_VOUCHER_TIDY_SUCCESS = "整理了【{{#tidyReqVO.month}}】期间的凭证";
        String FMS_VOUCHER_MOVE_SUB_TYPE = "移动凭证";
        String FMS_VOUCHER_MOVE_SUCCESS = "将【{{#moveReqVO.month}}】期间的【{{#moveReqVO.sourceNumber}}】号凭证移动到【{{#moveReqVO.targetNumber}}】号之前";

        // ======================= FMS_VOUCHER_WORD 凭证字 =======================

        String FMS_VOUCHER_WORD_TYPE = "FMS 凭证字";
        String FMS_VOUCHER_WORD_CREATE_SUB_TYPE = "创建凭证字";
        String FMS_VOUCHER_WORD_CREATE_SUCCESS = "创建了凭证字【{{#createReqVO.name}}】";
        String FMS_VOUCHER_WORD_UPDATE_SUB_TYPE = "更新凭证字";
        String FMS_VOUCHER_WORD_UPDATE_SUCCESS = "更新了凭证字【{{#updateReqVO.name}}】";
        String FMS_VOUCHER_WORD_DELETE_SUB_TYPE = "删除凭证字";
        String FMS_VOUCHER_WORD_DELETE_SUCCESS = "删除了凭证字【{{#voucherWord.name}}】";

        // ======================= FMS_VOUCHER_TEMPLATE 凭证模板 =======================

        String FMS_VOUCHER_TEMPLATE_CATEGORY_TYPE = "FMS 凭证模板分类";
        String FMS_VOUCHER_TEMPLATE_CATEGORY_CREATE_SUB_TYPE = "创建凭证模板分类";
        String FMS_VOUCHER_TEMPLATE_CATEGORY_CREATE_SUCCESS = "创建了凭证模板分类【{{#createReqVO.name}}】";
        String FMS_VOUCHER_TEMPLATE_CATEGORY_UPDATE_SUB_TYPE = "更新凭证模板分类";
        String FMS_VOUCHER_TEMPLATE_CATEGORY_UPDATE_SUCCESS = "更新了凭证模板分类【{{#updateReqVO.name}}】";
        String FMS_VOUCHER_TEMPLATE_CATEGORY_DELETE_SUB_TYPE = "删除凭证模板分类";
        String FMS_VOUCHER_TEMPLATE_CATEGORY_DELETE_SUCCESS = "删除了凭证模板分类【{{#category.name}}】";

        String FMS_VOUCHER_TEMPLATE_TYPE = "FMS 凭证模板";
        String FMS_VOUCHER_TEMPLATE_CREATE_SUB_TYPE = "创建凭证模板";
        String FMS_VOUCHER_TEMPLATE_CREATE_SUCCESS = "创建了凭证模板【{{#createReqVO.name}}】";
        String FMS_VOUCHER_TEMPLATE_UPDATE_SUB_TYPE = "更新凭证模板";
        String FMS_VOUCHER_TEMPLATE_UPDATE_SUCCESS = "更新了凭证模板【{{#updateReqVO.name}}】";
        String FMS_VOUCHER_TEMPLATE_DELETE_SUB_TYPE = "删除凭证模板";
        String FMS_VOUCHER_TEMPLATE_DELETE_SUCCESS = "删除了凭证模板【{{#template.name}}】";

        // ======================= FMS_DIGEST 常用摘要 =======================

        String FMS_DIGEST_TYPE = "FMS 常用摘要";
        String FMS_DIGEST_CREATE_SUB_TYPE = "创建常用摘要";
        String FMS_DIGEST_CREATE_SUCCESS = "创建了常用摘要【{{#createReqVO.content}}】";
        String FMS_DIGEST_UPDATE_SUB_TYPE = "更新常用摘要";
        String FMS_DIGEST_UPDATE_SUCCESS = "更新了常用摘要【{{#updateReqVO.content}}】";
        String FMS_DIGEST_DELETE_SUB_TYPE = "删除常用摘要";
        String FMS_DIGEST_DELETE_SUCCESS = "删除了常用摘要【{{#digest.content}}】";

        // ======================= FMS_CURRENCY 币别 =======================

        String FMS_CURRENCY_TYPE = "FMS 币别";
        String FMS_CURRENCY_CREATE_SUB_TYPE = "创建币别";
        String FMS_CURRENCY_CREATE_SUCCESS = "创建了币别【{{#createReqVO.name}}】";
        String FMS_CURRENCY_UPDATE_SUB_TYPE = "更新币别";
        String FMS_CURRENCY_UPDATE_SUCCESS = "更新了币别【{{#updateReqVO.name}}】";
        String FMS_CURRENCY_DELETE_SUB_TYPE = "删除币别";
        String FMS_CURRENCY_DELETE_SUCCESS = "删除了币别【{{#currency.name}}】";

        // ======================= FMS_INITIAL_BALANCE 财务初始余额 =======================

        String FMS_INITIAL_BALANCE_TYPE = "FMS 财务初始余额";
        String FMS_INITIAL_BALANCE_SAVE_SUB_TYPE = "保存财务初始余额";
        String FMS_INITIAL_BALANCE_SAVE_SUCCESS =
                "保存了账套【{{#saveReqVO.accountSetId}}】的【{{#saveReqVO.balances.size()}}】项财务初始余额";
        String FMS_INITIAL_BALANCE_IMPORT_SUB_TYPE = "导入财务初始余额";
        String FMS_INITIAL_BALANCE_IMPORT_SUCCESS =
                "向账套【{{#accountSetId}}】导入了【{{#_ret}}】项财务初始余额";

        // ======================= FMS_CLOSING 结账 =======================

        String FMS_CLOSING_TYPE = "FMS 结账";
        String FMS_CLOSING_SCHEME_CREATE_SUB_TYPE = "创建结账方案";
        String FMS_CLOSING_SCHEME_CREATE_SUCCESS = "创建了结账方案【{{#createReqVO.name}}】";
        String FMS_CLOSING_SCHEME_UPDATE_SUB_TYPE = "更新结账方案";
        String FMS_CLOSING_SCHEME_UPDATE_SUCCESS = "更新了结账方案【{{#updateReqVO.name}}】";
        String FMS_CLOSING_SCHEME_DELETE_SUB_TYPE = "删除结账方案";
        String FMS_CLOSING_SCHEME_DELETE_SUCCESS = "删除了结账方案【{{#id}}】";
        String FMS_CLOSING_TEMPLATE_CREATE_SUB_TYPE = "创建结账模板";
        String FMS_CLOSING_TEMPLATE_CREATE_SUCCESS = "创建了结账模板【{{#createReqVO.name}}】";
        String FMS_CLOSING_TEMPLATE_UPDATE_SUB_TYPE = "更新结账模板";
        String FMS_CLOSING_TEMPLATE_UPDATE_SUCCESS = "更新了结账模板【{{#updateReqVO.name}}】";
        String FMS_CLOSING_TEMPLATE_DELETE_SUB_TYPE = "删除结账模板";
        String FMS_CLOSING_TEMPLATE_DELETE_SUCCESS = "删除了结账模板【{{#id}}】";
        String FMS_CLOSING_SETTINGS_UPDATE_SUB_TYPE = "更新结账设置";
        String FMS_CLOSING_SETTINGS_UPDATE_SUCCESS = "更新了账套【{{#saveReqVO.accountSetId}}】的结账设置";
        String FMS_CLOSING_SPECIAL_SETTINGS_UPDATE_SUCCESS =
                "更新了账套【{{#updateReqVO.accountSetId}}】的结账方案【{{#updateReqVO.id}}】设置";
        String FMS_CLOSING_VOUCHER_GENERATE_SUB_TYPE = "生成结转凭证";
        String FMS_CLOSING_PROFIT_LOSS_VOUCHER_GENERATE_SUCCESS =
                "生成了账套【{{#generateReqVO.accountSetId}}】{{#generateReqVO.month}}期间的结转损益凭证【{{#_ret}}】";
        String FMS_CLOSING_SCHEME_VOUCHER_GENERATE_SUCCESS =
                "生成了账套【{{#generateReqVO.accountSetId}}】{{#generateReqVO.month}}期间方案【{{#generateReqVO.id}}】的结转凭证【{{#_ret}}】";
        String FMS_CLOSING_VOUCHER_BATCH_GENERATE_SUCCESS =
                "为账套【{{#generateReqVO.accountSetId}}】{{#generateReqVO.month}}期间批量生成了【{{#_ret.size()}}】张结转凭证";
        String FMS_CLOSING_PERIOD_CLOSE_SUB_TYPE = "结账";
        String FMS_CLOSING_PERIOD_CLOSE_SUCCESS =
                "完成了账套【{{#queryReqVO.accountSetId}}】{{#queryReqVO.month}}期间结账";
        String FMS_CLOSING_PERIOD_CANCEL_SUB_TYPE = "反结账";
        String FMS_CLOSING_PERIOD_CANCEL_SUCCESS =
                "完成了账套【{{#queryReqVO.accountSetId}}】{{#queryReqVO.month}}期间反结账";

        // ======================= FMS_CASH_FLOW_STATEMENT 现金流量表 =======================

        String FMS_CASH_FLOW_STATEMENT_TYPE = "FMS 现金流量表";
        String FMS_CASH_FLOW_STATEMENT_UPDATE_SUB_TYPE = "调整现金流量表";
        String FMS_CASH_FLOW_STATEMENT_UPDATE_SUCCESS =
                "调整了账套【{{#updateReqVO.accountSetId}}】{{#updateReqVO.startMonth}} 至 {{#updateReqVO.endMonth}}的现金流量表";
        String FMS_CASH_FLOW_ADJUSTMENT_UPDATE_SUB_TYPE = "调整现金流量辅助数据";
        String FMS_CASH_FLOW_ADJUSTMENT_UPDATE_SUCCESS =
                "调整了账套【{{#updateReqVO.accountSetId}}】的【{{#updateReqVO.items.size()}}】项现金流量辅助数据";
        String FMS_CASH_FLOW_ADJUSTMENT_FORMULA_UPDATE_SUB_TYPE = "更新现金流量辅助公式";
        String FMS_CASH_FLOW_ADJUSTMENT_FORMULA_UPDATE_SUCCESS =
                "更新了账套【{{#updateReqVO.accountSetId}}】的现金流量辅助公式【{{#updateReqVO.id}}】";
}
