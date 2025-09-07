package com.coding.inheritence;

public class ThisAndSuperKeywordEx {
    public static void main(String[] args) {
        new Child();
    }
}

class Parent {
    static {
        System.out.println("parent static block");
    }

    {
        System.out.println("parent instant block");
    }
    Parent(){
        System.out.println("parent constructor");
    }

}

class Child extends Parent {
    static {
        System.out.println("child static");
    }

    {
        System.out.println("child instant block");
    }

    Child(){
        System.out.println("child constructor");
    }
}