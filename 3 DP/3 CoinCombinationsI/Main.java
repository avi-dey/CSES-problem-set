import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;

public class Main {

    private static final int MOD = 1_000_000_007;
    @SuppressWarnings("unused")
    private static final int UNCOMPUTED = -1;
    @SuppressWarnings("unused")
    private static final int INF = Integer.MAX_VALUE/2; // /2 because in cases of addition it won't give us IntegerLimitOverflow error

    public static void main(String[] args) throws IOException {
        FastReader in = new FastReader(System.in);
        PrintWriter out = new PrintWriter(System.out);
        solution(in, out);
        out.flush();
    }

    private static void solution(FastReader in, PrintWriter out) throws IOException {
        // reading inputs
        int n = in.nextInt();
        int target = in.nextInt();
        int[] coins = new int[n];
        for(int i = 0; i < n; i++) {
            coins[i] = in.nextInt();
        }

        // solution starts here
        int[] dp = new int[target+1];
        dp[0] = 1;
        for(int sum = 1; sum <= target; sum++) {
            for(int coin : coins) {
                if(coin <= sum) {
                    dp[sum] = (dp[sum] + dp[sum - coin]) % MOD;
                }
            }
        }
        out.println(dp[target]);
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
