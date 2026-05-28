package com.example.demo.jws_session12_bai1.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class LoggingAspect {

    private static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class);

    @Before("within(com.example.demo.jws_session12_bai1.controller..*)")
    public void logControllerMethodCall(JoinPoint joinPoint) {
        logger.info("Controller method called: {} with args: {}",
                joinPoint.getSignature().getName(),
                Arrays.toString(joinPoint.getArgs()));
    }

    @AfterReturning(
            pointcut = "within(com.example.demo.jws_session12_bai1.service..*)",
            returning = "result"
    )
    public void logServiceMethodResult(JoinPoint joinPoint, Object result) {
        logger.info("Service method returned: {} with result: {}",
                joinPoint.getSignature().getName(),
                result);
    }

    @Around("within(com.example.demo.jws_session12_bai1.controller..*)")
    public Object measureControllerExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();
        try {
            return joinPoint.proceed();
        } finally {
            long executionTime = System.currentTimeMillis() - startTime;
            logger.info("Controller method executed: {} in {} ms",
                    joinPoint.getSignature().getName(),
                    executionTime);
        }
    }
}
