package com.frank.cloud.module.constants;

/**
 * 字典类型的枚举类
 */
public interface DictTypeConstants {

    // System 字典类型的枚举类
    /**
     * 用户类型
     */
    String USER_TYPE = "user_type";

    /**
     * 系统状态
     */
    String COMMON_STATUS = "common_status";

    /**
     * 用户性别
     */
    String USER_SEX = "system_user_sex";

    /**
     * 数据范围
     */
    String DATA_SCOPE = "system_data_scope";

    /**
     * 登录日志的类型
     */
    String LOGIN_TYPE = "system_login_type";

    /**
     * 登录结果
     */
    String LOGIN_RESULT = "system_login_result";

    /**
     * 错误码的类型枚举
     */
    String ERROR_CODE_TYPE = "system_error_code_type";

    // Pay 字典类型的枚举类
    /**
     * 短信渠道编码
     */
    String SMS_CHANNEL_CODE = "system_sms_channel_code";

    /**
     * 短信模板类型
     */
    String SMS_TEMPLATE_TYPE = "system_sms_template_type";

    /**
     * 短信发送状态
     */
    String SMS_SEND_STATUS = "system_sms_send_status";

    /**
     * 短信接收状态
     */
    String SMS_RECEIVE_STATUS = "system_sms_receive_status";

    /**
     * 支付渠道编码
     */
    String CHANNEL_CODE = "pay_channel_code";

    /**
     * 支付渠道
     */
    String ORDER_STATUS = "pay_order_status";

    /**
     * 退款状态
     */
    String REFUND_STATUS = "pay_order_status";

    /**
     * 回调状态
     */
    String NOTIFY_STATUS = "pay_notify_status";

    /**
     * 转账状态
     */
    String TRANSFER_STATUS = "pay_transfer_status";

    // Infra 字典类型的枚举类
    /**
     * 定时任务状态的枚举
     */
    String JOB_STATUS = "infra_job_status";

    /**
     * 定时任务日志状态的枚举
     */
    String JOB_LOG_STATUS = "infra_job_log_status";

    /**
     * API 错误日志的处理状态的枚举
     */
    String API_ERROR_LOG_PROCESS_STATUS = "infra_api_error_log_process_status";

    /**
     * 参数配置类型
     */
    String CONFIG_TYPE = "infra_config_type";

    /**
     * Boolean 是否类型
     */
    String BOOLEAN_STRING = "infra_boolean_string";

    /**
     * 操作类型
     */
    String OPERATE_TYPE = "infra_operate_type";

    // Mall：product / trade 字典类型的枚举类
    /**
     * 商品 SPU 状态
     */
    String PRODUCT_SPU_STATUS = "product_spu_status";

    /**
     * 佣金记录状态
     */
    String BROKERAGE_RECORD_STATUS = "brokerage_record_status";

    /**
     * 佣金提现类型
     */
    String BROKERAGE_WITHDRAW_TYPE = "brokerage_withdraw_type";

    /**
     * 佣金提现状态
     */
    String BROKERAGE_WITHDRAW_STATUS = "brokerage_withdraw_status";

    // BPM 字典类型的枚举类
    /**
     * 流程评论类型
     */
    String COMMENT_TYPE = "bpm_comment_type";

    // CRM 字典类型的枚举类
    /**
     * CRM 客户所属行业
     */
    String CRM_CUSTOMER_INDUSTRY = "crm_customer_industry";

    /**
     * CRM 客户等级
     */
    String CRM_CUSTOMER_LEVEL = "crm_customer_level";

    /**
     * CRM 客户来源
     */
    String CRM_CUSTOMER_SOURCE = "crm_customer_source";

    /**
     * CRM 审批状态
     */
    String CRM_AUDIT_STATUS = "crm_audit_status";

    /**
     * CRM 产品单位
     */
    String CRM_PRODUCT_UNIT = "crm_product_unit";

    /**
     * CRM 产品状态
     */
    String CRM_PRODUCT_STATUS = "crm_product_status";

    /**
     * CRM 跟进方式
     */
    String CRM_FOLLOW_UP_TYPE = "crm_follow_up_type";

    /**
     * CRM 回款方式
     */
    String CRM_RECEIVABLE_RETURN_TYPE = "crm_receivable_return_type";

    // ERP 字典类型的枚举类
    /**
     * ERP 审核状态
     */
    String AUDIT_STATUS = "erp_audit_status";

    /**
     * ERP 库存明细的业务类型
     */
    String STOCK_RECORD_BIZ_TYPE = "erp_stock_record_biz_type";

    // Member 字典类型的枚举类
    /**
     * 会员经验记录 - 业务类型
     */
    String MEMBER_EXPERIENCE_BIZ_TYPE = "member_experience_biz_type";

