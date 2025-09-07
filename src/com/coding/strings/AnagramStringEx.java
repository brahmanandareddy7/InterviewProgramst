package com.coding.strings;

import java.util.*;
import java.util.stream.Collectors;

public class AnagramStringEx {

    public static void main(String[] args) {
        String s = "Amma";
        String sb = new StringBuilder(s).reverse().toString();

        //System.out.println(s.equalsIgnoreCase(sb));

        //List of String and group them of same kind of Strings in Traditional way

        String[] arrayString = {"abcd", "java", "dcba", "ajav", "xyz", "epam", "pame", "aepm"};

        Map<String, List<String>> anagram = new HashMap<>();

        for (String str : arrayString) {
            char[] chars = str.toCharArray();
            Arrays.sort(chars);
            String sorted = new String(chars);
            if (!anagram.containsKey(sorted)) {

                anagram.put(sorted, new ArrayList<>());
            }

            anagram.get(sorted).add(str);
        }

        for (Map.Entry<String, List<String>> entry : anagram.entrySet()) {

            System.out.println(entry.getValue());

        }

        //in java 8

/*        Map<String, List<String>> anagramGroups =
                Arrays.stream(arrayString).collect(Collectors.groupingBy(str -> {
                    char[] chars = str.toCharArray();

                    Arrays.sort(chars);
                    return new String(chars).equals("");
                }));*/
        //for (Map.Entry<String, List<String>> entry : anagramGroups.entrySet()) {

            // System.out.println(entry.getValue());

        }

       /* String	Sorted	Key	    Group
            abcd	abcd	abcd	→ [abcd, dcba]
            java	aajv	aajv	→ [java, ajav]
            ajav	aajv	aajv	↑
            epam	aemp	aemp	→ [epam, pame, aepm]
            pame	aemp	aemp	↑
            aepm	aemp	aemp    ↑
            dcba	abcd	abcd    ↑

        */


    }
