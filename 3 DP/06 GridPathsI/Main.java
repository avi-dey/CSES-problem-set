import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.util.Arrays;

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

    private static int solve(int i, int j, int m, int n, char[][] grid, int[][] dp) {
        //boundary check and trap check should come before destination check
        // the bottom right cell can be trap -- so before return 1 you should first check if its a trap
        // and boundary check should be at top common sense because other you can get AIOoB exception
        if(i >= m || j >= n) {
            return 0;
        }
        if(grid[i][j] == '*') {
            return 0;
        }
        if(i == m-1 && j == n-1) {
            return 1;
        }
        
        if(dp[i][j] != UNCOMPUTED){
            return dp[i][j];
        }

        int right = solve(i, j+1, m, n, grid, dp);
        int down = solve(i+1, j, m, n, grid, dp);

        return dp[i][j] = (right + down) % MOD;
    }

    private static void solution(FastReader in, PrintWriter out) throws IOException {
        // reading inputs
        int n = in.nextInt();
        char[][] grid = new char[n][n];
        for(int i = 0; i < n; i++) {
            grid[i] = in.next().toCharArray();
        }

        // solution starts here
        int[][] dp = new int[n][n];
        for(int[] a : dp) {
            Arrays.fill(a, UNCOMPUTED);
        }
        out.println(solve(0, 0, n, n, grid, dp));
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
        char nextChar() throws IOException {
            byte c = read();
            while (c <= ' ') {
                c = read();
            }
            return (char) c;
        }

        String next() throws IOException {
            StringBuilder sb = new StringBuilder();
            byte c = read();
            while (c <= ' ') {
                c = read();
            }
            while (c > ' ') {
                sb.append((char) c);
                c = read();
            }
            return sb.toString();
        }
    }
}
