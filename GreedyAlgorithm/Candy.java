package GreedyAlgorithm;
import java.util.*;
class Candy{
 public static int  candy(int[] child){

        int n = child.length;
        int[] candy = new int[n];
        
        Arrays.fill(candy, 1);
        
        if(child[n-1]>child[n-2]){
            candy[n-1]++;
        }
        
      
        for(int i=n-2; i>=1; i--){
            
            if(child[i]>child[i-1] || child[i]>child[i+1]){
                candy[i]=candy[i]+candy[i+1];

            }
            
        }
        
        if(child[0]>child[1]){
            candy[0]=candy[0]+candy[1];
        }
        
        int sum =0;
        
        for(int ans : candy){
            sum +=ans;
        }
        return sum;
       
    }
    public static void main(String[] args) {
        int[] arr = {1, 3, 2, 2, 1};
        System.out.println(candy(arr));
    }
}