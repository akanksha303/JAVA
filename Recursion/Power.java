package Recursion;

public class Power {
    public static double power(double x, long n) {
        // Base case
        if (n == 0) return 1.0;

        // Handle negative exponent
        if (n < 0) {
            return power(1 / x, -n);
        }

        // Even exponent: x^n = (x^2)^(n/2)
        if (n % 2 == 0) {
            return power(x * x, n / 2);
        } 
        // Odd exponent: x^n = x * (x^2)^((n-1)/2)
        else {
            return x * power(x * x, (n - 1) / 2);
        }
    }

    public static void main(String[] args) {
        System.out.println(power(2.0, 10));  // Output: 1024.0
        System.out.println(power(2.0, -2));  // Output: 0.25
    }
}

    

