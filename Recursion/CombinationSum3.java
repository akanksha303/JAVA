package Recursion;
import java.util.ArrayList;
import java.util.List;

class combinationSum3{
    public static List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> res = new ArrayList<>();
        back(k, n, 1, new ArrayList<>(), res);
        return res;
    }

    private static void back(
            int k,
            int remaining,
            int start,
            List<Integer> curr,
            List<List<Integer>> res) {
        // 1. Valid combination: picked k numbers and they sum to n
        if (curr.size() == k && remaining == 0) {
            res.add(new ArrayList<>(curr));
            return;
        }

        // 2. Prune: picked k numbers without hitting 0, or overshot sum
        if (curr.size() == k || remaining < 0) {
            return;
        }

        // 3. Always pick from digits 1 to 9
        for (int i = start; i <= 9; i++) {
            if (i > remaining) {
                break; // Remaining digits are even larger
            }

            curr.add(i);
            back(k, remaining - i, i + 1, curr, res);
            curr.remove(curr.size() - 1);
        }
    }

    public static void main(String[] args) {
        int k = 3; // pick 3 numbers
        int n = 7; // target sum 7
        System.out.println(combinationSum3(k, n)); // [[]]
    }
}

