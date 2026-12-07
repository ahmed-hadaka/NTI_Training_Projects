package org.hadaka.advices;

import org.aopalliance.intercept.MethodInterceptor;
import org.aopalliance.intercept.MethodInvocation;

public class LoggingAroundAdvice implements MethodInterceptor {
    @Override
    public Object invoke(MethodInvocation invocation) throws Throwable {
        long start = System.currentTimeMillis();
        IO.println("In Around, Before method ");
        try {
            return invocation.proceed();
        }catch (Exception ex){
            ex.printStackTrace();
        }finally {
            IO.println("In Around, After method "+
                    " takes "+(System.currentTimeMillis()-start)+" ms");
        }
        return null;
    }
}
