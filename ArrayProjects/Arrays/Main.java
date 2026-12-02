package com.dsaJava.ArrayProjects.Arrays;

import java.util.Arrays;

class Main {
    public static void main(String[] args) {

        SingleDimensionArray sda = new SingleDimensionArray(3);
        sda.insert(0,0);
        sda.insert(1,10);
        sda.insert(2,20);
//        sda.insert(1,30);
//        sda.insert(12,50);

        int firstElement = sda.arr[0];
        System.out.println(firstElement);
        int thirdElement = sda.arr[2];
        System.out.println(thirdElement);

        sda.searchInArray(20);

        sda.deleteValue(0);
        System.out.println(sda.arr[0]);
        System.out.println(Arrays.toString(sda.arr));
    }
}
