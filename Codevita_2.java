
import java.util.*;

public class Codevita_2 {

    static int n, m, k;
    static char[][] a;

    static boolean valid(int r, int c, int d) {

        if (d == 0) {
            if (r < 0 || r >= n || c < 0 || c + k > m)
                return false;

            for (int j = c; j < c + k; j++) {
                if (a[r][j] == 'B')
                    return false;
            }
        } 
        else {
            if (r < 0 || r + k > n || c < 0 || c >= m)
                return false;

            for (int i = r; i < r + k; i++) {
                if (a[i][c] == 'B')
                    return false;
            }
        }

        return true;
    }

    static boolean free(int r, int c) {

        if (r < 0 || c < 0 || r + k > n || c + k > m)
            return false;

        for (int i = r; i < r + k; i++) {
            for (int j = c; j < c + k; j++) {
                if (a[i][j] == 'B')
                    return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        n = sc.nextInt();
        m = sc.nextInt();

        if (n == 0 || m == 0) {
            System.out.println("Impossible");
            return;
        }

        a = new char[n][m];

        int sr = n, scc = m;
        int er = n, ecc = m;

        int minR = n, maxR = -1;
        int minC = m, maxC = -1;

        int minX = n, maxX = -1;
        int minY = m, maxY = -1;

        // Read both space-separated and continuous row input
        int cnt = 0;

        while (cnt < n * m) {

            String s = sc.next();

            for (int j = 0; j < s.length() && cnt < n * m; j++) {

                int r = cnt / m;
                int c = cnt % m;

                a[r][c] = s.charAt(j);
                cnt++;

                if (a[r][c] == 'l') {
                    minR = Math.min(minR, r);
                    maxR = Math.max(maxR, r);
                    minC = Math.min(minC, c);
                    maxC = Math.max(maxC, c);
                }

                if (a[r][c] == 'L') {
                    minX = Math.min(minX, r);
                    maxX = Math.max(maxX, r);
                    minY = Math.min(minY, c);
                    maxY = Math.max(maxY, c);
                }
            }
        }

        k = Math.max(maxR - minR + 1, maxC - minC + 1);

        sr = minR;
        scc = minC;

        er = minX;
        ecc = minY;

        int sd = (minR == maxR) ? 0 : 1;
        int ed = (minX == maxX) ? 0 : 1;

        boolean[][][] vis = new boolean[n][m][2];

        Queue<int[]> q = new LinkedList<>();

        q.add(new int[]{sr, scc, sd, 0});
        vis[sr][scc][sd] = true;

        int[] dr = {1, -1, 0, 0};
        int[] dc = {0, 0, 1, -1};

        while (!q.isEmpty()) {

            int[] cur = q.poll();

            int r = cur[0];
            int c = cur[1];
            int d = cur[2];
            int ans = cur[3];

            if (r == er && c == ecc && d == ed) {
                System.out.println(ans);
                return;
            }

            // Move in four directions
            for (int i = 0; i < 4; i++) {

                int nr = r + dr[i];
                int nc = c + dc[i];

                if (valid(nr, nc, d) && !vis[nr][nc][d]) {

                    vis[nr][nc][d] = true;

                    q.add(new int[]{nr, nc, d, ans + 1});
                }
            }

            // Rotation
            if (d == 0) {

                // Horizontal to vertical
                for (int x : new int[]{r - k + 1, r}) {

                    if (free(x, c)) {

                        int[][] pos = {
                            {x, c},
                            {x, c + k - 1}
                        };

                        for (int[] p : pos) {

                            int nr = p[0];
                            int nc = p[1];

                            if (valid(nr, nc, 1) && !vis[nr][nc][1]) {

                                vis[nr][nc][1] = true;

                                q.add(new int[]{nr, nc, 1, ans + 1});
                            }
                        }
                    }
                }

            } else {

                // Vertical to horizontal
                for (int x : new int[]{c - k + 1, c}) {

                    if (free(r, x)) {

                        int[][] pos = {
                            {r, x},
                            {r + k - 1, x}
                        };

                        for (int[] p : pos) {

                            int nr = p[0];
                            int nc = p[1];

                            if (valid(nr, nc, 0) && !vis[nr][nc][0]) {

                                vis[nr][nc][0] = true;

                                q.add(new int[]{nr, nc, 0, ans + 1});
                            }
                        }
                    }
                }
            }
        }

        System.out.println("Impossible");
    }
}
