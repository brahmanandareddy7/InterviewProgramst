package com.coding.collections.primitiveTypes.listimpl;

import java.util.*;

public class ArrayListEx {

    public static void main(String[] args) {
        List<String> stringList= Arrays.asList("A","B","C");
        stringList= Collections.unmodifiableList(stringList);

        //using for each loop
        System.out.println("Foreach Ex");
        for (String s: stringList){

            System.out.println(s);
        }
//using Iterator
        Iterator<String> iterator=stringList.iterator();
        System.out.println(" Iterator Ex");
        while (iterator.hasNext()){
            String s=iterator.next();
           System.out.println(s);
        }

   //Using List  Iterator

        ListIterator<String> listIterator=stringList.listIterator();
        System.out.println("List Iterator Ex");
        while (listIterator.hasNext()){
            String s=listIterator.next();

            System.out.println(s);
        }
    }
}
