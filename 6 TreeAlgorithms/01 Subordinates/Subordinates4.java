// same as Subordinates.java solution but instead of recursive dfs, we have done iterative stack based dsa


import java.util.*;
import java.io.*;

public class Subordinates4 {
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

    private static void solve(int root, int[] ans, List<Integer>[] tree) {
        Deque<int[]> stack = new ArrayDeque<>(); // {node, parentNode}
        stack.push(new int[]{root, -1});

        List<Integer> order = new ArrayList<>();
        int[] parent = new int[ans.length];
        Arrays.fill(parent, -1);

        // push nodes in DFS order, process children first
        while (!stack.isEmpty()) {
            int[] curr = stack.pop();
            int node = curr[0];
            order.add(node);
            for (int child : tree[node]) {
                parent[child] = node;
                stack.push(new int[]{child, node});
            }
        }

        // process in reverse (children before parents)
        Collections.reverse(order);
        for (int node : order) {
            ans[node] = 0;
            for (int child : tree[node]) {
                ans[node] += 1 + ans[child];
            }
        }
    }
}