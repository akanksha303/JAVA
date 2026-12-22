package SlidingWindow;

import java.util.*;

public class LongestSubstring {

    public static int subs(String s, int k) {
        int n = s.length();

        int l = 0;
        int r = 0;
        int maxlen = 0;
        HashMap<Character, Integer> map = new HashMap<>();

        while (r < n) {
            char ch = s.charAt(r);
            map.put(ch, map.getOrDefault(ch, 0) + 1);

            while (map.size() > k) {
                char lch = s.charAt(l);
                map.put(lch, map.get(lch) - 1);
                if (map.get(lch) == 0) {
                    map.remove(lch);
                }
                l++;
            }

            // Moved INSIDE the while(r < n) loop
            maxlen = Math.max(maxlen, r - l + 1);
            r++;
        } // <-- Moved this closing brace here

        return maxlen;
    }

    public static void main(String[] args) {
        String s = "aabbaabbbccbbbb";
        System.out.println(subs(s, 2)); // Prints 9
    }
}
