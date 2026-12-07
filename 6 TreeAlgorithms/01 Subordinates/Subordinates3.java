// this solution is the solution of https://github.com/kartik8800/CSES/blob/master/Subordinates
// I converted his c++ solution to java

// still TLE


import java.util.*;
import java.io.*;

public class Subordinates3 {

    static List<Integer>[] tree = new ArrayList[200001];

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(br);
        PrintWriter pw = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));

        for (int i = 0; i <= 200000; i++) {
            tree[i] = new ArrayList<>();
        }

        st.nextToken();
        int n = (int) st.nval;

        int[] ans = new int[n + 1];

        for (int i = 2; i <= n; i++) {
            st.nextToken();
            int x = (int) st.nval;
            tree[x].add(i);  // bidirectional, same as C++
            tree[i].add(x);
        }

        solve(1, 0, ans);

        for (int i = 1; i <= n; i++) {
            pw.print(ans[i]);
            pw.print(' ');
        }
        pw.flush();
        pw.close();
    }

    private static void solve(int src, int par, int[] ans) {
        int subords = 0;
        for (int child : tree[src]) {
            if (child != par) {
                solve(child, src, ans);
                subords += (1 + ans[child]);
            }
        }
        ans[src] = subords;
    }
}