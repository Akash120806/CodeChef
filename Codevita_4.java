
import java.util.*;

public class Codevita_4 {

    static int n;
    static List<int[]> loops;
    static List<Integer>[] graph;

    static void findLoop(int st, int u, ArrayList<Integer> path,
                         boolean[] used) {

        for (int v : graph[u]) {

            if (v == st && path.size() >= 3) {

                if (path.get(1) < path.get(path.size() - 1)) {

                    int[] a = new int[path.size()];

                    for (int i = 0; i < path.size(); i++) {
                        a[i] = path.get(i);
                    }

                    loops.add(a);
                }

            } else if (v > st && !used[v]) {

                used[v] = true;
                path.add(v);

                findLoop(st, v, path, used);

                path.remove(path.size() - 1);
                used[v] = false;
            }
        }
    }

    static String getKey(List<int[]> edges) {

        ArrayList<String> list = new ArrayList<>();

        for (int[] e : edges) {

            int x = Math.min(e[0], e[1]);
            int y = Math.max(e[0], e[1]);

            list.add(x + "," + y);
        }

        Collections.sort(list);

        return String.join(";", list);
    }

    static List<int[]> rotate(List<int[]> edges, int[] loop, int dir) {

        int[] pos = new int[n + 1];

        for (int i = 0; i <= n; i++) {
            pos[i] = i;
        }

        int len = loop.length;

        for (int i = 0; i < len; i++) {
            int j = (i + dir + len) % len;
            pos[loop[i]] = loop[j];
        }

        List<int[]> ans = new ArrayList<>();

        for (int[] e : edges) {
            ans.add(new int[]{
                pos[e[0]],
                pos[e[1]]
            });
        }

        return ans;
    }

    static List<int[]> getLoops(List<int[]> edges) {

        graph = new ArrayList[n + 1];

        for (int i = 0; i <= n; i++) {
            graph[i] = new ArrayList<>();
        }

        for (int[] e : edges) {
            graph[e[0]].add(e[1]);
            graph[e[1]].add(e[0]);
        }

        loops = new ArrayList<>();

        for (int i = 1; i <= n; i++) {

            boolean[] used = new boolean[n + 1];
            ArrayList<Integer> path = new ArrayList<>();

            used[i] = true;
            path.add(i);

            findLoop(i, i, path, used);
        }

        return loops;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int e = sc.nextInt();

        List<int[]> start = new ArrayList<>();
        List<int[]> end = new ArrayList<>();

        n = 0;

        for (int i = 0; i < 2 * e; i++) {

            int x = sc.nextInt();
            int y = sc.nextInt();

            n = Math.max(n, Math.max(x, y));

            if (i < e) {
                start.add(new int[]{x, y});
            } else {
                end.add(new int[]{x, y});
            }
        }

        String target = getKey(end);

        Queue<List<int[]>> q = new LinkedList<>();

        HashMap<String, Integer> vis = new HashMap<>();

        String first = getKey(start);

        q.add(start);
        vis.put(first, 0);

        while (!q.isEmpty()) {

            List<int[]> cur = q.poll();

            String key = getKey(cur);
            int steps = vis.get(key);

            if (key.equals(target)) {
                System.out.println(steps);
                return;
            }

            List<int[]> all = getLoops(cur);

            for (int[] loop : all) {

                for (int d : new int[]{1, -1}) {

                    List<int[]> next = rotate(cur, loop, d);

                    String s = getKey(next);

                    if (!vis.containsKey(s)) {
                        vis.put(s, steps + 1);
                        q.add(next);
                    }
                }
            }
        }

        System.out.println(-1);
    }
}

