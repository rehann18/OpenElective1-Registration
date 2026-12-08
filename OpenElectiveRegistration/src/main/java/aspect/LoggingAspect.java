package com.oe.registration.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class LoggingAspect {

    // Pointcut for all methods in RegistrationService
    @Pointcut("execution(* com.oe.registration.service.RegistrationService.*(..))")
    public void registrationServiceMethods() {}

    // Pointcut for UserService authentication
    @Pointcut("execution(* com.oe.registration.service.UserService.authenticate(..))")
    public void authenticationMethod() {}

    @Before("registrationServiceMethods() || authenticationMethod()")
    public void logBeforeMethod(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().toShortString();
        Object[] args = joinPoint.getArgs();
        System.out.println("[AOP AUDIT LOG - BEFORE] Executing: " + methodName + " with arguments: " + Arrays.toString(args));
    }

    @AfterReturning(pointcut = "registrationServiceMethods() || authenticationMethod()", returning = "result")
    public void logAfterSuccessfulMethod(JoinPoint joinPoint, Object result) {
        String methodName = joinPoint.getSignature().toShortString();
        System.out.println("[AOP AUDIT LOG - AFTER SUCCESS] Finished: " + methodName + " | Result: " + result);
    }
}