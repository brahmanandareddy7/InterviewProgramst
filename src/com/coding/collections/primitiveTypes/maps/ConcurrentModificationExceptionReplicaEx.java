package com.coding.collections.primitiveTypes.maps;

import java.util.*;

import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentModificationExceptionReplicaEx {
    public static void main(String[] args) {
        Map<String,Integer> map=new HashMap<>();
        map.put("brahma",1);
        map.put("A",2);
        map.put("B",3);
        try {
            for (String m : map.keySet()) {
                //map.remove(m);
            }
        }catch (ConcurrentModificationException ex){
            System.out.println(ex);
        }

        Map<String,Integer> cconcurrentMap=new ConcurrentHashMap<>();
        cconcurrentMap.put("brahma",1);
        cconcurrentMap.put("A",2);
        cconcurrentMap.put("B",3);

        for (String key:cconcurrentMap.keySet()){
            cconcurrentMap.remove(key);
        }

        //with arraylist
       // List<String> namelist= Arrays.asList("Brahma","Nandha","reddy"); -->if any changes made on this list will get UnsupportedOperationException because
        // This list does not support structural modifications like adding or removing elements.
        List<String> namelist= new ArrayList<>();
        namelist.add("Brahma");
        namelist.add("Nandha");
        namelist.add("Reddy");
        try{
            for (String s:namelist){
                if (s.equals("Nandha"))
                    namelist.remove(s);
            }
        }catch (RuntimeException ex){
            System.out.println(ex);
        }

        List<String> list = new ArrayList<>();
        list.add("Apple");
        list.add("Banana");
        list.add("Cherry");

        System.out.println("Original list: " + list);

        // ❌ This will throw ConcurrentModificationException
        try {
            for (String fruit : list) {
                System.out.println("Processing: " + fruit);
                if (fruit.equals("Banana")) {
                    list.remove(fruit); // 🚫 Modifying list during iteration
                }
            }
        } catch (ConcurrentModificationException e) {
            System.out.println("💥 Exception caught: " + e);
        }



       /* Iterator<String> iterator=namelist.iterator();
        while (iterator.hasNext()){
            String s=iterator.next();
            if(s.equals("Nandha"))
                iterator.remove();
        }*/

    }
}
