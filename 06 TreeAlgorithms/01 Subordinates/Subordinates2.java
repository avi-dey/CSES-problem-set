// Looking at your code, the logic is correct but the I/O is the bottleneck. Scanner is notoriously slow for competitive programming. Switch to BufferedReader + StreamTokenizer (or PrintWriter for output), which is significantly faster.

// still TLE

import java.util.*;
import java.io.*;

public class Subordinates2 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(br);
        PrintWriter pw = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));

        st.nextToken();
        int n = (int) st.nval;

        List<Integer>[] tree = new ArrayList[n + 1];
        for (int i = 0; i <= n; i++) {
            tree[i] = new ArrayList<>();
        }

        for (int i = 2; i <= n; i++) {
            st.nextToken();
            int x = (int) st.nval;
            tree[x].add(i);
        }

        int[] ans = new int[n + 1];
        solve(1, ans, tree);

        for (int i = 1; i <= n; i++) {
            pw.print(ans[i]);
            if (i < n) pw.print(' ');
        }
        pw.println();
        pw.flush();
        pw.close();
    }

    private static int solve(int curr, int[] ans, List<Integer>[] tree) {
        int count = 0;
        for (int child : tree[curr]) {
            count += 1 + solve(child, ans, tree);
        }
        ans[curr] = count;
        return count;
    }
}