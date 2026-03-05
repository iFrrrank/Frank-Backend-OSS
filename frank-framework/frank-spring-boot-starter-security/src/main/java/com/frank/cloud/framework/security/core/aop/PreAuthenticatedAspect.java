package com.frank.cloud.framework.security.core.aop;

import com.frank.cloud.framework.security.core.annotations.PreAuthenticated;
import com.frank.cloud.framework.security.core.util.SecurityFrameworkUtils;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;

import static com.frank.cloud.framework.common.exception.enums.GlobalErrorCodeConstants.UNAUTHORIZED;
import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;

@Slf4j
@Aspect
public class PreAuthenticatedAspect {

    /**
     * AOP切面：提供一种基于“注解”的、方法级别的登录校验机制
     *
     * @param joinPoint 拦截切点
     * @param preAuthenticated 标记注解
     * @return AOP 切面
     * @throws Throwable 异常
     */
    @Around(value = "@annotation(preAuthenticated)")
    public Object around(ProceedingJoinPoint joinPoint, PreAuthenticated preAuthenticated) throws Throwable {
        // 获取当前登录用户
        if (SecurityFrameworkUtils.getLoginUser() == null) {
            // 如果未登录，直接抛出业务异常 (401)
            throw exception(UNAUTHORIZED);
        }
        // 如果已登录，放行请求，继续执行 Controller 里的业务代码
        return joinPoint.proceed();
    }
}
