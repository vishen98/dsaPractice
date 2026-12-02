package com.dsaJava.ArrayProjects.Arrays2;

import java.util.Arrays;
public class Main {
        public static void main(String[] args) {
                //Step1 Declare
                int[][] int2DArray;
                //step2 instantiation
                int2DArray = new int[2][2];
                //step3 initialization
                int2DArray[0][0] = 3;
                int2DArray[0][1] = 4;
                int2DArray[1][0] = 6;
                int2DArray[1][1] = 7;

                System.out.println(Arrays.deepToString(int2DArray));
                //all together
                String s2DArray[][] = {{"a", "b"}, {"c", "d"}};
                System.out.println(Arrays.deepToString(s2DArray));

                TwoDimensionalArray sda = new TwoDimensionalArray(3, 3);
                sda.insertValueInTheArray(0, 0, 10);
                sda.insertValueInTheArray(0, 1, 11);
                sda.insertValueInTheArray(0, 2, 12);
                sda.insertValueInTheArray(1, 0, 13);
                sda.insertValueInTheArray(1, 1, 14);
                sda.insertValueInTheArray(1, 2, 15);
                sda.insertValueInTheArray(2, 0, 16);
                sda.insertValueInTheArray(2, 1, 17);
                sda.insertValueInTheArray(2, 2, 18);
//                System.out.println(Arrays.deepToString(sda.arr));
//                sda.accessCell(0,2);
//                sda.traverse2DArray();
//                sda.searchIn2DArray(19);
                sda.deleteFromArray(2,1);
                sda.traverse2DArray();
                System.out.println(Arrays.deepToString(sda.arr));
        }

}
