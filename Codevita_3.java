
import java.util.*;

public class Codevita_3{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        String[] name = new String[n];
        int[] a = new int[n];

        HashMap<String, Integer> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            name[i] = sc.next();
            map.put(name[i], i);
        }

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int f = sc.nextInt();
        int[][] fr = new int[f][2];

        boolean[] sp = new boolean[n];

        for (int i = 0; i < f; i++) {
            fr[i][0] = map.get(sc.next());
            fr[i][1] = map.get(sc.next());

            sp[fr[i][0]] = true;
            sp[fr[i][1]] = true;
        }

        int r = sc.nextInt();
        int[][] rv = new int[r][2];

        for (int i = 0; i < r; i++) {
            rv[i][0] = map.get(sc.next());
            rv[i][1] = map.get(sc.next());

            sp[rv[i][0]] = true;
            sp[rv[i][1]] = true;
        }

        int limit = sc.nextInt();

        ArrayList<Integer> list = new ArrayList<>();
        int[] id = new int[n];

        Arrays.fill(id, -1);

        for (int i = 0; i < n; i++) {
            if (sp[i]) {
                id[i] = list.size();
                list.add(i);
            }
        }

        ArrayList<Integer> other = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            if (!sp[i]) {
                other.add(a[i]);
            }
        }

        Collections.sort(other);

        int s = list.size();
        int[] cost = new int[s];

        for (int i = 0; i < s; i++) {
            cost[i] = a[list.get(i)];
        }

        int[][] x = new int[f][2];
        int[][] y = new int[r][2];

        for (int i = 0; i < f; i++) {
            x[i][0] = id[fr[i][0]];
            x[i][1] = id[fr[i][1]];
        }

        for (int i = 0; i < r; i++) {
            y[i][0] = id[rv[i][0]];
            y[i][1] = id[rv[i][1]];
        }

        int ans = 0;

        for (int mask = 0; mask < (1 << s); mask++) {

            int sum = 0;
            int cnt = 0;

            for (int i = 0; i < s; i++) {
                if ((mask & (1 << i)) != 0) {
                    sum += cost[i];
                    cnt++;
                }
            }

            if (sum > limit) continue;

            boolean ok = true;

       
            for (int[] p : x) {

                boolean u = (mask & (1 << p[0])) != 0;
                boolean v = (mask & (1 << p[1])) != 0;

                if (u != v) {
                    ok = false;
                    break;
                }
            }

            if (!ok) continue;

       
            for (int[] p : y) {

                boolean u = (mask & (1 << p[0])) != 0;
                boolean v = (mask & (1 << p[1])) != 0;

                if (u && v) {
                    ok = false;
                    break;
                }
            }

            if (!ok) continue;

            int cur = cnt;

            for (int val : other) {
                if (sum + val <= limit) {
                    sum += val;
                    cur++;
                } else {
                    break;
                }
            }

            ans = Math.max(ans, cur);
        }

        System.out.println(ans);
    }
}
