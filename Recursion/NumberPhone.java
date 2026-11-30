package Recursion;
import java.util.ArrayList;
import java.util.List;

class NumberofPhone{
    // Map index 0-9 directly to phone keypad letters
    private static final String[] KEYPAD = {
        "",     // 0
        "",     // 1
        "abc",  // 2
        "def",  // 3
        "ghi",  // 4
        "jkl",  // 5
        "mno",  // 6
        "pqrs", // 7
        "tuv",  // 8
        "wxyz"  // 9
    };

    public List<String> letterCombinations(String digits) {
        List<String> result = new ArrayList<>();
        if (digits == null || digits.isEmpty()) {
            return result;
        }

        backtrack(digits, 0, new StringBuilder(), result);
        return result;
    }

    private void backtrack(String digits, int index, StringBuilder current, List<String> result) {
        // Base case: complete combination formed
        if (index == digits.length()) {
            result.add(current.toString());
            return;
        }

        // Convert char digit (e.g., '2') to integer index (2)
        String letters = KEYPAD[digits.charAt(index) - '0'];

        for (char letter : letters.toCharArray()) {
            current.append(letter);                          // Choose
            backtrack(digits, index + 1, current, result);   // Explore
            current.deleteCharAt(current.length() - 1);      // Unchoose (backtrack)
        }
    }
}