    // HRM
    String HRM_EMPLOYEE_ENTRY_STATUS = "hrm_employee_entry_status"; // 员工入职状态
    String HRM_EMPLOYEE_STATUS = "hrm_employee_status"; // 员工状态
    String HRM_EMPLOYEE_TYPE = "hrm_employee_type"; // 聘用形式
    String HRM_EMPLOYEE_EDUCATION = "hrm_employee_education"; // 员工学历
    String HRM_EMPLOYEE_ID_TYPE = "hrm_employee_id_type"; // 员工证件类型
    String HRM_RECRUIT_POST_STATUS = "hrm_recruit_post_status"; // 招聘职位状态
    String HRM_RECRUIT_JOB_NATURE = "hrm_recruit_job_nature"; // 工作性质
    String HRM_RECRUIT_WORK_TIME = "hrm_recruit_work_time"; // 工作经验
    String HRM_RECRUIT_POST_EDUCATION = "hrm_recruit_post_education"; // 职位学历要求
    String HRM_RECRUIT_SALARY_UNIT = "hrm_recruit_salary_unit"; // 薪资单位
    String HRM_RECRUIT_EMERGENCY_LEVEL = "hrm_recruit_emergency_level"; // 紧急程度
    String HRM_RECRUIT_CANDIDATE_STATUS = "hrm_recruit_candidate_status"; // 候选人状态
    String HRM_RECRUIT_CANDIDATE_EDUCATION = "hrm_recruit_candidate_education"; // 候选人学历
    String HRM_RECRUIT_INTERVIEW_TYPE = "hrm_recruit_interview_type"; // 面试方式
    String HRM_RECRUIT_INTERVIEW_RESULT = "hrm_recruit_interview_result"; // 面试结果
    String HRM_ATTENDANCE_CLOCK_TYPE = "hrm_attendance_clock_type"; // 打卡类型
    String HRM_ATTENDANCE_CLOCK_SOURCE = "hrm_attendance_clock_source"; // 打卡来源
    String HRM_ATTENDANCE_CLOCK_STATUS = "hrm_attendance_clock_status"; // 打卡状态
    String HRM_ATTENDANCE_HOLIDAY_TYPE = "hrm_attendance_holiday_type"; // 考勤节假日类型
    String HRM_ATTENDANCE_LEAVE_TYPE = "hrm_attendance_leave_type"; // 考勤请假类型
    String HRM_ATTENDANCE_YES_NO = "hrm_attendance_yes_no"; // 考勤是否
    String HRM_SALARY_CHANGE_REASON = "hrm_salary_change_reason"; // 调薪原因
    String HRM_SALARY_CHANGE_TYPE = "hrm_salary_change_type"; // 薪资档案状态
    String HRM_SALARY_CHANGE_RECORD_STATUS = "hrm_salary_change_record_status"; // 定薪调薪记录状态
    String HRM_SALARY_MONTH_STATUS = "hrm_salary_month_status"; // 月度工资表状态
    String HRM_SALARY_TAX_TYPE = "hrm_salary_tax_type"; // 计税类型
    String HRM_SALARY_OPTION_TYPE = "hrm_salary_option_type"; // 薪资项类型
    String HRM_SALARY_SLIP_READ_STATUS = "hrm_salary_slip_read_status"; // 工资条阅读状态
    String HRM_SALARY_YES_NO = "hrm_salary_yes_no"; // 薪资是否
    String HRM_INSURANCE_SCHEME_TYPE = "hrm_insurance_scheme_type"; // 社保方案类型
    String HRM_INSURANCE_PROJECT_TYPE = "hrm_insurance_project_type"; // 社保项目类型
    String HRM_INSURANCE_MONTH_STATUS = "hrm_insurance_month_status"; // 社保表状态
    String HRM_INSURANCE_EMP_STATUS = "hrm_insurance_emp_status"; // 参保状态
    String HRM_PERFORMANCE_PLAN_STATUS = "hrm_performance_plan_status"; // 绩效计划状态
    String HRM_PERFORMANCE_STAGE_STATUS = "hrm_performance_stage_status"; // 绩效阶段状态
    String HRM_PERFORMANCE_APPEAL_STATUS = "hrm_performance_appeal_status"; // 绩效申诉状态
    String HRM_PERFORMANCE_SCORE_CALCULATION = "hrm_performance_score_calculation"; // 绩效计分方式
    String HRM_PERFORMANCE_UPPER_LIMIT_TYPE = "hrm_performance_upper_limit_type"; // 绩效上限类型
    String HRM_PERFORMANCE_YES_NO = "hrm_performance_yes_no"; // 绩效是否

    // ========== FMS 财务管理模块 ==========
    String ACCOUNT_USER_LEVEL = "fms_account_user_level"; // 账套用户权限级别
    String SUBJECT_CATEGORY = "fms_subject_category"; // 科目类别
    String SUBJECT_TYPE = "fms_subject_type"; // 科目类型
    String AUXILIARY_TYPE = "fms_auxiliary_type"; // 辅助核算类别
    String DEBIT_CREDIT_DIRECTION = "fms_debit_credit_direction"; // 借贷方向
    String VOUCHER_STATUS = "fms_voucher_status"; // 凭证状态
    String VOUCHER_TIDY_TYPE = "fms_voucher_tidy_type"; // 凭证整理方式
    String FINANCE_INDICATOR_TYPE = "fms_finance_indicator_type"; // 财务指标取数报表类型
    String FORMULA_RULE = "fms_formula_rule"; // 报表公式取数规则
    String REPORT_TYPE = "fms_report_type"; // 财务报表类型
    String REPORT_PERIOD_TYPE = "fms_report_period_type"; // 财务报表期间类型
    String LEDGER_BALANCE_MODE = "fms_ledger_balance_mode"; // 账簿余额方向模式
    String ACCOUNTING_STANDARD = "fms_accounting_standard"; // 会计制度
    String CLOSING_TYPE = "fms_closing_type"; // 结账方案类型
    String CLOSING_TIME_TYPE = "fms_closing_time_type"; // 结账取数期间
    String CLOSING_VOUCHER_TYPE = "fms_closing_voucher_type"; // 结账凭证类型
    String CLOSING_TEMPLATE_CATEGORY = "fms_closing_template_category"; // 结账模板分类
}
