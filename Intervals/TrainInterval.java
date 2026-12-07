package Intervals;

import  java.util.*;
public class TrainInterval {

    public static int train(int[] arrival , int[] depart){
        int n = arrival.length;

        Arrays.sort(arrival);
        Arrays.sort(depart);

        int i =0;
        int j =0;
        int plat=0;
        int max =0;

        while(i<n && j <n){
            if(arrival[i]<=depart[j]){
                plat++;
                i++;
                max = Math.max(plat,max);
            }
            else{
                plat--;
                j++;
            }
        }
        return max;
    }
    
    public static void main(String[] args) {
        int[][] arrivals = {
        {900, 940, 950, 1100, 1500, 1800},
        {900, 930},
        {900, 1100, 1235},
        {1000, 1010, 1020, 1030},
        {1100, 900, 950},
        {1000},
        {},
        {900, 900, 900}
    };

    int[][] departures = {
        {910, 1200, 1120, 1130, 1900, 2000},
        {930, 1000},
        {1000, 1200, 1240},
        {1200, 1210, 1220, 1230},
        {1130, 1200, 1120},
        {1030},
        {},
        {910, 920, 930}
    };

    int[] expected = {3, 2, 1, 4, 3, 1, 0, 3};

    for (int t = 0; t < arrivals.length; t++) {
        int ans = train(arrivals[t], departures[t]);
        System.out.println("Test " + (t + 1) + ": got " + ans + " | expected " + expected[t]);
    }

    }
}
