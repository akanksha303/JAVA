package Recursion;
import  java.util.*;

public class CountAll {
    public static int count(int[] arr, int k, int id ){

        if(k==0){
            return 1;
        }
        if(id==arr.length){
            return 0;
        }
    
        int yes =count(arr,k -arr[id], id+1);
        int no = count(arr, k, id+1);

        return yes+no;
    }
    
    public static void main(String[] args) {
        int[] nums ={4, 9, 2, 5, 1};
        int k =10;
        System.out.println(count(nums,k,0));
    }
}
