package com.dsaJava.ArrayProjects.ArraysQuestions.RemoveDuplicatesSortedArray;

import java.util.Arrays;

public class RemoveDuplicatesFromSortedArray {

    public static void main(String[] args) {
        int[] arr = {0,0,1,1,1,2,2,3,3,3,3,4,5,5,6,6,7,7,7,8,8,8,8};
        RemoveDuplicatesFromSortedArray res = new RemoveDuplicatesFromSortedArray();
        int i = res.uniqueValuesInArray(arr);
        System.out.println("Number of unique values: "+i);
        for (int j = 0; j < i; j++) {
            System.out.print(arr[j] + " ");
        }
    }

    public int uniqueValuesInArray(int[] arr){
        int ptr = 0;
        for (int i = 1; i <= arr.length-1; i++){
            if(arr[i] != arr[ptr]){
                arr[ptr+1] = arr[i]; //arr[++ptr] = arr[i] next line not required
//                Post-increment (x++): Use the value first, then increment.
//                Pre-increment (++x): Increment first, then use the value.
                ptr++;
            }
        }
        return ptr+1;
    }
}
