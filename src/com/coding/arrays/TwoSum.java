package com.coding.arrays;

import java.util.Arrays;

public class TwoSum {
    public static void main(String[] args) {
        /*Find two numbers in an array that add up to a target sum and return their indices.
           Example: Input: nums = [2,7,11,15], target = 9 → Output: [0,1]
           */
        int[] nums = {3,3};

        int[] indices=toSum(nums,6);
        Arrays.stream(indices).forEach(System.out::println);

    }

    public static int[] toSum(int[] nums, int k) {
        int[] array = new int[2];

        for (int i = 0; i < nums.length; i++) {
            int sum = 0;
            for (int j = i+1; j < nums.length; j++) {
                sum = nums[i] + nums[j];
                if (sum == k) {
                    array[0] = i;
                    array[1]= j;
                }

            }
        }
        return array;
    }
}


