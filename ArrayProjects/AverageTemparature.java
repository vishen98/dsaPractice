package com.dsaJava.ArrayProjects;
import java.util.*;
public class AverageTemparature {
    public static void main(String[] args){
        Scanner console = new Scanner(System.in);
        System.out.print("How many days' temperature? ");
        int numdays = console.nextInt();
        int[] temp= new int [numdays];
        // record temp and find average
        int sum = 0;
        for (int i = 0; i<numdays; i++) {
            System.out.print("Days "+ (i+1)+"'s high temp: ");
//            int next = console.nextInt();
            temp[i] = console.nextInt();
            sum += temp[i];

        }
        double average = sum/ numdays;

        int above = 0;
        for (int i=0; i<temp.length; i++){
            if (temp[i]>average){
                above++;
            }
        }
        System.out.println();
        System.out.println("Average Temp = "+ average);
        System.out.println(above +" days above average");


    }

}
