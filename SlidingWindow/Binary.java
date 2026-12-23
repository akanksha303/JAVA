package SlidingWindow;

public class Binary {
    public static int subarray(int[] nums, int goal) {
    int l = 0, sum = 0, leadingZeros = 0, count = 0;

    for (int r = 0; r < nums.length; r++) {
        sum += nums[r];

        // Shrink if sum is too big OR if the leftmost element is a skippable 0
        while (l < r && (nums[l] == 0 || sum > goal)) {
            if (nums[l] == 1) {
                leadingZeros = 0; // Window shifted past a 1, reset zero count
            } else {
                leadingZeros++;   // Count leading 0s we can skip
            }
            sum -= nums[l];
            l++;
        }

        if (sum == goal) {
            count += 1 + leadingZeros;
        }
    }
    return count;
}

}
