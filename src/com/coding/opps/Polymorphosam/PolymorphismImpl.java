package com.coding.opps.Polymorphosam;

public class PolymorphismImpl {

    public static void sayHello(String name){
        System.out.println("Hello "+name);
    }

    public static String sayHello(String name,String greeting){
        return "Hello "+name + " "+greeting;
    }

    public String methodOverriding(String name){
        System.out.println("Parent class");
        return name;
    }

    public static void main(String[] args) {
        sayHello("Brahma"); //Hello Brahma
        System.out.println(sayHello("Brahma","Good Morning"));//Hello Brahma Good Morning
        PolymorphismImpl sc=new SayGreeting();
        SayGreeting child=new SayGreeting();
        PolymorphismImpl parent=new PolymorphismImpl();
        parent.methodOverriding("nandha");
        child.methodOverriding("Raju");
        sc.methodOverriding("Brahma");
    }
}

class  SayGreeting extends PolymorphismImpl{

   @Override
    public String methodOverriding(String name){
        System.out.println("child class");
        return name;
    }
}