package Recursion.Hard;
import java.util.*;

public class RatMaze{
    public static List<String> rats(int[][] rat, int n) {
        List<String> res = new ArrayList<>();
        
        // Edge case: start or destination is blocked
        if (rat[0][0] == 0 || rat[n - 1][n - 1] == 0) {
            return res;
        }

        dfs(0, 0, n, rat, new StringBuilder(), res);
        return res;
    }

    public static void dfs(int r, int c, int n, int[][] rat, StringBuilder sb, List<String> res) {
        // 1. Boundary check FIRST, then blocked/visited check
        if (r < 0 || r >= n || c < 0 || c >= n || rat[r][c] == 0) {
            return;
        }

        // 2. Destination reached: bottom-right corner (n-1, n-1)
        if (r == n - 1 && c == n - 1) {
            res.add(sb.toString());
            return;
        }

        // 3. Mark current cell as visited
        rat[r][c] = 0;

        // 4. Explore all 4 directions in lexicographical order (D, L, R, U) and backtrack
        sb.append('D');
        dfs(r + 1, c, n, rat, sb, res);
        sb.deleteCharAt(sb.length() - 1);

        sb.append('L');
        dfs(r, c - 1, n, rat, sb, res);
        sb.deleteCharAt(sb.length() - 1);

        sb.append('R');
        dfs(r, c + 1, n, rat, sb, res);
        sb.deleteCharAt(sb.length() - 1);

        sb.append('U');
        dfs(r - 1, c, n, rat, sb, res);
        sb.deleteCharAt(sb.length() - 1);

        // 5. Unmark visited cell (Backtrack)
        rat[r][c] = 1;
    }

    public static void main(String[] args) {
        int n = 4;
        int[][] rat = {
            {1, 0, 0, 0},
            {1, 1, 0, 1},
            {1, 1, 0, 0},
            {0, 1, 1, 1}
        };

        System.out.println(rats(rat, n)); // Output: [DDRDRR, DRDDRR]
    }
}

