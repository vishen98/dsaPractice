package com.dsaJava.ArrayProjects.ArraysQuestions.Merge2SortedArrays;

import java.util.Arrays;

public class Merge2SortedArrays {
    public static void main(String[] args) {
        int[] arr1 = {1,2,3,0,0,0};
        int[] arr2 = {4,5,6};
        int n = arr2.length;
        int m = arr1.length - n;

        Merge2SortedArrays merge2SortedArrays = new Merge2SortedArrays();
        merge2SortedArrays.merge(arr1, 3,arr2,3);
        System.out.println(Arrays.toString(arr1));
    }

    public void merge(int[] arr1, int m, int[] arr2, int n){
        int end = m+n-1, t1 = m-1, t2 = n-1;

        while(t1 >= 0 && t2 >= 0){
            if(arr1[t1] > arr2[t2]){
                arr1[end] = arr1[t1];
                t1--;
            }else {
                arr1[end] = arr2[t2];
                t2--;
            }
            end--;
        }

        //when arr2 is not over
        while(t2 >= 0){
            arr1[end] = arr2[t2];
            t2--;
            end--;
        }
    }
}
