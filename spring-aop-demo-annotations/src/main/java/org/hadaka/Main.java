package org.hadaka;

import org.hadaka.service.AccountService;
import org.hadaka.service.AccountServiceImp;
import org.hadaka.service.AccountServiceInterface;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext("org.hadaka");

        // this will use spring cjlib proxy, cuz of our target do not use interface
//        var accountProxy =  context.getBean(AccountService.class);

        // this will use jdk proxy, cuz of our target uses interface
        var accountProxy =  context.getBean(AccountServiceInterface.class);

        IO.println(accountProxy.getClass());
        accountProxy.getAccountById(1);// get from db first
        accountProxy.getAccountById(1);// get from cache

    }
}
