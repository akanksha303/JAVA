package Intervals;

import java.util.*;

public class MergeIntervals {
    public static int[][] merge(int[][] arr){
        

        int n = arr.length;
           if (n <= 1) {
            return arr;
        }
       

       List<int[]> map= new ArrayList<>();

        Arrays.sort(arr, (a,b)->Integer.compare(a[0], b[0]));

       map.add(new int[]{arr[0][0],arr[0][1]});

        for(int i=1; i<n; i++){
            
            int[] last = map.get(map.size()-1);

            if(arr[i][0]<=last[1]){
                last[1] = Math.max(last[1],arr[i][1]);
            }
            else{
                map.add(new int[]{arr[i][0], arr[i][1]});
            }
        }
        int[][] ans = map.toArray(new int[map.size()][]);
        return ans;
    }
    public static void main(String[] args) {
        int[][][] arr = {
    {{1, 4}, {4, 5}},
    {{1, 10}, {2, 3}, {4, 6}},
    {{5, 7}, {1, 3}, {2, 6}},
    {{1, 4}, {0, 0}},
    {{1, 5}},
    {}
};
        for (int[][] tc : arr) {
    System.out.println(Arrays.deepToString(merge(tc)));
    }
    
}
}