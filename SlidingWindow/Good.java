package SlidingWindow;

import java.util.*;

public class Good {

    // 1. Subtract atMost(k - 1) from atMost(k) to get EXACTLY k
    public static int good(int[] nums, int k) {
        return atMost(nums, k) - atMost(nums, k - 1);
    }

    // 2. Your existing logic (renamed to atMost)
    public static int atMost(int[] nums, int k) {
        int n = nums.length;
        HashMap<Integer, Integer> map = new HashMap<>();

        int r = 0;
        int l = 0;
        int count = 0;

        while (r < n) {
            map.put(nums[r], map.getOrDefault(nums[r], 0) + 1);

            while (map.size() > k) {
                map.put(nums[l], map.get(nums[l]) - 1);
                if (map.get(nums[l]) == 0) {
                    map.remove(nums[l]);
                }
                l++;
            }
            count += (r - l + 1);
            r++;
        }

        return count;
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 1, 2, 3};
        int k = 2;

        System.out.println(good(nums, k)); // Outputs: 7 (12 - 5)
    }
}

  
    

