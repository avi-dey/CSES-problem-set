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

    private static void solution(FastReader in, PrintWriter out) throws IOException {
        // reading inputs
        int n = in.nextInt();
        int[][] tasks = new int[n][2]; //duration, deadline
        for(int i = 0; i < n; i++) {
            tasks[i][0] = in.nextInt();
            tasks[i][1] = in.nextInt();
        }

        // solution starts here
        // sort based on duration
        Arrays.sort(tasks, (a,b) -> Integer.compare(a[0], b[0]));

        //maximum reward
        long totalDeadline = 0L;
        long totalFinishTime = 0L;
        long currentTime = 0L;

        for(int i = 0; i < n; i++) {
            totalDeadline += tasks[i][1]; //simple
            currentTime += tasks[i][0];
            totalFinishTime += currentTime; //sum of prefix sum of durations
        }

        out.println(totalDeadline - totalFinishTime);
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