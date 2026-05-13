package com.example.demo;

public class Vodaphone extends Sim {
    @Override
    public void calling(){
        System.out.println("calling using vodaphone mobile");
    }

    @Override
    public void data(){
        System.out.println("browsing inter net using vodaphone sim");
    }
}
