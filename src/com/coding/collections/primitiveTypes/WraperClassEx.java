package com.coding.collections.primitiveTypes;

public class WraperClassEx {

    public static void main(String[] args) {

        int num=10;
        float d= 10.00F;
        char c= 'a';
//The process of converting a primitive data type to
//wrapper object is called as Boxing
        Integer integer=Integer.valueOf(num);
        Float floatNum= Float.valueOf(d);
        Character character=Character.valueOf(c);

        int num1=Integer.parseInt("100");

    //Unboxing wrapper to primitive XXXValue()
    Integer integer1=Integer.valueOf(100);
    int wrapToPrimitive=integer1.intValue();
    Character character1=Character.valueOf('c');
    char c1=character1.charValue();

    }

}
