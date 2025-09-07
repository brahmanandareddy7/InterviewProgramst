package com.coding.strings;

import java.util.Arrays;


public class FindThirdLargestString {
    public static void main(String[] args) {
        String s="Brahmanandhareddy mula a java developer";
        String[] word=s.split("\\s");
        Arrays.sort(word, (a,b)->{
            if(a.length()!=b.length()){
                return a.length()-b.length();
            }else
                return a.compareTo(b);
        });

        System.out.println(Arrays.toString(word));

       // System.out.println(word[2]);

        String[] sortedArray=Arrays.stream(word).sorted((a,b)->{
            if(a.length()!=b.length()){
                return a.length()-b.length();
            }else
                return a.compareTo(b);
        }).toArray(String[]::new);

        System.out.println(sortedArray[2]);

    }


}
