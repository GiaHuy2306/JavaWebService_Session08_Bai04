package com.ex04.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ExceptionLoggingAspect {

    @AfterThrowing(
            pointcut = """
            execution(* com.ex04.service..*(..))
        """,
            throwing = "ex"
    )
    public void logException(
            JoinPoint joinPoint,
            Exception ex) {

        String className =
                joinPoint.getTarget()
                        .getClass()
                        .getSimpleName();

        String methodName =
                joinPoint.getSignature()
                        .getName();

        System.out.println(
                "[ERROR] Class: "
                        + className
                        + " | Method: "
                        + methodName
                        + " | Message: "
                        + ex.getMessage()
        );
    }
}