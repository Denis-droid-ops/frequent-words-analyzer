package com.kuznetsov.frequentwordsanalyzer.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class TimingAspect {

    @Around("execution(* com.kuznetsov.frequentwordsanalyzer.service.impl.MultiThreadWordFrequencyProcessor.process(..))")
    public Object measureTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();
        Object result = joinPoint.proceed();
        long end = System.currentTimeMillis();
        System.out.println("Время выполнения анализа: " + (end - start) + " мс");
        return result;
    }
}
