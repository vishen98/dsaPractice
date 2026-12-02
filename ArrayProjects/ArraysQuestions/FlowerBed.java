package com.dsaJava.ArrayProjects.ArraysQuestions;

public class FlowerBed {
    static void main() {
        FlowerBed fb = new FlowerBed();
        int n=2;
        int[] arr ={1,0,0,0,1};
        boolean res = fb.canPlaceFlowers(arr, n);
        System.out.println(res);
    }
    public boolean canPlaceFlowers(int[] fb, int n) {
        if(n==0) return true;

        int count = 0;

        for(int i = 0; i< fb.length; i++){
            if(fb[i] == 0){
                if((i == 0 || fb[i-1] == 0) && (i == fb.length-1 || fb[i+1] ==0)){
                    count++;
                    if(count==n){
                        return true;
                    }
                    i++; //when a plant i sowed then we cannt put one more plant next to it that's why increasing i here
                }
            }
        }

        return false;

    }
}
