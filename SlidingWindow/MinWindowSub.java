package SlidingWindow;

class minWindow {
    public String minWindow(String s, String t) {
        if (s.length() < t.length()) return "";

        int[] need = new int[128];   // What we need from t
        int[] window = new int[128]; // What we currently have in our window

        for (char c : t.toCharArray()) {
            need[c]++;
        }

        int left = 0;
        int matched = 0; // How many characters of t we have matched so far
        int minLen = Integer.MAX_VALUE;
        int start = 0;

        // Standard for-loop: right is always the actual end index of the window
        for (int right = 0; right < s.length(); right++) {
            char rChar = s.charAt(right);
            window[rChar]++;

            // If we needed this character and haven't exceeded the needed count
            if (need[rChar] > 0 && window[rChar] <= need[rChar]) {
                matched++;
            }

            // When all characters of t are matched, shrink from the left
            while (matched == t.length()) {
                // Standard inclusive length formula: right - left + 1
                if (right - left + 1 < minLen) {
                    minLen = right - left + 1;
                    start = left;
                }

                char lChar = s.charAt(left);
                window[lChar]--;

                // If removing lChar drops us below what we need, we lost a match
                if (need[lChar] > 0 && window[lChar] < need[lChar]) {
                    matched--;
                }
                left++;
            }
        }

        return minLen == Integer.MAX_VALUE ? "" : s.substring(start, start + minLen);
    }
}
