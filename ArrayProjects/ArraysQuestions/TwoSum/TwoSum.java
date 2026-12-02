package com.dsaJava.ArrayProjects.ArraysQuestions.TwoSum;

import java.util.Arrays;
import java.util.HashMap;

public class TwoSum {
    public static void main(String[] args) {
        int[] arr ={2,28,7,9,5,17,34,22};
        int target = 22;
        int[] result = twoSumOptimized(arr,target);
        System.out.println(Arrays.toString(result));
    }
    static class Pair implements Comparable<Pair>{
        int val, idx;
        Pair(int val, int idx){
            this.val = val;
            this.idx = idx;
        }

        public int compareTo(Pair o){
            return this.val - o.val;
        }
    }

    public static int[] twoSum(int[] arr, int target){
        Pair[] pairs = new Pair[arr.length];
        for(int i = 0; i < arr.length; i++){
            pairs[i] = new Pair(arr[i], i);
        }
        Arrays.sort(pairs);

        int[] res = new int[2];
        int li = 0;
        int ri = pairs.length - 1;
        while(li < ri){
            int left = pairs[li].val;
            int right = pairs[ri].val;

            if (left+ right < target){
                li++;
            }else if (left+ right > target){
                ri--;
            }else{
                res[0] = pairs[li].idx;
                res[1] = pairs[ri].idx;
                break;
            }
        }
        return res;
    }
    public static int[] twoSumOptimized(int[] arr, int target){
        HashMap<Integer, Integer> map = new HashMap<>(arr.length);
        for(int i =0; i< arr.length; i++){
            int complement = target - arr[i];
            if(map.containsKey(complement)){
                return new int[] {map.get(complement), i};
            }
            map.put(arr[i], i);
        }
        return new int[] {-1, -1};
    }
}
