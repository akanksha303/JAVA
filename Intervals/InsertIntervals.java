package Intervals;
import java.util.*;

public class InsertIntervals {
    //Wrong apporach
    public static int[][] intervals(int[][] check, int[] add){
        List<List<Integer>> map = new ArrayList<>();

        int n  = check.length;
        int l =0;
        
        for(int i=0; i<n; i++){
            if(check[i][1]>add[0]){
                map.add(new ArrayList<>()); 
                map.get(l).add(0,check[i][0]);
                map.get(l).add(1,add[1]);
                l++;
            }
            else{
                map.add(new ArrayList<>()); 
                map.get(l).add(0,check[i][0]);
                map.get(l).add(1,check[i][1]);
                l++;        
              }
        }

        int[][] ans = new int[map.size()][2];
        for(int i=0; i<n; i++){
            List<Integer> curr = map.get(i);
            ans[i]=new int[curr.size()];
            for (int j = 0; j < curr.size(); j++) {
                ans[i][j] = curr.get(j);
            }

        }
        return ans;
    }
    ///Corrected Approach
     public static int[][] correct(int[][] arr, int[] app) {
    int n = arr.length;
    List<int[]> map = new ArrayList<>();
    int i = 0;

    // 1. Add all intervals which end before the interval to add
    while (i < n && arr[i][1] < app[0]) {
        map.add(arr[i]);
        i++;
    }

    // 2. Merge all overlapping intervals
    while (i < n && arr[i][0] <= app[1]) {
        app[0] = Math.min(app[0], arr[i][0]);
        app[1] = Math.max(app[1], arr[i][1]);
        i++;
    }
    map.add(app); // Add the merged interval to the list!

    // 3. Add remaining intervals
    while (i < n) {
        map.add(arr[i]);
        i++;
    }

    // 4. Return as int[][]
    return map.toArray(new int[map.size()][]);
}


    public static void main(String[] args) {
        int[][] arr = {{1, 3}, {6, 9}};
        int[] newInterval = {2, 5};
        // Call your intervals method and print with deepToString()
        int[][] result = intervals(arr, newInterval);
        System.out.println(Arrays.deepToString(result));
    }
}
