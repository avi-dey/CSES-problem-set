// TLE

import java.util.*;

public class Subordinates {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        // adjacency list
        List<Integer>[] tree = new ArrayList[n+1]; // 1 indexed
        for(int i = 0; i <= n; i++) {
            tree[i] = new ArrayList<>();
        }

        // reading the inputs
        // the inputs are direct subordinates of 2 to n
        for(int i = 2; i <= n; i++) {
            int x = sc.nextInt();
            tree[x].add(i); // only making directed edges
        }

        int[] ans = new int[n+1]; // 1-indexed

        solve(1, ans, tree);

        for(int i = 1; i <= n; i++) {
            System.out.print(ans[i] + " ");
        }
        sc.close();
    }

    private static int solve(int curr, int[] ans, List<Integer>[] tree) {
        int count = 0;
        for(int child : tree[curr]) {
            count += 1 + solve(child, ans, tree);
        }
        ans[curr] = count;
        return count;
    }
}