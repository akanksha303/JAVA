import java.util.*;

public class Avail {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        if (!in.hasNextInt()) return;

        int rSize = in.nextInt();
        int cSize = in.nextInt();
        char[][] g = new char[rSize][cSize];
        int gx = 0, gy = 0;

        for (int i = 0; i < rSize; i++) {
            String row = in.next();
            for (int j = 0; j < cSize; j++) {
                g[i][j] = row.charAt(j);
                if (g[i][j] == '+') {
                    gx = i;
                    gy = j;
                }
            }
        }

        Map<String, Integer> dirMap = new HashMap<>();
        dirMap.put("N", 0);
        dirMap.put("NE", 1);
        dirMap.put("E", 2);
        dirMap.put("SE", 3);
        dirMap.put("S", 4);
        dirMap.put("SW", 5);
        dirMap.put("W", 6);
        dirMap.put("NW", 7);

        int[] dr = {-1, -1, 0, 1, 1, 1, 0, -1};
        int[] dc = {0, 1, 1, 1, 0, -1, -1, -1};

        int curDir = dirMap.get(in.next());
        int k = in.nextInt();

        int[] pr = new int[k];
        int[] pc = new int[k];
        int[] vr = new int[k];
        int[] vc = new int[k];
        for (int i = 0; i < k; i++) {
            pr[i] = in.nextInt();
            pc[i] = in.nextInt();
            vr[i] = in.nextInt();
            vc[i] = in.nextInt();
        }

        int dCnt = in.nextInt();
        int[] dep = new int[k];
        for (int i = 0; i < dCnt; i++) {
            int x = in.nextInt() - 1;
            int y = in.nextInt() - 1;
            dep[y] |= (1 << x);
        }

        int rotCost = in.nextInt();
        int fireCost = in.nextInt();
        int cool = in.nextInt();
        int endT = in.nextInt();
        in.close();

        int[][] posR = new int[endT + 1][k];
        int[][] posC = new int[endT + 1][k];

        for (int i = 0; i < k; i++) {
            int x = pr[i], y = pc[i], dx = vr[i], dy = vc[i];
            posR[0][i] = x;
            posC[0][i] = y;
            for (int t = 1; t <= endT; t++) {
                int nx = x + dx;
                if (rSize == 1) nx = 0;
                else if (nx < 0) { nx = -nx; dx = -dx; }
                else if (nx >= rSize) { nx = 2 * (rSize - 1) - nx; dx = -dx; }

                int ny = y + dy;
                if (cSize == 1) ny = 0;
                else if (ny < 0) { ny = -ny; dy = -dy; }
                else if (ny >= cSize) { ny = 2 * (cSize - 1) - ny; dy = -dy; }

                x = nx; y = ny;
                posR[t][i] = x;
                posC[t][i] = y;
            }
        }

        int inf = 1000000000;
        int full = (1 << k) - 1;
        int[][][] memo = new int[1 << k][8][endT + 2];
        for (int[][] a : memo) {
            for (int[] b : a) {
                Arrays.fill(b, -1);
            }
        }

        int ans = go(0, curDir, 0, full, k, endT, rotCost, fireCost, cool, inf,
                gx, gy, rSize, cSize, g, posR, posC, dr, dc, dep, memo);
        System.out.println(ans >= inf ? -1 : ans);
    }

    static int go(int mask, int dir, int t0, int full, int k, int endT,
                  int rotCost, int fireCost, int cool, int inf,
                  int gx, int gy, int rSize, int cSize, char[][] g,
                  int[][] posR, int[][] posC, int[] dr, int[] dc,
                  int[] dep, int[][][] memo) {
        if (mask == full) return 0;
        if (t0 > endT) return inf;
        if (memo[mask][dir][t0] != -1) return memo[mask][dir][t0];

        int res = inf;
        for (int i = 0; i < k; i++) {
            if ((mask & (1 << i)) != 0) continue;
            if ((mask & dep[i]) != dep[i]) continue;

            for (int t = t0; t <= endT; t++) {
                int[] hit = canSee(t, i, gx, gy, rSize, cSize, g, posR, posC, dr, dc);
                if (hit[0] == -1) continue;

                int nd = hit[0];
                int diff = Math.abs(dir - nd);
                int steps = Math.min(diff, 8 - diff);
                int fireAt = Math.max(t, t0 + steps);
                if (fireAt > endT) continue;

                int[] hit2 = canSee(fireAt, i, gx, gy, rSize, cSize, g, posR, posC, dr, dc);
                if (hit2[0] != nd) continue;

                int cost = steps * rotCost + hit2[1] * fireCost;
                int nextT = (steps == 0 && cool == 0) ? fireAt : fireAt + cool;
                if (nextT > endT + 1) nextT = endT + 1;

                int nxt = go(mask | (1 << i), nd, nextT, full, k, endT,
                        rotCost, fireCost, cool, inf, gx, gy, rSize, cSize,
                        g, posR, posC, dr, dc, dep, memo);
                if (nxt < inf) {
                    res = Math.min(res, cost + nxt);
                }
            }
        }
        return memo[mask][dir][t0] = res;
    }

    static int[] canSee(int t, int idx, int gx, int gy, int rSize, int cSize,
                        char[][] g, int[][] posR, int[][] posC, int[] dr, int[] dc) {
        int tr = posR[t][idx];
        int tc = posC[t][idx];
        if (tr == gx && tc == gy) return new int[]{-1, -1};

        int dRow = tr - gx;
        int dCol = tc - gy;

        for (int d = 0; d < 8; d++) {
            int stepR = dr[d];
            int stepC = dc[d];
            int dist = -1;

            if (stepR == 0 && dRow == 0 && stepC != 0 && dCol % stepC == 0 && dCol / stepC >= 1) {
                dist = dCol / stepC;
            } else if (stepC == 0 && dCol == 0 && stepR != 0 && dRow % stepR == 0 && dRow / stepR >= 1) {
                dist = dRow / stepR;
            } else if (stepR != 0 && stepC != 0 && dRow % stepR == 0 && dCol % stepC == 0) {
                int a = dRow / stepR;
                int b = dCol / stepC;
                if (a >= 1 && a == b) dist = a;
            }

            if (dist != -1) {
                boolean wall = false;
                for (int s = 1; s < dist; s++) {
                    if (g[gx + s * stepR][gy + s * stepC] == '#') {
                        wall = true;
                        break;
                    }
                }
                if (!wall) return new int[]{d, dist};
            }
        }
        return new int[]{-1, -1};
    }
}