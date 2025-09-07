package com.coding.strings;

import java.util.Scanner;

public class ReverseString {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String revs = "";//Hello
        //With out existing Methods
        for (int i = s.length() - 1; i >= 0; i--) {
            revs += s.charAt(i);
        }
        /* //with builin methods
        StringBuilder reverse = new StringBuilder(s);
        revs = reverse.reverse().toString();


         */

        System.out.println(revs);
    }
}
