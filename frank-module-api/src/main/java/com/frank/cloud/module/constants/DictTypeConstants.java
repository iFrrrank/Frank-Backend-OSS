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

    // Mall：product 字典类型的枚举类
    /**
     * 商品 SPU 状态
     */
    String PRODUCT_SPU_STATUS = "product_spu_status";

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
}
