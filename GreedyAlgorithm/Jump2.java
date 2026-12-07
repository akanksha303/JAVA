package GreedyAlgorithm;

public class Jump2 {

    public static int jump(int[] arr){
        int n = arr.length;
        int r =0;
        int l =0;
        int jump =0;
        

        while(r<n-1){
         int far =0;         
            for(int i = l; i<=r; i++){
                far = Math.max(far, i + arr[i]);
            }
            l=r+1;
            r = far;
            jump++;
        }
        return jump;
    }
    public static void main(String[] args) {
        
        int[] arr = {2,3,1,1,4};

        System.out.println(jump(arr));
    }
}
