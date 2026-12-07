package Matrix;

public class MatrixMedian {

    // Helper: Upper-bound binary search to count numbers <= target in a sorted row
    private static int countSmallEqual(int[] row, int target) {
        int low = 0;
        int high = row.length - 1;
        int ans = row.length; // Default if all elements in the row are <= target

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (row[mid] > target) {
                ans = mid;      // First element strictly greater than target
                high = mid - 1; // Look further left for an earlier element > target
            } else {
                low = mid + 1;  // row[mid] <= target, so move right
            }
        }
        return ans; // Index of first element > target equals count of elements <= target
    }

    public static int median(int[][] Matrix) {
        int rows = Matrix.length;
        int cols = Matrix.length;

        // 1. Find global min (in 1st col) and global max (in last col)
        int low = Integer.MAX_VALUE;
        int high = Integer.MIN_VALUE;

        for (int i = 0; i < rows; i++) {
            low = Math.min(low, Matrix[i][0]);
            high = Math.max(high, Matrix[i][cols - 1]);
        }

        int required = (rows * cols) / 2;

        // 2. Binary search on the possible answer values [low..high]
        while (low <= high) {
            int mid = low + (high - low) / 2;

            // Count how many elements across all rows are <= mid
            int count = 0;
            for (int i = 0; i < rows; i++) {
                count += countSmallEqual(Matrix[i], mid);
            }

            if (count <= required) {
                low = mid + 1;  // Not enough elements <= mid; median must be larger
            } else {
                high = mid - 1; // Enough elements <= mid; try to find a smaller valid number
            }
        }

        return low;
    }

    public static void main(String[] args) {
        int[][] Matrix = {
            {1, 3, 5},
            {2, 6, 9},
            {3, 6, 9}
        };

        // Sorted elements: [1, 2, 3, 3, 5, 6, 6, 9, 9] -> Median is 5
        System.out.println(median(Matrix)); // Output: 5
    }
}

