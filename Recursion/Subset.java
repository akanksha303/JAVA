package Recursion;

import java.util.*;

public class Subset {
    public static List<Integer> subset(int[] nums){
        List<Integer> res = new ArrayList<>();
        back(nums, res, 0,0);
        return res;
    }
    public static void back(int[] nums, List<Integer> res, int id, int curr){

        if(id==nums.length){
            res.add(curr);
            return;
        }

        curr +=nums[id];
        back(nums, res, id+1, curr);
        curr -=nums[id];
        back(nums, res, id+1, curr);
    }
    public static void main(String args[]){
        int[] nums ={5, 2, 1};
        System.out.println(subset(nums));
    }
    
}
