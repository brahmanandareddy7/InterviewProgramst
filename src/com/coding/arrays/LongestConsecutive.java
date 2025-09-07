package com.coding.arrays;

import java.util.Arrays;
import java.util.Map;

public class LongestConsecutive {
    public static void main(String[] args) {
        int[] array={1,0,2,6,3,5,4,88,22,33};
        //LongestConsecutive array length
        int longestStreak = 1;   // At least one element
        int currentStreak = 1;   // Current consecutive count
        Arrays.sort(array);
        for(int i=1;i<array.length;i++){
            // Skip duplicates
            if(array[i]==array[i-1]) continue;

            // If consecutive
            if(array[i]==array[i-1]+1){
                currentStreak++;
            }
            else {
                longestStreak= Math.max(currentStreak,longestStreak);
                currentStreak=1;
            }
        }
        longestStreak = Math.max(longestStreak, currentStreak);
    }
}
