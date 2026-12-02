package com.dsaJava.ArrayProjects.ArraysQuestions.ValidMountain;

public class MountainArray {

    public static void main(String[] args) {
        int[] array = {0,2,3,4,5,6,-3,-6,-17,-21};
        int[] array1 = {0,2,3,4,5,6,-3,-4,7,8};
        int[] array2 = {0,2,3,4,5,6};
        int[] array3 = {0,2,3,4,5,0};
        int[] array4 = {0,1,2,3,4,5,6,5,4,5,3,2,1};

        System.out.println(validMountain(array));
        System.out.println(validMountain(array1));
        System.out.println(validMountain(array2));
        System.out.println(validMountain(array3));
        System.out.println(validMountain(array4));
    }

    public static boolean validMountain(int[] arr){
        if(arr.length<3) return false;
        int start = 0, end = arr.length-1;
        while(start<end){
            if(arr[start+1] > arr[start]) {
                start++;
            } else if (arr[end-1] > arr[end]) {
                end--;
            }else break;
        }
        return start != 0 && end != arr.length-1 && start == end;
    }
}
