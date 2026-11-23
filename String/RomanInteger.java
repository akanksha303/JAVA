package String;

public class RomanInteger {
     private static int getValue(char c) {
        switch (c) {
            case 'I': return 1;
            case 'V': return 5;
            case 'X': return 10;
            case 'L': return 50;
            case 'C': return 100;
            case 'D': return 500;
            case 'M': return 1000;
            default:  return 0;
        }
    }
     public static int romanToInt(String s) {
        int total = 0;
        int n = s.length();

        for (int i = 0; i < n; i++) {
            int current = getValue(s.charAt(i));

            // Check if there is a next character and if current is smaller than next
            if (i + 1 < n && current < getValue(s.charAt(i + 1))) {
                total -= current; // Subtraction case (e.g., IV -> -1 + 5 = 4)
            } else {
                total += current; // Normal addition case
            }
        }

        return total;
    }

    public static void main(String[] args) {
        System.out.println(romanToInt("III"));     // Output: 3
        System.out.println(romanToInt("LVIII"));   // Output: 58  (50 + 5 + 3)
        System.out.println(romanToInt("MCMXCIV")); // Output: 1994
    }
}
