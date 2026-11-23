package Recursion;

public class CountGood {
    static final long MOD = 1000000007;

    public static int count(long n){
        long evn = n+1/2;
        long odd = n/2;

        long evens = power(5, evn);
        long odds = power(4, odd);

        return (int)((evens*odds)%MOD);
    }

    private  static long power(long base, long exp){
         if (exp == 0) {
            return 1;
        }

        // Recursively calculate half power
        long half = power(base, exp / 2);

        // Square the half result
        long result = (half * half) % MOD;

        // If exponent is odd, multiply by base one extra time
        if (exp % 2 == 1) {
            result = (result * base) % MOD;
        }

        return result;
    }
     public static void main(String[] args) {
        System.out.println(count(1));  // Output: 5
        System.out.println(count(4));  // Output: 400
        System.out.println(count(50)); // Output: 564908303
    }
    
}
