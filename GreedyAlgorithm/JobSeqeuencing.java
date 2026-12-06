package GreedyAlgorithm;
import java.util.*;

public class JobSeqeuencing {
    public static int[] job(int[][] mat){
        int n = mat.length;
        int time =0;
       
         for (int i = 0; i < n; i++) {
            time = Math.max(mat[i][1], time);
        }
        Arrays.sort(mat, (a, b) -> Integer.compare(b[2], a[2]));

        boolean[] slot = new boolean[time + 1];
        int ans = 0;  // total profit
        int anst = 0; // total jobs done
       
       for(int i=0; i<n; i++){
         for(int j =mat[i][1]; j>0 ; j--){

            if(!slot[j]){
                slot[j]=true;
                ans+=mat[i][2];
                anst+=1;
                break;

            }
         }
       }
       return new int[]{anst, ans};

    }
    public static void main(String[] args) {
        int[][] arr ={{1, 4, 20} , {2, 1, 10} , {3, 1, 40} , {4, 1, 30} };
        
        System.out.println(job(arr).toString());
    }
    
}
