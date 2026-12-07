package org.hadaka.aspects;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;

@Aspect
@Component
public class AspectsImps {

    private ConcurrentHashMap<Integer, String> cacheMap = new ConcurrentHashMap<>();

//    @Before("execution(* org.hadaka.service.AccountServiceImp.*(..))")
//    public void logBefore(JoinPoint jp) {
//        System.out.println("BEFORE (always runs): " + jp.getSignature());
//    }

//
//    @After("execution(* org.hadaka.service.AccountServiceImp.*(..))")
//    public void logAfter(JoinPoint jp) {
//        System.out.println("AFTER (always runs): " + jp.getSignature());
//    }
//
//    @AfterReturning(
//            pointcut = "execution(* org.hadaka.service.AccountServiceImp.*(..))",
//            returning = "result"
//    )
//    public void logSuccess(JoinPoint jp, Object result) {
//        System.out.println("SUCCESS: " + jp.getSignature() + " returned " +
//                result);
//    }
//
//    @AfterThrowing(
//            pointcut = "execution(* org.hadaka.service.AccountServiceImp.*(..))",
//            throwing = "ex"
//    )
//    public void logFailure(JoinPoint jp, Exception ex) {
//        System.out.println("ERROR in " + jp.getSignature() + ": " +
//                ex.getMessage());
//    }

    // task1 : two aspects in the same methods, see!
    // observation : the main core logic will run once
//    @Around("execution(* org.hadaka.service.AccountServiceImp.*(..))")
//    @Order(1)
//    public Object logAround1(ProceedingJoinPoint pjp) throws Throwable {
//        long start = System.currentTimeMillis();
//        System.out.println("START: " + pjp.getSignature());
//
//        Object result = pjp.proceed();
//
//        System.out.println("END: " + pjp.getSignature() +
//                " took " + (System.currentTimeMillis() - start) + "ms");
//        return result;
//    }
//
//    @Around("execution(* org.hadaka.service.AccountServiceImp.withdrew(..))")
//    @Order(2)
//    public Object logAround2(ProceedingJoinPoint pjp) throws Throwable {
//        long start = System.currentTimeMillis();
//        System.out.println("START2: " + pjp.getSignature());
//
//        Object result = pjp.proceed();
//
//        System.out.println("END2: " + pjp.getSignature() +
//                " took " + (System.currentTimeMillis() - start) + "ms");
//        return result;
//    }

    // task2 : point cut on a custom annotated method
    // observation : runs well as expected
    @Around("@annotation(org.hadaka.customAnnotation.Cachable)")
    public String cache(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        int id = (int) proceedingJoinPoint.getArgs()[0];
        if(cacheMap.containsKey(id)){
            IO.println("Getting from the cache: ");
            return cacheMap.get(id);
        }
        String res =(String) proceedingJoinPoint.proceed();
        cacheMap.put(id, res);
        IO.println("Getting from the DB: ");
        return res;
    }

    // task3: two classes implement the same interface
    // observation: fails if you don't specify a primary implementation

    // task4: Apply
}
