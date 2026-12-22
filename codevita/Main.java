import java.util.*;

public class Main {

    static final int[][] MOVES = {
        {-1, 0}, {1, 0}, {0, -1}, {0, 1}
    };

    static class Entry implements Comparable<Entry> {
        int r, c, air, mask, time;

        Entry(int r, int c, int air, int mask, int time) {
            this.r = r;
            this.c = c;
            this.air = air;
            this.mask = mask;
            this.time = time;
        }

        public int compareTo(Entry o) {
            return Integer.compare(this.time, o.time);
        }
    }

    static boolean gateClosed(char ch, int mask, int k) {
        if (ch >= 'A' && ch <= 'E') {
            int idx = ch - 'A';
            return idx < k && (mask & (1 << idx)) == 0;
        }
        return false;
    }

    static int pressSwitch(char ch, int mask, int k) {
        if (ch >= 'a' && ch <= 'e') {
            int idx = ch - 'a';
            if (idx < k) {
                mask = mask | (1 << idx);
            }
        }
        return mask;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) {
            sc.close();
            return;
        }

        int n = sc.nextInt();
        int m = sc.nextInt();
        int maxAir = sc.nextInt();
        int k = sc.nextInt();

        char[][] grid = new char[n][m];
        int sr = -1, scStart = -1;

        int row = 0;
        while (row < n) {
            String s = sc.next();
            for (int col = 0; col < m; col++) {
                char ch = s.charAt(col);
                grid[row][col] = ch;
                if (ch == 'S') {
                    sr = row;
                    scStart = col;
                }
            }
            row++;
        }
        sc.close();

        if (sr == -1) {
            System.out.println(-1);
            return;
        }

        int totalMasks = 1 << k;
        int[][][][] dist = new int[n][m][maxAir + 1][totalMasks];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                for (int a = 0; a <= maxAir; a++) {
                    Arrays.fill(dist[i][j][a], Integer.MAX_VALUE);
                }
            }
        }

        PriorityQueue<Entry> pq = new PriorityQueue<>();
        dist[sr][scStart][maxAir][0] = 0;
        pq.add(new Entry(sr, scStart, maxAir, 0, 0));

        while (!pq.isEmpty()) {
            Entry cur = pq.poll();

            if (cur.time > dist[cur.r][cur.c][cur.air][cur.mask]) {
                continue;
            }

            if (grid[cur.r][cur.c] == 'X') {
                System.out.println(cur.time);
                return;
            }

            for (int[] dir : MOVES) {
                int nr = cur.r + dir[0];
                int nc = cur.c + dir[1];

                if (nr < 0 || nr >= n || nc < 0 || nc >= m) {
                    continue;
                }

                char cell = grid[nr][nc];
                if (cell == '#' || gateClosed(cell, cur.mask, k)) {
                    continue;
                }

                int nextAir = cur.air;
                int cost = 1;

                if (cell == 'F') {
                    if (cur.air == 0) {
                        continue;
                    }
                    nextAir = cur.air - 1;
                    cost = 2;
                } else if (cell == 'M') {
                    cost = 3;
                } else if (cell == 'O') {
                    nextAir = maxAir;
                }

                int nextMask = pressSwitch(cell, cur.mask, k);
                int nextTime = cur.time + cost;

                if (nextTime < dist[nr][nc][nextAir][nextMask]) {
                    dist[nr][nc][nextAir][nextMask] = nextTime;
                    pq.add(new Entry(nr, nc, nextAir, nextMask, nextTime));
                }
            }
        }

        System.out.println(-1);
    }
}