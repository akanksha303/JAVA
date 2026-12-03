package GreedyAlgorithm;

import  java.util.*;

public class Fractional {
    public static int knap(int[] val, int[] wt, int capacity){

        int n= val.length;
        int[] ratio = new int[n];

        for(int i=0; i<n; i++){
            ratio[i]=val[i]/wt[i];
        }

        int ansval =0;
        for(int i=0; i<n; i++){
            for(int j =0; j<n-i-1; j++){
                if (ratio[j] < ratio[j + 1]) {
                int temp = ratio[j];
                ratio[j] = ratio[j+1];
                ratio[j+1]=temp;

                // Swap val
                    int tempV = val[j];
                    val[j] = val[j + 1];
                    val[j + 1] = tempV;

                    // Swap wt
                    int tempW = wt[j];
                    wt[j] = wt[j + 1];
                    wt[j + 1] = tempW;
            }
        }
    }


        for(int i=0; i<n; i++){

            if(wt[i]<capacity && capacity!=0){
                ansval+=val[i];
                capacity-=wt[i];
            }
            else{
                ansval+=ratio[i]*capacity;
                capacity=0;
                 break;
            }
        }
        return ansval;
    }
    public static void main(String[] args) {
        int[] val ={60,100,120};
        int[] wt ={10,20,30};
        int k =50;
        System.out.println(knap(val, wt, k));
    }
}
