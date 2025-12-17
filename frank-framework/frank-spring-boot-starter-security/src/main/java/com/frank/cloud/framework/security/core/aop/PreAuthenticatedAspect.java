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

    @Around(value = "@annotation(preAuthenticated)")
    public Object around(ProceedingJoinPoint joinPoint, PreAuthenticated preAuthenticated) throws Throwable {
        if (SecurityFrameworkUtils.getLoginUser() == null) {
            throw exception(UNAUTHORIZED);
        }
        return joinPoint.proceed();
    }
}
