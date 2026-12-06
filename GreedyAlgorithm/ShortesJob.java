package GreedyAlgorithm;

import  java.util.*;
public class ShortesJob {
    public static int s(int[] arr){
        int n = arr.length;

        Arrays.sort(arr);
        int sum =0;
        int time =0;
        int x =0;
        for(int i=0; i<n; i++){
            time = arr[i]+x;
            sum +=time;
            x=arr[i];
        }
        
        return sum/n;
    }

    public static void main(String[] args) {
        int[] arr = {4, 1, 3, 7, 2};
        System.out.println(s(arr));
    }
    

    
}
