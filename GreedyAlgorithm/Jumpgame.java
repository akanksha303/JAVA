package GreedyAlgorithm;

public class Jumpgame {
    
    public static boolean jump(int[] arr){
        int n = arr.length;

        int maxstep =0;
        for(int i=0; i<n-1; i++){
            if(i>maxstep) return false;

            maxstep = Math.max(maxstep, i+arr[i]);
            }
            return true;
    }
    public static void main(String[] args) {
        int[] arr = {2, 3, 1, 1, 4};
        System.out.println(jump(arr));
    }
}
