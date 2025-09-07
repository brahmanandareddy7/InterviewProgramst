package com.coding.strings;

public class StringPlindrom {
    public static void main(String[] args) {
        String s="Amma";
        //With builtin methods
        System.out.println(s.equalsIgnoreCase(new StringBuilder(s).reverse().toString()));

        int left=0;
        int right = s.length()-1;
        boolean ispal=false;
        if (s==null) System.out.println(ispal);
        while (right>left){
            if (s.toLowerCase().charAt(right)==s.toLowerCase().charAt(left)){
                ispal=true;
                right--;
                left++;
            }
        }
        System.out.println(ispal);
    }
}
