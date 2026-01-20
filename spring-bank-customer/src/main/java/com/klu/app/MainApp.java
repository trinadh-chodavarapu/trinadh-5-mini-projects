package com.klu.app;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import com.klu.model.Customer;

public class MainApp {

    public static void main(String[] args) {

        // load XML
        ApplicationContext ctx =
            new ClassPathXmlApplicationContext("applicationContext.xml");

        // get beans
        Customer c1 = (Customer) ctx.getBean("cust1");
        Customer c2 = (Customer) ctx.getBean("cust2");

        // print details
        c1.print();
        c2.print();
    }
}
