package com.frank.cloud.framework.operatelog.core.service;

import com.frank.cloud.module.api.OperateLogApi;
import com.mzt.logapi.beans.LogRecord;
import com.mzt.logapi.service.ILogRecordService;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

/**
 * 操作日志 ILogRecordService 实现类
 * 基于 {@link OperateLogApi} 实现，记录操作日志
 */
@Slf4j
public class LogRecordServiceImpl implements ILogRecordService {


    // @Resource
    // private OperateLogApi operateLogApi;

    @Override
    public void record(LogRecord logRecord) {
        // 1. 补全通用字段
        // OperateLogCreateReqDTO reqDTO = new OperateLogCreateReqDTO();
        // // 获取 Request 对象
        // HttpServletRequest request = ServletUtils.getRequest();
        // if (request == null) {
        //     return;
        // }
        // reqDTO.setTraceId(TracerUtils.getTraceId());
        // // 补充用户信息
        // fillUserFields(reqDTO);
        // // 补全模块信息
        // fillModuleFields(reqDTO, logRecord);
        // // 补全请求信息
        // try {
        //     fillRequestFields(reqDTO, request, LocalDateTime.now(), null);
        // } catch (Exception ex) {
        //     fillRequestFields(reqDTO, request, LocalDateTime.now(), ex);
        //     throw ex;
        // }
        // // 2. 异步记录日志
        // operateLogApi.createOperateLog(reqDTO);
    }

    @Override
    public List<LogRecord> queryLog(String bizNo, String type) {
        throw new UnsupportedOperationException("使用 OperateLogApi 进行操作日志的查询");
    }

    @Override
    public List<LogRecord> queryLogByBizNo(String bizNo, String type, String subType) {
        throw new UnsupportedOperationException("使用 OperateLogApi 进行操作日志的查询");
    }

    // private static void fillUserFields(OperateLogCreateReqDTO reqDTO) {
    //     // 使用 SecurityFrameworkUtils。因为要考虑，rpc、mq、job，它其实不是 web；
    //     LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();
    //     if (loginUser == null) {
    //         return;
    //     }
    //     reqDTO.setUserId(loginUser.getId());
    //     reqDTO.setUserType(loginUser.getUserType());
    // }

    // public static void fillModuleFields(OperateLogCreateReqDTO reqDTO, LogRecord logRecord) {
    //     // 大模块类型，例如：CRM 客户
    //     reqDTO.setType(logRecord.getType());
    //     // 操作名称，例如：转移客户
    //     reqDTO.setSubType(logRecord.getSubType());
    //     // 业务编号，例如：客户编号
    //     reqDTO.setBizId(Long.parseLong(logRecord.getBizNo()));
    //     // 操作内容，例如：修改编号为 1 的用户信息，将性别从男改成女，将姓名从Frank改成Steven。
    //     reqDTO.setAction(logRecord.getAction());
    //     // 拓展字段，有些复杂的业务，需要记录一些字段（JSON 格式），例如说，记录订单编号，{ orderId: "1"}
    //     reqDTO.setExtra(logRecord.getExtra());
    // }

    /**
     * 补全请求信息
     *
     * @param reqDTO    操作日志 DTO
     * @param request   请求
     * @param beginTime 开始时间
     * @param ex        异常
     */
    // private static void fillRequestFields(OperateLogCreateReqDTO reqDTO, HttpServletRequest request, LocalDateTime beginTime,
    //                                       Exception ex) {
    //     reqDTO.setRequestMethod(request.getMethod());
    //     reqDTO.setRequestUrl(request.getRequestURI());
    //     reqDTO.setUserIp(ServletUtils.getClientIP(request));
    //     reqDTO.setUserAgent(ServletUtils.getUserAgent(request));
    //     reqDTO.setOperateType(parseOperateLogType(request).getType());
    //
    //     HandlerMethod handlerMethod = (HandlerMethod) request.getAttribute(ATTRIBUTE_HANDLER_METHOD);
    //     if (handlerMethod != null) {
    //         String requestMethod = handlerMethod.getMethod().toString();
    //         reqDTO.setJavaMethod(requestMethod);
    //     }
    //
    //     Map<String, String> queryString = ServletUtils.getParamMap(request);
    //     // 获取请求体（Json字符串格式）
    //     String requestBody = ServletUtils.isJsonRequest(request) ? ServletUtils.getBody(request) : null;
    //     // 过滤敏感字段
    //     Map<String, Object> requestParams = MapUtil.<String, Object>builder()
    //             .put("query", sanitizeMap(queryString, SANITIZE_KEYS))
    //             .put("body", sanitizeJson(requestBody, SANITIZE_KEYS)).build();
    //     reqDTO.setJavaMethodArgs(toJsonString(requestParams));
    //
    //     // 设置访问结果
    //     CommonResult<?> result = WebFrameworkUtils.getCommonResult(request);
    //     if (result != null) {
    //         reqDTO.setResultCode(result.getCode()).setResultMsg(result.getMsg());
    //     } else if (ex != null) {
    //         reqDTO.setResultCode(GlobalErrorCodeConstants.INTERNAL_SERVER_ERROR.getCode())
    //                 .setResultMsg(ExceptionUtil.getRootCauseMessage(ex));
    //     } else {
    //         reqDTO.setResultCode(GlobalErrorCodeConstants.SUCCESS.getCode()).setResultMsg("");
    //     }
    //
    //     // 持续时间
    //     reqDTO.setDuration((int) LocalDateTimeUtil.between(beginTime, LocalDateTime.now(), ChronoUnit.MILLIS));
    // }
}