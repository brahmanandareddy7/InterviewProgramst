package com.coding.strings;

public class CountNumberofVowelsAndConsonants {
    public static void main(String[] args) {
        String s = "amma  2123";
        s = s.toLowerCase();
        char[] chars = s.toCharArray();
        int vowels = 0;
        int consonants = 0;
        int digits = 0;
        int spaces = 0;

        for (char ch : chars) {
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                ++vowels;
            } else if ((ch >= 'a' && ch <= 'z')) {
                ++consonants;
            }
            // check if character is in between 0 to 9
            else if (ch >= '0' && ch <= '9') {

                ++digits;
            }

            // check if character is a white space
            else if (ch == ' ') {
                ++spaces;
            }
        }

        System.out.println("Vowels Count : " + vowels);
        System.out.println("Consonants Count : " + consonants);
        System.out.println("Digits Count: " + digits);
        System.out.println("White spaces Count: " + spaces);


    }

}
