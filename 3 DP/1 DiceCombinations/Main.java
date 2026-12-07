import java.io.*;
import java.util.*;

public class Main {

    static FastScanner fs = new FastScanner(System.in);
    static StringBuilder out = new StringBuilder();

    static final int MOD = 1000_000_007;

    public static void main(String[] args) throws IOException {
        solution();
        System.out.print(out);
    }

    // static int solve(int target, int[] dp) {
    // if(target == 0) {
    // return 1;
    // }
    // if(target < 0) {
    // return 0;
    // }

    // if(dp[target] != -1) return dp[target];

    // int count = 0;
    // for(int i = 1; i <= 6; i++) {
    // count += solve(target - i, dp) % MOD;
    // }
    // return dp[target] = count;
    // }

    static int solve(int target, int[] dp) {
        dp[0] = 1;
        // dp[1] = 1;
        for (int sum = 1; sum <= target; sum++) {
            for (int i = 1; i <= 6 && i <= sum; i++) {
                dp[sum] = (dp[sum] + dp[sum - i]) % MOD;
            }
        }

        return dp[target];
    }

    static void solution() throws IOException {

        // Write your solution here
        int n = fs.nextInt();
        // int n = 3;
        int[] dp = new int[n + 1]; // to store for n
        out.append(solve(n, dp));
    }

    // Fast Input
    static class FastScanner {
        BufferedReader br;
        StringTokenizer st;

        FastScanner(InputStream in) {
            br = new BufferedReader(new InputStreamReader(in));
        }

        String next() throws IOException {
            while (st == null || !st.hasMoreTokens()) {
                st = new StringTokenizer(br.readLine());
            }
            return st.nextToken();
        }

        int nextInt() throws IOException {
            return Integer.parseInt(next());
        }

        long nextLong() throws IOException {
            return Long.parseLong(next());
        }

        double nextDouble() throws IOException {
            return Double.parseDouble(next());
        }

        String nextLine() throws IOException {
            return br.readLine();
        }
    }
}
