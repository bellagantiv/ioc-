package com.example.demo;

public class Sim {

    int id ;
    String name;

    public Sim (String name, int id){
        this.name = name;
        this.id = id;
    }
    public Sim(){

    }

    public void print() {
        System.out.println(id + name );
    }
    void setName(String name){
        this.name = name;
    }
     String getname(){
        return this.name;
     }

    void setId(int id){
        this.id = id;
    }

    int getid(){
        return  this.id;
    }


    void calling() {

    }

    void data() {

    }
//    public static void main(String[] args){
//        Sim sim1 = new Sim();
//        sim1.setId(123);
//
//        System.out.println( sim1.getid());
//
//        Sim sim2 = new Sim();
//        sim2.setName("vikas");
//        sim2.setId(123465);
//
//        System.out.println(sim2.getname() +("  ") +  sim2.getid());
//
//        sim1.print();
//        sim2.print();
//
//        Sim sim3 = new Sim("sai",15236 );
//        sim3.print();
//
//    }


}


