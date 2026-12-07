package org.hadaka.advices;

import org.springframework.aop.ThrowsAdvice;

import java.lang.reflect.Method;

public class LoggingWhenThrowingAdvice implements ThrowsAdvice {

    public void afterThrowing(Method method, Object[] args, Object target,
                              Exception ex){
        IO.println("After throwing in method: "+method.getName());
    }
}
