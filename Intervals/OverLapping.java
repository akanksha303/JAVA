package Intervals;
import  java.util.*;

public class OverLapping {
    public static int interval(int[][] mat){
        int n = mat.length;

       Arrays.sort(mat, (a, b) -> Integer.compare(b[1], a[1]));

       int lasthour = mat[0][1];
       int count =0;

       for(int i=1; i<n; i++){

        if(mat[i][0]>lasthour){
            count++;
            lasthour = mat[i][0];
        }

       }
       return n-count;

    }
    public static void main(String[] args) {
        int[][] arr = {{1, 2} , {2, 3} , {3, 4} ,{1, 3}};
        System.out.println(interval(arr));
    }
    
}
