package Recursion;

import java.util.ArrayList;
import java.util.List;

public class Subwithk {
    public static boolean check(int[] arr, int k, int id, List<Integer> res){
        if(k==0){
            return true;
        }

        if(id == arr.length){
            return false;
        }

        res.add(arr[id]);
        if(check(arr, k-arr[id],id+1, res)){
            return true;
        }
        res.remove(res.size()-1);
        if(check(arr, k , id+1, res)){
            return true;
        }
        return false;
    }
    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 4, 5};
        int k = 8;

        System.out.println(check(nums, k, 0, new ArrayList<>()));
    }
    
}
