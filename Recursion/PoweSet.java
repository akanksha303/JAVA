package Recursion;

import java.util.*;

public class PoweSet {
    private static void backtrack(int index, int[] nums, List<Integer> curr,List<List<Integer>> res){

        if(index==nums.length){
            res.add(new ArrayList<>(curr));
            return;
        }

        curr.add(nums[index]);
        backtrack(index+1, nums, curr, res);

        curr.remove(curr.size()-1);
        backtrack(index+1, nums, curr, res);

    }
     public static List<List<Integer>> power(int [] arr){
        List<List<Integer>> all = new ArrayList<>();

        List<Integer> bag = new ArrayList<>();
        

        backtrack(0, arr, bag, all);
        return all;
    }

     public static void main(String[] args) {
        int[] nums = {1, 2, 3};
        List<List<Integer>> result = power(nums);
        
        System.out.println("Power Set: " + result);
        // Output: Power Set: [[1, 2, 3], [1, 2], [1, 3], [1], [2, 3], [2], [3], []]
    }
}
    

