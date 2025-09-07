package com.coding.strings;

import java.util.Arrays;

public class StringMethodsUses {

    public static void main(String[] args) {
        /*
        •	length(), charAt(), substring()
        •	indexOf(), contains(), startsWith(), endsWith()
        •	toUpperCase(), toLowerCase()
        •	equals(), equalsIgnoreCase()
        •	split(), trim(), replace()
        •	valueOf() – static method to convert primitives to String
         */

        String s=new String("Hello");
        String s1="hello";
        String s2=" hello world ";
        /* with this Object will be creating in Heap memory and Hello will be available in string constant pool */

        System.out.println(s.length()); //How many character in String ->5
        System.out.println(s.charAt(1)); // In string character will start from 0 so e will be return as the index is given as 1
        System.out.println(s.indexOf("e"));// S=Helloe it will search the char and will give index of first occurrence it -> 1
        System.out.println(s.contains("H"));//True
        System.out.println(s.startsWith("He"));//true
        System.out.println(s.startsWith("he"));//false because this method  case-sensitive
        System.out.println(s.toUpperCase());
        System.out.println(s.toLowerCase());
        System.out.println(s==s1); // false
        System.out.println(s.equals(s1));//false
        System.out.println(s.equalsIgnoreCase(s1)); // true
        String[] arr=s2.trim().split(" ");
        System.out.println(Arrays.stream(arr).toList());
        System.out.println(s2.replace("h","H"));
        System.out.println(String.valueOf(123)); // convert normal integer value to string



    }
}
