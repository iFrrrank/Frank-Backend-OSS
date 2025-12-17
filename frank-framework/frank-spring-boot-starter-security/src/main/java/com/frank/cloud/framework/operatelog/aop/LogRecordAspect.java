package com.frank.cloud.framework.operatelog.aop;

import com.mzt.logapi.starter.annotation.LogRecord;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class LogRecordAspect {

    public static long duration;

    @Around("@annotation(logRecord)")
    public Object logExecutionTime(ProceedingJoinPoint joinPoint, LogRecord logRecord) throws Throwable {
        long startTime = System.currentTimeMillis();
        try {
            return joinPoint.proceed();
        } finally {
            long endTime = System.currentTimeMillis();
            duration = endTime - startTime;
        }
    }
}
