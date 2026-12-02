package com.dsaJava.ArrayProjects.ArraysQuestions;

import java.util.Arrays;

public class ArraysQuestions {
    public static void main(String[] args) {
        int[] arr ={1,2,3,4};
        int[] arr1 ={1,2,3,4,5,5,9,4,8,2};
        int[] arr2 = {-1,1,0,-3,3};
//        int[] result = productArr(arr);
//        System.out.println(Arrays.toString(result));
        System.out.println(ArraysQuestions.pSum(arr1));
    }
// Product Array
    public static int[] productArr(int[] arr){
        int n = arr.length;
        int[] finalArr = new int[n];
    // BRUTEForce Approach
        /*for (int i = 0; i < n; i++) {
            int product = 1;
            for (int j = 0; j < n; j++) {
                if(i!=j){
                    product *= arr[j];
                }
                finalArr[i] = product;
            }
        }*/

    //Optimized Approach

        // 1. First pass (Left to Right): Calculate prefix products
        int leftProduct = 1;
        for (int i = 0; i < n; i++) {
            finalArr[i] = leftProduct;
            leftProduct *= arr[i]; // Store product for the next element
        }

        // 2. Second pass (Right to Left): Multiply by suffix products
        int rightProduct = 1;
        for (int i = n - 1; i >= 0; i--) {
            finalArr[i] *= rightProduct;
            rightProduct *= arr[i]; // Store product for the next element
        }

        return finalArr;
    }
    //Product Array
    public static int pSum(int[] arr){

        int n = arr.length;
        int sum = 0;


        for(int i = 0; i<n; i+=2){
            if(i != n-1){
                int product = arr[i] * arr[i+1];
                sum = sum + product;
            }else{
                sum+=arr[n-1];
            }
        }
        return sum;
    }
}
