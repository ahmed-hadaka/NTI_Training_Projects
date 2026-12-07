package org.hadaka;

import org.hadaka.advices.LoggingAfterReturnAdvice;
import org.hadaka.advices.LoggingAroundAdvice;
import org.hadaka.advices.LoggingBeforeAdvice;
import org.hadaka.advices.LoggingWhenThrowingAdvice;
import org.springframework.aop.Advisor;
import org.springframework.aop.framework.ProxyFactory;
import org.springframework.aop.support.DefaultPointcutAdvisor;
import org.springframework.aop.support.NameMatchMethodPointcut;

import java.lang.reflect.Proxy;

//T
public class Main {
    static void main() {
        AccountServiceInterface target = new AccountServiceImp();

        NameMatchMethodPointcut pointcut = new NameMatchMethodPointcut();
        pointcut.setMappedName("throwableMethod"); // only applies to withdraw()

        Advisor advisor = new DefaultPointcutAdvisor(pointcut, new LoggingBeforeAdvice());

        ProxyFactory proxyFactory = new ProxyFactory(target);

//        proxyFactory.addAdvice(new LoggingBeforeAdvice());
//        proxyFactory.addAdvice(new LoggingAfterReturnAdvice());
        proxyFactory.addAdvice(new LoggingWhenThrowingAdvice());
//        proxyFactory.addAdvice(new LoggingAroundAdvice());
        proxyFactory.addAdvisor(advisor);

        var accountProxy = (AccountServiceInterface) proxyFactory.getProxy();

        accountProxy.withdrew(300.8);

        // lab 1
//        AccountServiceInterface target = new AccountServiceImp();
//
//        AccountServiceInterface proxy = (AccountServiceInterface) Proxy.newProxyInstance(
//                AccountServiceInterface.class.getClassLoader(),
//                new Class[]{AccountServiceInterface.class},
//                new LoggingHandler(target)
//        );
//
//        proxy.withdrew( 50.0);

    }
}
