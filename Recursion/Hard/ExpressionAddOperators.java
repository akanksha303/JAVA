package Recursion.Hard;

import java.util.*;

public class ExpressionAddOperators {

    public static List<String> addOperators(String num, int target) {
        List<String> res = new ArrayList<>();
        if (num == null || num.length() == 0) return res;

        backtrack(res, new StringBuilder(), num, target, 0, 0, 0);
        return res;
    }

    private static void backtrack(List<String> res, StringBuilder path, String num, int target,
                                  int index, long total, long prev) {
        // Base case: consumed all digits
        if (index == num.length()) {
            if (total == target) {
                res.add(path.toString());
            }
            return;
        }

        int lenBefore = path.length(); // Save length for clean StringBuilder backtracking

        for (int i = index; i < num.length(); i++) {
            // Skip numbers with leading zeros (e.g., "05"), allow single "0"
            if (i > index && num.charAt(index) == '0') {
                break;
            }

            long curr = Long.parseLong(num.substring(index, i + 1));

            // First number in the expression has no operator before it
            if (index == 0) {
                path.append(curr);
                backtrack(res, path, num, target, i + 1, curr, curr);
                path.setLength(lenBefore); // Backtrack
            } else {
                // 1. Try '+'
                path.append('+').append(curr);
                backtrack(res, path, num, target, i + 1, total + curr, curr);
                path.setLength(lenBefore);

                // 2. Try '-'
                path.append('-').append(curr);
                backtrack(res, path, num, target, i + 1, total - curr, -curr);
                path.setLength(lenBefore);

                // 3. Try '*' (undo prev, apply multiplication)
                path.append('*').append(curr);
                backtrack(res, path, num, target, i + 1, (total - prev) + (prev * curr), prev * curr);
                path.setLength(lenBefore);
            }
        }
    }

    public static void main(String[] args) {
        String num1 = "123";
        int target1 = 6;
        System.out.println("Input: " + num1 + ", Target: " + target1 + " -> " + addOperators(num1, target1));
        // Output: [1+2+3, 1*2*3]

        String num2 = "232";
        int target2 = 8;
        System.out.println("Input: " + num2 + ", Target: " + target2 + " -> " + addOperators(num2, target2));
        // Output: [2+3*2, 2*3+2]
    }
}
