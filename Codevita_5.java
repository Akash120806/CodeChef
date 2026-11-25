
import java.util.*;

public class Codevita_5 {

    static int n, m;
    static int[][] a;
    static boolean[][] b;

    static int[] x = {-1, -1, -1, 0, 0, 1, 1, 1};
    static int[] y = {-1, 0, 1, -1, 1, -1, 0, 1};

    static boolean check(int r, int c) {
        return r >= 0 && r < n &&
               c >= 0 && c < m &&
               !b[r][c];
    }

    static int find(int r, int c, int nr, int nc) {

        int mx = a[r][c];

        for (int i = 0; i < 8; i++) {

            int p = r + x[i];
            int q = c + y[i];

            if (!check(p, q))
                continue;

            if (p == nr && q == nc)
                continue;

            mx = Math.max(mx, a[p][q]);
        }

        return Math.max(0, mx - a[nr][nc] + 1);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        n = sc.nextInt();
        m = sc.nextInt();

        a = new int[n][m];
        b = new boolean[n][m];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                a[i][j] = sc.nextInt();
            }
        }

        int sr = sc.nextInt() - 1;
        int st = sc.nextInt() - 1;

        int er = sc.nextInt() - 1;
        int et = sc.nextInt() - 1;

        int k = sc.nextInt();

        for (int i = 0; i < k; i++) {
            int r = sc.nextInt() - 1;
            int c = sc.nextInt() - 1;
            b[r][c] = true;
        }

        int[][] d = new int[n][m];

        for (int[] row : d) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (p, q) -> Integer.compare(p[0], q[0])
        );

        d[sr][st] = 0;
        pq.add(new int[]{0, sr, st});

        while (!pq.isEmpty()) {

            int[] cur = pq.poll();

            int val = cur[0];
            int r = cur[1];
            int c = cur[2];

            if (val != d[r][c])
                continue;

            if (r == er && c == et) {
                System.out.println(val);
                return;
            }

            for (int i = 0; i < 8; i++) {

                int nr = r + x[i];
                int nc = c + y[i];

                if (!check(nr, nc))
                    continue;

                int add = find(r, c, nr, nc);
                int nd = val + add;

                if (nd < d[nr][nc]) {

                    d[nr][nc] = nd;
                    pq.add(new int[]{nd, nr, nc});
                }
            }
        }

        System.out.println("Impossible");
    }
}
