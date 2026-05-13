package com.example.demo.spring;

public class Vodaphone implements Sim {

    @Override
    public void calling() {
        System.out.println("caolling using vodaphone mobile");
    }

    @Override
    public void data() {
        System.out.println("brousing internet using vodaphone sim");

    }
}
