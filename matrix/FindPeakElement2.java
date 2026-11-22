package matrix;
import java.util.*;

public class FindPeakElement2 {
    private static int findrow(int[][] mat, int col){
        int maxrow = 0;

        for(int r=1; r<mat.length; r++){

            if(mat[r][col]>mat[maxrow][col]){
            maxrow=r;
            }
        }
        return maxrow;
    }

    public static int[] findpeak(int[][] mat){

        int cols = mat[0].length;
        int low =0;
        int high = cols-1;

        while(low<=high){
            int midcol = low+(high-low)/2;
            int maxrow = findrow(mat, midcol);

            int current = mat[maxrow][midcol];

            int left = (midcol - 1 >= 0) ? mat[maxrow][midcol - 1] : -1;
            int right = (midcol + 1 < cols) ? mat[maxrow][midcol + 1] : -1;


            if (current > left && current > right) {
                return new int[]{maxrow, midcol}; // Peak found!
            } else if (left > current) {
                high = midcol - 1;                // Climb left
            } else {
                low = midcol + 1;                 // Climb right
            }
        }

        return new int[]{-1, -1};
        }


    public static void main(String[] args) {
         int[][] mat = {
            {10, 20, 15},
            {21, 30, 14},
            {7,  16, 32}
        };

        System.out.println(Arrays.toString(findpeak(mat)));
        
    }

}