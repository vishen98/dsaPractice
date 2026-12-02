package com.dsaJava.ArrayProjects.ArraysQuestions.LargestAlmostMissingNumber;

import java.util.HashMap;
import java.util.Map;

public class Solution {


    public static void main(String[] args) {

       int[] nums = {0,5,4,35,4,3,4};
        int k = 2;
        int result = largestIntegerInArray(nums, k);
        System.out.println(result);

    }



    public static int largestIntegerInArray(int[] nums, int k){

        int n = nums.length;

        if(k==n){
            int max = Integer.MIN_VALUE;
            for (int i = 0; i < n; i++) {
                max = Math.max(max, nums[i]);
            }
            return max;
        }

        if (k == 1){
            Map<Integer,Integer> hm = new HashMap<>();
            for (int i = 0; i < n; i++) {
                hm.put(nums[i], hm.getOrDefault(nums[i], 0)+1);
            }
            int max = Integer.MIN_VALUE;
            for (int i = 0; i < n; i++) {
                int c = hm.get(nums[i]);
                if(c== 1) {
                    max = Math.max(max, nums[i]);
                }
            }
            return max;
        }

        int start = nums[0];
        int end = nums[n-1];
        if(start == end) {
            return -1;
        }

        for(int i = 0; i< n-1; i++){
            if(start == nums[i]){
                start = -1;
            }
            if(end == nums[i]){
                end = -1;
            }
        }

        return Math.max(start, end);
    }
}
