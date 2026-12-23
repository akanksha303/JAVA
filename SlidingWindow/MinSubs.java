package SlidingWindow;
import java.util.*;

public class MinSubs {
    
    public static String subs(String s, String t) {
        int n = s.length();
        int rn = t.length();

        int r = 0;
        int l = 0;
        int start = 0;
        int minlen = Integer.MAX_VALUE;

        int[] ch = new int[128];

        for (char q : t.toCharArray()) {
            ch[q]++;
        }
        
        int tarlen = 0;
        while (r < n) {
            char c = s.charAt(r);
            
            if (ch[c] > 0) {
                tarlen++;
            }
            ch[c]--;

            while (tarlen == rn) {
                if (r - l + 1 < minlen) {
                    minlen = r - l + 1;
                    start = l;
                }

                char lch = s.charAt(l);
                ch[lch]++;
                
                if (ch[lch] > 0) {
                    tarlen--;
                }
                l++;
            }
            r++;
        }

        return minlen == Integer.MAX_VALUE ? "" : s.substring(start, start + minlen);
    }

    public static void main(String[] args) {
        System.out.println(subs("ADOBECODEBANC", "ABC")); // Expected: BANC
        System.out.println(subs("a", "a"));               // Expected: a
        System.out.println(subs("a", "aa"));              // Expected: "" (empty string)
        System.out.println(subs("aa", "aa"));             // Expected: aa
    }
}
