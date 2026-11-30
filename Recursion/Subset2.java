package Recursion;

import java.util.*;

public class Subset2 {
    public static List<List<Integer>> subsets(int[] nums){
        List<List<Integer>> res = new ArrayList<>();

        back(res, 0, nums, new ArrayList<>());
        return res;
    }
    public static void back(List<List<Integer>> res, int id, int[] nums, List<Integer> curr){

        //base case
         res.add(new ArrayList<>(curr));


        for(int i=id; i<nums.length; i++){
            if (i > id && nums[i] == nums[i - 1]) {
                continue;
            }
            curr.add(nums[id]);
            back(res, i+1, nums, curr);
            curr.remove(curr.size()-1);
        }
    }
     public static void main(String args[]){
        int[] nums ={5, 2, 1};
        System.out.println(subsets(nums));
    }
}
