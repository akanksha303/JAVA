package String;

public class Beauty {
    public static int beautySum(String s) {
        int totalBeauty = 0;
        int n = s.length();

        // Fix the starting point of the substring
        for (int i = 0; i < n; i++) {
            int[] freq = new int[26];

            // Expand the ending point one character at a time
            for (int j = i; j < n; j++) {
                freq[s.charAt(j) - 'a']++;

                // Calculate beauty of current substring s[i..j]
                int max = 0;
                int min = Integer.MAX_VALUE;

                for (int count : freq) {
                    if (count > 0) {
                        max = Math.max(max, count);
                        min = Math.min(min, count);
                    }
                }

                totalBeauty += (max - min);
            }
        }

        return totalBeauty;
    }

    public static void main(String[] args) {
        System.out.println(beautySum("aabcb")); // Output: 5
    }
}

