
import java.util.*;
import java.io.*;

public class codevita6 {

    static String[] bits = new String[10];
    static List<String> exp = new ArrayList<>();
    static Map<String, String> mp = new HashMap<>();
    static int p = 0;

    static String get(List<String> rows, int start, int col) {
        StringBuilder s = new StringBuilder();

        for (int i = 0; i < 3; i++) {
            String row = rows.get(start + i);

            for (int j = 0; j < 3; j++) {
                int x = col + j;

                if (x < row.length() && row.charAt(x) != ' ')
                    s.append('1');
                else
                    s.append('0');
            }
        }

        return s.toString();
    }

    static String peek() {
        if (p < exp.size())
            return exp.get(p);

        return "";
    }

    static String value() {
        if (peek().equals("(")) {
            p++;
            String a = and();
            p++;
            return a;
        }

        StringBuilder s = new StringBuilder();

        while (p < exp.size() &&
               exp.get(p).length() == 1 &&
               Character.isDigit(exp.get(p).charAt(0))) {

            int d = exp.get(p).charAt(0) - '0';
            s.append(bits[d]);
            p++;
        }

        return s.toString();
    }

    static String not() {
        if (peek().equals("!")) {
            p++;

            String a = not();
            StringBuilder s = new StringBuilder();

            for (int i = 0; i < a.length(); i++) {
                s.append(a.charAt(i) == '1' ? '0' : '1');
            }

            return s.toString();
        }

        return value();
    }

    static String or() {
        String a = not();

        while (peek().equals("|")) {
            p++;
            String b = not();
            a = combine(a, b, false);
        }

        return a;
    }

    static String and() {
        String a = or();

        while (peek().equals("&")) {
            p++;
            String b = or();
            a = combine(a, b, true);
        }

        return a;
    }

    static String combine(String a, String b, boolean isAnd) {
        int n = Math.max(a.length(), b.length());

        while (a.length() < n)
            a = "0" + a;

        while (b.length() < n)
            b = "0" + b;

        StringBuilder s = new StringBuilder();

        for (int i = 0; i < n; i++) {
            char x = a.charAt(i);
            char y = b.charAt(i);

            if (isAnd)
                s.append(x == '1' && y == '1' ? '1' : '0');
            else
                s.append(x == '1' || y == '1' ? '1' : '0');
        }

        return s.toString();
    }

    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in));

        List<String> raw = new ArrayList<>();
        String line;

        while ((line = br.readLine()) != null) {
            raw.add(line.replace("\r", ""));
        }

        List<String> rows = new ArrayList<>();

        boolean spaced = raw.size() >= 17;

        for (int i = 1; i < 17 && spaced; i += 2) {
            if (!raw.get(i).isEmpty())
                spaced = false;
        }

        if (spaced) {
            for (int i = 0; i < 17; i += 2)
                rows.add(raw.get(i));
        } else {
            for (int i = 0; i < 9; i++)
                rows.add(i < raw.size() ? raw.get(i) : "");
        }

        for (int i = 0; i < 10; i++) {
            bits[i] = get(rows, 0, i * 3);
            mp.put(bits[i], String.valueOf(i));
        }

        String[] op = {"|", "&", "!", "(", ")"};

        for (int i = 0; i < 5; i++) {
            mp.put(get(rows, 3, i * 3), op[i]);
        }

        int width = 0;

        for (int i = 6; i < 9; i++)
            width = Math.max(width, rows.get(i).length());

        int n = (width + 2) / 3;

        for (int i = 0; i < n; i++) {
            String k = get(rows, 6, i * 3);
            String s = mp.get(k);

            if (s != null)
                exp.add(s);
        }

        String ans = and();

        while (ans.length() % 9 != 0)
            ans = "0" + ans;

        StringBuilder out = new StringBuilder();

        for (int i = 0; i < ans.length(); i += 9) {
            String k = ans.substring(i, i + 9);

            for (int j = 0; j < 10; j++) {
                if (bits[j].equals(k)) {
                    out.append(j);
                    break;
                }
            }
        }

        System.out.println(out);
    }
}
