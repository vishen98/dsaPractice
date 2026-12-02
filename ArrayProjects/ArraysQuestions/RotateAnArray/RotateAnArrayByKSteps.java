package com.dsaJava.ArrayProjects.ArraysQuestions.RotateAnArray;

import java.util.Arrays;

public class RotateAnArrayByKSteps {
 /*
    arr = [1,2,3,4,5,6,7]
    rotate by k steps
            k = 1
    arr = [7,1,2,3,4,5,6]
    k=5
    7,1,2,3,4,5,6
    [6,7,1,2,3,4,5]
    5,6,7,1,2,3,4
    4,5,6,7,1,2,3
    3,4,5,6,7,1,2

    */

    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7};
        int k = 5;
        int[] result = rotate(arr,k);
        System.out.println(Arrays.toString(result));
    }

    public static int[] rotate1(int[] arr, int k){
        k= k% arr.length;
        reverseTheArray1(arr, 0, arr.length);
        reverseTheArray1(arr, 0, k-1);
        reverseTheArray1(arr, k, arr.length);
        return arr;
    }

    public static void reverseTheArray1(int[] arr, int start, int end){
        while (start< end){
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }












    public static int[] rotate(int[] arr, int k){
        k = k% arr.length;
        reverseTheArray(arr,0, arr.length-1);
        reverseTheArray(arr,0, k-1);
        reverseTheArray(arr,k, arr.length-1);
        return arr;

    }

    public static void reverseTheArray(int[] arr, int start, int end){
        while(start < end){
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }
}
