package com.rikkei.bai4.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class LoggingAspect {

    private static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class);

    @Before("execution(* com.rikkei.bai4.controller.*.*(..))")
    public void logBeforeController(JoinPoint joinPoint) {
        logger.info("AOP @Before - Method: " + joinPoint.getSignature().getName() + ", Args: " + Arrays.toString(joinPoint.getArgs()));
    }

    @AfterThrowing(pointcut = "execution(* com.rikkei.bai4.service.*.*(..))", throwing = "ex")
    public void logAfterThrowingService(JoinPoint joinPoint, Throwable ex) {
        logger.warn("AOP @AfterThrowing - Exception in method: " + joinPoint.getSignature().getName() + ", Message: " + ex.getMessage());
    }

    @Around("execution(* com.rikkei.bai4.controller.*.*(..))")
    public Object logExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();
        Object proceed = joinPoint.proceed();
        long executionTime = System.currentTimeMillis() - start;
        logger.info("AOP @Around - " + joinPoint.getSignature().getName() + " executed in " + executionTime + "ms");
        return proceed;
    }
}
