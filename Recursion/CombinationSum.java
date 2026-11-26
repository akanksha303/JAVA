package Recursion;

import java.util.*;

public class CombinationSum {
    public static List<List<Integer>> res(int[] nums, int target){
        List<List<Integer>> map =  new ArrayList<>();

        back(target,0, map, new ArrayList<>(), nums);
        return map;
    }
    private static void back(int t,int id, List<List<Integer>> map, List<Integer> curr,int[] nums){

        if(t==0){
            map.add(new ArrayList<>(curr));
            return;
        }
        if(id==nums.length){
            return;
        }
          if (nums[id] <= t) {
            curr.add(nums[id]);
            back(t - nums[id], id, map, curr, nums);
            curr.remove(curr.size() - 1); // Backtrack
        }

        // 4. Choice 2: NOT-PICK nums[id] (move forward to 'id + 1')
        back(t, id + 1, map, curr, nums);

    }
    public static void main(String[] args) {
        int[] nums = {2, 3, 5, 4};
        int target =7;
        System.out.println(res(nums, target));
    }
}
