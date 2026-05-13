package com.example.demo;


public class Test {
    int id;
    String name;
    Sim sim;

    Sim getSim() {
        return this.sim;
    }
    String getName() {
        return this.name;
    }
    int getId() {
        return this.id;
    }
    public Test(String name, int id, Sim sim) {
        this.name = name;
        this.id = id;
        this.sim = sim;
    }
    public Test() {
    }

    public static void main(String[] args) {
        Sim sim = new Sim();
        sim.setId(1234);
        sim.setName("abcd");

        Test test1 = new Test("sai", 123564, sim);
        Test test2 = new Test("sai", 1456398, sim);

        System.out.println(test1.getId() + test2.getId());
        System.out.println(test1.getSim().getid());
    }
}