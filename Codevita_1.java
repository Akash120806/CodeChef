
import java.util.*;

public class Codevita_1 {

    static int n, m;
    static char[][] a;
    static boolean[][] b, c, d;

    static int[] x = {-1, 0, 1, 0};
    static int[] y = {0, 1, 0, -1};

    static int[] p, q;

    static void sol() {

        boolean[] h = new boolean[n];

        for (int i = 0; i < n; i++) {
            h[i] = true;

            for (int j = 0; j < m; j++) {
                if (a[i][j] == '.') {
                    h[i] = false;
                    break;
                }
            }
        }

        boolean[] v = new boolean[m];

        for (int j = 0; j < m; j++) {
            v[j] = true;

            for (int i = 0; i < n; i++) {
                if (a[i][j] == '.') {
                    v[j] = false;
                    break;
                }
            }
        }

        b = new boolean[n][m];

        for (int j = 0; j < m; j++) {
            if (!v[j]) continue;

            for (int i = 0; i < n; i++) {
                if (j > 0 && j < m - 1 &&
                    a[i][j - 1] == 'C' &&
                    a[i][j + 1] == 'C') {
                    b[i][j] = true;
                }
            }
        }

        for (int i = 0; i < n; i++) {
            if (!h[i]) continue;

            for (int j = 0; j < m; j++) {
                if (i > 0 && i < n - 1 &&
                    a[i - 1][j] == 'C' &&
                    a[i + 1][j] == 'C') {
                    b[i][j] = true;
                }
            }
        }

        c = new boolean[n][m];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (a[i][j] == 'C' || b[i][j]) {
                    c[i][j] = true;
                }
            }
        }

        int sr = -1, sc = -1;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

                if (!c[i][j]) continue;

                int cnt = 0;

                for (int k = 0; k < 4; k++) {
                    int r = i + x[k];
                    int s = j + y[k];

                    if (r >= 0 && r < n &&
                        s >= 0 && s < m &&
                        c[r][s]) {
                        cnt++;
                    }
                }

                if (cnt == 1) {
                    sr = i;
                    sc = j;
                    break;
                }
            }

            if (sr != -1) break;
        }

        p = new int[n];
        q = new int[m];

        d = new boolean[n][m];

        int r = sr, s = sc;
        int pr = -1, ps = -1;

        while (r != -1) {

            d[r][s] = true;

            if (b[r][s] && pr != -1) {

                int z = (a[r][s] == 'C') ? 1 : -1;

                if (pr == r) {
                    q[s] += (ps < s ? 1 : -1) * z;
                } else {
                    p[r] += (pr < r ? 1 : -1) * z;
                }
            }

            int nr = -1, ns = -1;

            for (int k = 0; k < 4; k++) {

                int rr = r + x[k];
                int ss = s + y[k];

                if (rr >= 0 && rr < n &&
                    ss >= 0 && ss < m &&
                    c[rr][ss] && !d[rr][ss]) {

                    nr = rr;
                    ns = ss;
                    break;
                }
            }

            pr = r;
            ps = s;

            r = nr;
            s = ns;
        }

        int ans = 0;

        for (int i = 0; i < n; i++) {
            if (h[i]) {
                ans += Math.abs(p[i]) / 2;
            }
        }

        for (int j = 0; j < m; j++) {
            if (v[j]) {
                ans += Math.abs(q[j]) / 2;
            }
        }

        System.out.println(ans);
    }

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        n = in.nextInt();
        m = in.nextInt();

        a = new char[n][m];

        for (int i = 0; i < n; i++) {

            StringBuilder sb = new StringBuilder();

            while (sb.length() < m) {
                String s = in.next();

                for (int j = 0; j < s.length(); j++) {
                    if (!Character.isWhitespace(s.charAt(j))) {
                        sb.append(s.charAt(j));
                    }
                }
            }

            for (int j = 0; j < m; j++) {
                a[i][j] = sb.charAt(j);
            }
        }

        sol();
        in.close();
    }
}
