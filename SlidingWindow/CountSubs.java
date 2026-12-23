package SlidingWindow;

public class CountSubs {

    // Return the number of substrings that contain at least one occurrence of all three ('a', 'b', 'c')
    public static int occur(String s) {
        int[] freq = new int[3];
        int l = 0;
        int count = 0;
        int n = s.length();

        for (int r = 0; r < n; r++) {
            freq[s.charAt(r) - 'a']++;

            while (freq[0] > 0 && freq[1] > 0 && freq[2] > 0) {
                count += n - r;
                freq[s.charAt(l) - 'a']--;
                l++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        String s1 = "aaabbabbccc";
        String s2 = "abcabc";
        String s3 = "aaacb";

        System.out.println(s1 + " -> " + occur(s1)); // Expected: 18
        System.out.println(s2 + " -> " + occur(s2)); // Expected: 10
        System.out.println(s3 + " -> " + occur(s3)); // Expected: 3
    }
}
