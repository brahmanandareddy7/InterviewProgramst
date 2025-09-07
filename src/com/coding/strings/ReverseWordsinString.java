package com.coding.strings;

public class ReverseWordsinString {

    public static void main(String[] args) {
        String s="i.like.this.program";
        String [] arrayString=s.split("\\.");
        StringBuilder reversedWordsOfString= new StringBuilder();
        for(int i=arrayString.length-1;i>=0;i--){
            reversedWordsOfString.append(arrayString[i]).append(".");
        }
        System.out.println(reversedWordsOfString);
    }
}
