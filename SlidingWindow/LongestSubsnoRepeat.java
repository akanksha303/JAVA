package SlidingWindow;

import java.util.*;

public class LongestSubsnoRepeat {
  public static int repeat(String s){

        int n = s.length();
        Set<Character> map = new HashSet<>();

        int l =0;
        int r =0;
        int maxlen = 0;

        while(r<n){
           
            while(map.contains(s.charAt(r))){
                map.remove(s.charAt(l));
                l++;
            }

            map.add(s.charAt(r));
            maxlen = Math.max(maxlen, r-l+1);
            r++;
        }
        
        return maxlen;
    }
    public static void main(String[] args) {
        String[] tests = {"abcabcbb", "dvdf", "pwwkew", "bbbbb", "abcdef", "", "a", "a b!a@b"};
    int[] expected = {3, 3, 3, 1, 6, 0, 1, 5};

    for (int i = 0; i < tests.length; i++) {
        int result = repeat(tests[i]);
        System.out.printf("Input: %-10s | Expected: %d | Got: %d | %s%n",
            "\"" + tests[i] + "\"", expected[i], result, (result == expected[i] ? "PASS" : "FAIL"));
    }
        
    }
}
