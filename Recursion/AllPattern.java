package Recursion;
import java.util.*;

public class AllPattern {
    //To check for Subsequence having specific sum
    public static void findsub(int id, int[] arr, int target , int k , List<Integer> res){

        //Base Case
        if(k==0 && target==0){
            System.out.println(res);
            return ;
        }

        //Stop Condition
        if(id==arr.length || k<0){
            return;
        }

        res.add(arr[id]);
        findsub(id+1, arr, target-arr[id], k-1, res);
        res.remove(res.size() - 1);


        findsub(id+1, arr, target, k, res);
    }


    //Only to Print to 1 ans
    public static  boolean findone(int id, int[] arr, int target, int k, List<Integer> res){

        if(target==0 && k==0){
            System.out.println(res);
            return true;
        }

        if(id==arr.length || k<0){
            return false;
        }

        res.add(arr[id]);
        if(findone(id+1, arr, target-arr[id], k-1, res)){
            return true;
        }
        res.remove(res.size()-1);
        if(findone(id+1, arr, target, k, res)){
            return true;

        }
        return false;
    }


    //To Count the Number of Subsequence
    public static int countsub(int id, int[] arr, int target, int k){
        if(k==0 && target ==0){
            return 1;
        }
        if(id == arr.length || k<0){
            return 0;
        }

        int pickc = countsub(id+1, arr, target-arr[id], k-1);
        int notpick = countsub(id+1, arr, target, k);

        return pickc+notpick;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 2};
        int targetSum = 5;
        int k = 2;

        System.out.println("Subsequences of size " + k + " with sum " + targetSum + ":");
        findsub(0, arr, targetSum, k, new ArrayList<>());

        int[] arr1 = {1, 2, 3, 4, 2};
        int targetSum1 = 5;
        int k1= 2;

        boolean found = findone(0, arr1, targetSum1, k1, new ArrayList<>());
        if (!found) {
            System.out.println("No valid subsequence found.");

        }

        int totalCount = countsub(0, arr, targetSum, k);
        System.out.println("Total valid subsequences: " + totalCount);
    }

    
}
