import java.util.*;

public class  Disaster {

    static final int INF = 1_000_000_000;
    static int totalV;
    static int[][] cap;
    static int[][] flow;

    static int bfsAugment(int src, int sink) {
        int[] parent = new int[totalV];
        int[] pushed = new int[totalV];
        Arrays.fill(parent, -1);
        parent[src] = -2;
        pushed[src] = INF;

        ArrayDeque<Integer> q = new ArrayDeque<>();
        q.add(src);

        while (!q.isEmpty()) {
            int u = q.poll();
            for (int v = 0; v < totalV; v++) {
                int rem = cap[u][v] - flow[u][v];
                if (rem > 0 && parent[v] == -1) {
                    parent[v] = u;
                    pushed[v] = Math.min(pushed[u], rem);
                    if (v == sink) {
                        int cur = sink;
                        while (cur != src) {
                            int prev = parent[cur];
                            flow[prev][cur] += pushed[sink];
                            flow[cur][prev] -= pushed[sink];
                            cur = prev;
                        }
                        return pushed[sink];
                    }
                    q.add(v);
                }
            }
        }
        return 0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) {
            sc.close();
            return;
        }

        int n = sc.nextInt();
        int m = sc.nextInt();
        int sCount = sc.nextInt();
        int dCount = sc.nextInt();
        int keepDummy = sCount;

        int[] people = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            people[i] = sc.nextInt();
        }

        int[] uArr = new int[m];
        int[] vArr = new int[m];
        int[] cArr = new int[m];
        int[] tArr = new int[m];
        int[] kArr = new int[m];

        for (int i = 0; i < m; i++) {
            uArr[i] = sc.nextInt();
            vArr[i] = sc.nextInt();
            cArr[i] = sc.nextInt();
            tArr[i] = sc.nextInt();
            kArr[i] = sc.nextInt();
        }

        int[] zArr = new int[dCount];
        int[] capArr = new int[dCount];
        for (int i = 0; i < dCount; i++) {
            zArr[i] = sc.nextInt();
            capArr[i] = sc.nextInt();
        }

        int h = sc.nextInt();
        sc.close();

        int steps = h + 1;
        int baseOffset = (n + 1) * steps;
        int centerOffset = baseOffset;
        int src = centerOffset + dCount;
        int sink = src + 1;
        totalV = sink + 1;

        cap = new int[totalV][totalV];
        flow = new int[totalV][totalV];

        for (int z = 1; z <= n; z++) {
            if (people[z] > 0) {
                cap[src][z * steps] += people[z];
            }
        }

        for (int z = 1; z <= n; z++) {
            for (int t = 0; t < h; t++) {
                cap[z * steps + t][z * steps + t + 1] = INF;
            }
        }

        for (int i = 0; i < m; i++) {
            for (int t = 0; t < h && t < kArr[i]; t++) {
                int arrT = t + tArr[i];
                if (arrT <= h) {
                    cap[uArr[i] * steps + t][vArr[i] * steps + arrT] += cArr[i];
                }
            }
        }

        for (int i = 0; i < dCount; i++) {
            int cNode = centerOffset + i;
            for (int t = 0; t <= h; t++) {
                cap[zArr[i] * steps + t][cNode] = INF;
            }
            cap[cNode][sink] += capArr[i];
        }

        int totalSaved = 0;
        while (true) {
            int aug = bfsAugment(src, sink);
            if (aug == 0) break;
            totalSaved += aug;
        }

        System.out.println(totalSaved);
    }
}