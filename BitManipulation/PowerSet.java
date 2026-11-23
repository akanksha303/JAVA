package BitManipulation;

import java.util.*;
/*
Complete Dry Run (mask = 0 to 7)


Iteration 1: mask = 0 (Binary: 000)

• subset = []
• i = 0: 000 & 001 = 0 → Skip 10
• i = 1: 000 & 010 = 0 → Skip 20
• i = 2: 000 & 100 = 0 → Skip 30
• Added to result: []

Iteration 2: mask = 1 (Binary: 001)

• subset = []
• i = 0: 001 & 001 = 1 (!= 0) → Add 10
• i = 1: 001 & 010 = 0 → Skip 20
• i = 2: 001 & 100 = 0 → Skip 30
• Added to result: ``

Iteration 3: mask = 2 (Binary: 010)

• subset = []
• i = 0: 010 & 001 = 0 → Skip 10
• i = 1: 010 & 010 = 2 (!= 0) → Add 20
• i = 2: 010 & 100 = 0 → Skip 30
• Added to result: ``

Iteration 4: mask = 3 (Binary: 011)

• subset = []
• i = 0: 011 & 001 = 1 (!= 0) → Add 10
• i = 1: 011 & 010 = 2 (!= 0) → Add 20
• i = 2: 011 & 100 = 0 → Skip 30
• Added to result: ``

Iteration 5: mask = 4 (Binary: 100)

• subset = []
• i = 0: 100 & 001 = 0 → Skip 10
• i = 1: 100 & 010 = 0 → Skip 20
• i = 2: 100 & 100 = 4 (!= 0) → Add 30
• Added to result: ``

Iteration 6: mask = 5 (Binary: 101)

• subset = []
• i = 0: 101 & 001 = 1 (!= 0) → Add 10
• i = 1: 101 & 010 = 0 → Skip 20
• i = 2: 101 & 100 = 4 (!= 0) → Add 30
• Added to result: ``

Iteration 7: mask = 6 (Binary: 110)

• subset = []
• i = 0: 110 & 001 = 0 → Skip 10
• i = 1: 110 & 010 = 2 (!= 0) → Add 20
• i = 2: 110 & 100 = 4 (!= 0) → Add 30
• Added to result: ``

Iteration 8: mask = 7 (Binary: 111)

• subset = []
• i = 0: 111 & 001 = 1 (!= 0) → Add 10
• i = 1: 111 & 010 = 2 (!= 0) → Add 20
• i = 2: 111 & 100 = 4 (!= 0) → Add 30
• Added to result: `` */

public class PowerSet {

    public static List<List<Integer>> powerSet(int[] nums) {

        List<List<Integer>> result = new ArrayList<>();

        int n = nums.length;

        int totalSubsets = 1 << n;

        for (int i = 0; i < totalSubsets; i++) {

            List<Integer> subset = new ArrayList<>();

            for (int j = 0; j < n; j++) {

                if ((i & (1 << j)) != 0) {
                    subset.add(nums[j]);
                }
            }

            result.add(subset);
        }

        return result;
    }

    public static void main(String[] args) {

        int[] nums = {1, 2, 3};

        List<List<Integer>> ans = powerSet(nums);

        for (List<Integer> subset : ans) {
            System.out.println(subset);
        }
    }
}