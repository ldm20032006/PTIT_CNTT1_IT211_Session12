package com.example.demo.jws_session12_bai4.aspect;

import com.example.demo.jws_session12_bai4.exception.StudentNotFoundException;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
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

    @Before("within(com.example.demo.jws_session12_bai4.controller..*)")
    public void logControllerEntry(JoinPoint joinPoint) {
        logger.info("Entering controller method: {} with args: {}",
                joinPoint.getSignature().toShortString(),
                Arrays.toString(joinPoint.getArgs()));
    }

    @Around("within(com.example.demo.jws_session12_bai4.controller..*)")
    public Object measureControllerExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();
        try {
            return joinPoint.proceed();
        } finally {
            long duration = System.currentTimeMillis() - startTime;
            logger.info("Controller method {} executed in {} ms",
                    joinPoint.getSignature().toShortString(),
                    duration);
        }
    }

    @AfterThrowing(
            pointcut = "within(com.example.demo.jws_session12_bai4.service..*)",
            throwing = "exception"
    )
    public void logServiceException(JoinPoint joinPoint, Throwable exception) {
        if (exception instanceof StudentNotFoundException) {
            logger.warn("Service method {} threw StudentNotFoundException: {}",
                    joinPoint.getSignature().toShortString(),
                    exception.getMessage());
            return;
        }

        logger.error("Service method {} threw exception: {}",
                joinPoint.getSignature().toShortString(),
                exception.getMessage(),
                exception);
    }
}
