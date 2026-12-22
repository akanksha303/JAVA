package SlidingWindow;
public class LongetCharaceterrep {
    public static int characterReplacement(String s, int k) {
        int[] freq = new int[26];
        int left = 0;
        int maxFreq = 0;
        int maxLen = 0;

        for (int right = 0; right < s.length(); right++) {
            int idx = s.charAt(right) - 'A';
            freq[idx]++;
            maxFreq = Math.max(maxFreq, freq[idx]);

            while ((right - left + 1) - maxFreq > k) {
                freq[s.charAt(left) - 'A']--;
                left++;
            }

            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }

    public static void main(String[] args) {
        // Test Case 1
        String s1 = "ABAB";
        int k1 = 2;
        System.out.println("Output 1: " + characterReplacement(s1, k1)); // Expected: 4

        // Test Case 2
        String s2 = "AABABBA";
        int k2 = 1;
        System.out.println("Output 2: " + characterReplacement(s2, k2)); // Expected: 4
    }
}

 