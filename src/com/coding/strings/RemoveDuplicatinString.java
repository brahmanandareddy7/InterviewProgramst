package com.coding.strings;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

public class RemoveDuplicatinString {

    public static void main(String[] args) {
        String s = "amma";
        Set<Character> set = new HashSet<>();
        String withOutDuplicate = "";
        char[] ch = s.toCharArray();

        for (char c : ch) {
            if (!set.add(c)) {
                withOutDuplicate += c;
            }
        }
         System.out.println(withOutDuplicate);
        String withoutDuplicates =
                s.chars()
                        .mapToObj(c -> (char) c)
                        .distinct()
                        .collect(StringBuilder::new, StringBuilder::append, StringBuilder::append)
                        .toString();

        String withoutDuplicates2 = s.chars()
                .mapToObj(c -> String.valueOf((char) c))
                .distinct()
                .collect(Collectors.joining());
    }
}
