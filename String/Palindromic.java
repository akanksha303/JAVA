
package String;
public class Palindromic {
    public static String ret(String s) {
        if (s == null || s.length() < 1) return "";
        
        int n = s.length();
        int start = 0;
        int maxLen = 1;

        for (int l = 0; l < n; l++) {
            // 1. Check ODD length palindromes (center at l)
            int h = l - 1;
            int r = l + 1;
            while (h >= 0 && r < n && s.charAt(h) == s.charAt(r)) {
                if (r - h + 1 > maxLen) {
                    start = h;
                    maxLen = r - h + 1;
                }
                h--;
                r++;
            }

            // 2. Check EVEN length palindromes (center between l and l + 1)
            h = l;
            r = l + 1;
            while (h >= 0 && r < n && s.charAt(h) == s.charAt(r)) {
                if (r - h + 1 > maxLen) {
                    start = h;
                    maxLen = r - h + 1;
                }
                h--;
                r++;
            }
        }

        return s.substring(start, start + maxLen);
    }

    //Optimal 
    public static String Longest(String s){
        if(s==null || s.length()<1) return " ";
        int start =0;
        int end =0;

        for(int  i =0; i<s.length(); i++){
            int len1 = expan(s, i,i); //odd length
            int len2 = expan(s, i, i+1); //even length
            int len = Math.max(len1, len2);
        
        if(len>end-start+1){
            start = i-(len-1)/2;
            end = i+len/2;

        }
    }
    return s.substring(start, end + 1);

    }
    public static int expan(String s, int left, int right){
        while(left>=0 && right<s.length() && s.charAt(left )==s.charAt(right)){
            left--;
            right++;
        }
        return right-left-1;
    }

    public static void main(String[] args) {
        String s = "babad";
        System.out.println(ret(s)); // Output: "bab"
    }
}
