package com.coding.collections.primitiveTypes.stack;

import java.util.Stack;

public class ValidParentheses {
    public static void main(String[] args) {
        String s="({[]})";
        Stack<Character> characters=new Stack<>();
        char[] chars=s.toCharArray();
        for (char ch:chars){
            if(ch=='(' || ch=='{' ||ch=='['){

                characters.push(ch);
            }
            else System.out.println(false);
            char top=characters.pop();
            if((ch==')' && top=='(' ) ||(ch==']' && top=='[' ) || (ch=='}' && top=='{' ) ){
                System.out.println();
            }

        }
    }
}
