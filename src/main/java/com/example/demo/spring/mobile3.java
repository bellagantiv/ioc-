package com.example.demo.spring;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class mobile3 {
    public static void main(String[] args) {
        ApplicationContext context  = new ClassPathXmlApplicationContext("beans.xml");
        System.out.println("Conflig loadeed");
       Airtel air = (Airtel) context.getBean("airtel", Airtel.class);
       air.calling();
       air.data();
    }
}
