import java.util.*;

public class Tunnels {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;

        int n = sc.nextInt();
        int m = sc.nextInt();
        int cap = sc.nextInt();
        int k = sc.nextInt();

        // each road: {u, v, time, o2Needed}
        int[][] roads = new int[m][4];
        for (int i = 0; i < m; i++) {
            roads[i][0] = sc.nextInt();
            roads[i][1] = sc.nextInt();
            roads[i][2] = sc.nextInt();
            roads[i][3] = sc.nextInt();
        }

        int[] workers = new int[k];
        for (int i = 0; i < k; i++) {
            workers[i] = sc.nextInt();
        }

        boolean[] refill = new boolean[n + 1];
        if (sc.hasNextInt()) {
            int rCnt = sc.nextInt();
            for (int i = 0; i < rCnt; i++) {
                if (sc.hasNextInt()) {
                    refill[sc.nextInt()] = true;
                }
            }
        }

        int cCnt = 0;
        if (sc.hasNextInt()) {
            cCnt = sc.nextInt();
        }
        int[] cU = new int[cCnt];
        int[] cV = new int[cCnt];
        for (int i = 0; i < cCnt; i++) {
            cU[i] = sc.nextInt();
            cV[i] = sc.nextInt();
        }

        int start = sc.nextInt();
        int exit = sc.nextInt();
        sc.close();

        // build adjacency list: {nextRoom, time, o2Needed, collapseIdx (-1 if normal)}
        List<int[]>[] adj = new ArrayList[n + 1];
        for (int i = 1; i <= n; i++) {
            adj[i] = new ArrayList<>();
        }

        for (int i = 0; i < m; i++) {
            int u = roads[i][0];
            int v = roads[i][1];
            int t = roads[i][2];
            int ox = roads[i][3];

            int cIdx = -1;
            for (int j = 0; j < cCnt; j++) {
                if ((cU[j] == u && cV[j] == v) || (cU[j] == v && cV[j] == u)) {
                    cIdx = j;
                    break;
                }
            }

            adj[u].add(new int[]{v, t, ox, cIdx});
            adj[v].add(new int[]{u, t, ox, cIdx});
        }

        int[] wMaskAtRoom = new int[n + 1];
        for (int i = 0; i < k; i++) {
            wMaskAtRoom[workers[i]] |= (1 << i);
        }

        int allWorkers = (1 << k) - 1;
        int totalCollapses = 1 << cCnt;

        int[][][][] dist = new int[n + 1][cap + 1][1 << k][totalCollapses];
        for (int i = 0; i <= n; i++) {
            for (int o = 0; o <= cap; o++) {
                for (int w = 0; w < (1 << k); w++) {
                    Arrays.fill(dist[i][o][w], Integer.MAX_VALUE);
                }
            }
        }

        int initO2 = refill[start] ? cap : cap;
        int initW = wMaskAtRoom[start];

        // state: {room, o2, workerMask, collapseMask, timeSoFar}
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[4], b[4]));
        dist[start][initO2][initW][0] = 0;
        pq.add(new int[]{start, initO2, initW, 0, 0});

        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int room = cur[0];
            int o2 = cur[1];
            int wMask = cur[2];
            int cMask = cur[3];
            int timeSoFar = cur[4];

            if (timeSoFar > dist[room][o2][wMask][cMask]) continue;

            if (room == exit && wMask == allWorkers) {
                System.out.println(timeSoFar);
                return;
            }

            for (int[] edge : adj[room]) {
                int nxt = edge[0];
                int tCost = edge[1];
                int oCost = edge[2];
                int cIdx = edge[3];

                if (o2 < oCost) continue;

                int nxtCMask = cMask;
                if (cIdx != -1) {
                    if ((cMask & (1 << cIdx)) != 0) continue; // already collapsed
                    nxtCMask = cMask | (1 << cIdx);
                }

                int nxtO2 = o2 - oCost;
                int nxtWMask = wMask | wMaskAtRoom[nxt];

                // rescue happens on entry, then refill if this room is a station
                if (refill[nxt]) {
                    nxtO2 = cap;
                }

                int nxtTime = timeSoFar + tCost;
                if (nxtTime < dist[nxt][nxtO2][nxtWMask][nxtCMask]) {
                    dist[nxt][nxtO2][nxtWMask][nxtCMask] = nxtTime;
                    pq.add(new int[]{nxt, nxtO2, nxtWMask, nxtCMask, nxtTime});
                }
            }
        }

        System.out.println(-1);
    }
}