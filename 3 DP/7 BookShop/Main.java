import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
// import java.util.Arrays;

public class Main {

    private static final int MOD = 1_000_000_007;
    private static final int UNCOMPUTED = -1;
    private static final int INF = Integer.MAX_VALUE/2; // /2 because in cases of addition it won't give us IntegerLimitOverflow error

    public static void main(String[] args) throws IOException {
        FastReader in = new FastReader(System.in);
        PrintWriter out = new PrintWriter(System.out);
        solution(in, out);
        out.flush();
    }

    // private static int solve(int remaining, int index, int n, int[] price, int[] pages, int[][] dp) {
    //     if(index >= n || remaining == 0) return 0;
    //     if(dp[remaining][index] != UNCOMPUTED) return dp[remaining][index];

    //     if(price[index] > remaining) {
    //         return dp[remaining][index] = solve(remaining, index+1, n, price, pages, dp);
    //     }
    //     //else price[index] <= remaining
    //     int take = pages[index] + solve(remaining - price[index], index + 1, n, price, pages, dp);
    //     int skip = solve(remaining, index + 1, n, price, pages, dp);
    //     return dp[remaining][index] = Math.max(take, skip);
    // }

    private static void solution(FastReader in, PrintWriter out) throws IOException {
        // reading inputs
        int n = in.nextInt();
        int x = in.nextInt();
        //price[]
        int[] price = new int[n];
        for(int i = 0; i < n; i++) {
            price[i] = in.nextInt();
        }
        //pages[]
        int[] pages = new int[n];
        for(int i = 0; i < n; i++) {
            pages[i] = in.nextInt();
        }


        // solution starts here
        // memoization
        // int[][] dp = new int[x+1][n];
        // for(int[] a : dp) Arrays.fill(a, UNCOMPUTED);
        // out.println(solve(x, 0, n, price, pages, dp));

        // Tabulation
        int[][] dp = new int[n+1][x+1];
        //base case already constructed thanks to java by default zeroes
        for(int i = 1; i <= n; i++) {
            for(int j = 1; j <= x; j++) {
                if(price[i-1] > j) {
                    dp[i][j] = dp[i-1][j];
                }
                else {
                    dp[i][j] = Math.max(
                        pages[i-1] + dp[i-1][j-price[i-1]],
                        dp[i-1][j]
                    );
                }
            }
        }
        out.println(dp[n][x]);
    }

    private static class FastReader {
        private static final int BUFFER_SIZE = 1 << 16;
        private final DataInputStream stream;
        private final byte[] buffer = new byte[BUFFER_SIZE];
        private int bufferPointer = 0;
        private int bytesRead = 0;

        FastReader(InputStream inputStream) {
            this.stream = new DataInputStream(inputStream);
        }

        private byte read() throws IOException {
            if (bufferPointer == bytesRead) {
                fillBuffer();
            }
            return buffer[bufferPointer++];
        }

        private void fillBuffer() throws IOException {
            bytesRead = stream.read(buffer, 0, BUFFER_SIZE);
            bufferPointer = 0;
            if (bytesRead == -1) {
                bytesRead = 0;
                buffer[0] = -1;
            }
        }

        int nextInt() throws IOException {
            return (int) nextLong();
        }

        long nextLong() throws IOException {
            long result = 0;
            byte c = read();
            while (c <= ' ') {
                c = read();
            }
            boolean negative = (c == '-');
            if (negative) {
                c = read();
            }
            while (c >= '0' && c <= '9') {
                result = result * 10 + (c - '0');
                c = read();
            }
            return negative ? -result : result;
        }
    }
}
