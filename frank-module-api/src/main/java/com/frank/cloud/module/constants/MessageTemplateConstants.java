package com.frank.cloud.module.constants;

/**
 * 通知模板枚举类
 */
public interface MessageTemplateConstants {

    /**
     * 小程序订阅消息模版
     */
    String COMBINATION_SUCCESS = "拼团结果通知";

    String WXA_ORDER_DELIVERY = "订单发货通知";

    String WXA_WALLET_RECHARGER_PAID = "充值成功通知";

    /**
     * 短信模版编号
     */
    String SMS_ORDER_DELIVERY = "order_delivery";

    /**
     * 站内信模板
     */
    // 招聘面试安排通知
    String RECRUIT_INTERVIEW_ARRANGED = "hrm_recruit_interview_arranged";
    // 员工端开通通知
    String EMPLOYEE_OPENED = "hrm_employee_opened";
    // 填写员工档案通知
    String EMPLOYEE_ARCHIVE_FILL = "hrm_employee_archive_fill";
    // 月度社保表生成通知
    String INSURANCE_MONTH_RECORD_CREATED = "hrm_insurance_month_record_created";
    // 绩效待办通知
    String PERFORMANCE_TASK_PENDING = "hrm_performance_task_pending";
    // 绩效处理结果通知
    String PERFORMANCE_PROCESS_RESULT = "hrm_performance_process_result";
    // 工资条发放通知
    String SALARY_SLIP_SENT = "hrm_salary_slip_sent";
}
