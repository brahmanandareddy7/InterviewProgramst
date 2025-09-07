package com.coding.opps.Abstraction;

public class Abstractionimpls {
    public static void main(String[] args) {
        AbstractionEx  ab=new SaygreetingwithAbstraction();
        System.out.println(ab.greeting());
    }
}

interface AbstractionEx{
    String greeting();
}

class SaygreetingwithAbstraction  implements  AbstractionEx{

    @Override
    public String greeting() {
        return "Abstraction implemented";
    }
}