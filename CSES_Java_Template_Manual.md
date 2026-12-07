# CSES Java Template: Usage Manual

## 1. Setup

**Installing the snippet**
1. Press `Ctrl+Shift+P` (`Cmd+Shift+P` on Mac) and run **Snippets: Configure Snippets**.
2. Choose **java**, which opens `java.json`.
3. Paste your `"CSES DP Template"` entry inside the outer `{ }` (add a comma after any existing entry) and save.

**Using it**
1. Create a new file, for example `Main.java`. Snippets only work when the language mode is Java.
2. Type `cses` and press `Tab`.
3. The cursor lands under `// reading inputs`, ready for your input code.

## 2. Template layout

| Part | Purpose |
|---|---|
| `MOD` | `1_000_000_007`, the modulus used in most CSES counting problems |
| `UNCOMPUTED` | `-1`, a marker for memoization arrays ("not yet calculated") |
| `INF` | `Integer.MAX_VALUE/2`, a large value that can be safely added to itself without overflow |
| `main` | Creates the reader and writer, calls `solution`, flushes the output |
| `solution` | The only place you normally write code |
| `FastReader` | Fast input class; do not modify unless extending it |

Inside `solution` you work in two sections: **reading inputs**, then **solution starts here**.

## 3. Input methods

| Method | Reads | Example |
|---|---|---|
| `in.nextInt()` | One integer (int range) | `int n = in.nextInt();` |
| `in.nextLong()` | One integer (long range) | `long x = in.nextLong();` |
| `in.nextChar()` | One non-whitespace character | `char c = in.nextChar();` |
| `in.next()` | One whitespace-separated word | `String s = in.next();` |

All of them skip leading spaces and newlines automatically, so you never handle line breaks yourself.

**Common input patterns**

```java
// n numbers on one line
int n = in.nextInt();
int[] a = new int[n];
for (int i = 0; i < n; i++) a[i] = in.nextInt();

// n and x on the same line
int n = in.nextInt(), x = in.nextInt();

// a string
String s = in.next();

// grid of n rows
char[][] grid = new char[n][];
for (int i = 0; i < n; i++) grid[i] = in.next().toCharArray();

// two strings (e.g. Edit Distance)
String a = in.next();
String b = in.next();
```

## 4. Output

Use the `PrintWriter` named `out`, never `System.out` (mixing them scrambles the order and is slower).

```java
out.println(answer);           // value plus newline
out.print(x + " ");            // no newline
out.println(a + " " + b);      // several values on one line
```

`out.flush()` is already called at the end of `main`. If you remove it, nothing gets printed.

## 5. Worked examples

### A. 1D counting DP (Dice Combinations)

```java
// reading inputs
int n = in.nextInt();

// solution starts here
long[] dp = new long[n + 1];
dp[0] = 1;
for (int s = 1; s <= n; s++) {
    for (int f = 1; f <= 6 && f <= s; f++) {
        dp[s] = (dp[s] + dp[s - f]) % MOD;
    }
}
out.println(dp[n]);
```

### B. Minimization with INF (Minimizing Coins)

```java
// reading inputs
int n = in.nextInt(), x = in.nextInt();
int[] c = new int[n];
for (int i = 0; i < n; i++) c[i] = in.nextInt();

// solution starts here
int[] dp = new int[x + 1];
java.util.Arrays.fill(dp, INF);
dp[0] = 0;
for (int s = 1; s <= x; s++) {
    for (int coin : c) {
        if (coin <= s) dp[s] = Math.min(dp[s], dp[s - coin] + 1);
    }
}
out.println(dp[x] >= INF ? -1 : dp[x]);
```

`dp[s - coin] + 1` can't overflow because `INF` is only half of `Integer.MAX_VALUE`.

### C. Grid DP (Grid Paths)

```java
// reading inputs
int n = in.nextInt();
char[][] g = new char[n][];
for (int i = 0; i < n; i++) g[i] = in.next().toCharArray();

// solution starts here
long[][] dp = new long[n][n];
if (g[0][0] == '.') dp[0][0] = 1;
for (int i = 0; i < n; i++) {
    for (int j = 0; j < n; j++) {
        if (g[i][j] == '*') { dp[i][j] = 0; continue; }
        if (i > 0) dp[i][j] = (dp[i][j] + dp[i - 1][j]) % MOD;
        if (j > 0) dp[i][j] = (dp[i][j] + dp[i][j - 1]) % MOD;
    }
}
out.println(dp[n - 1][n - 1]);
```

### D. Two strings (Edit Distance)

```java
// reading inputs
String a = in.next();
String b = in.next();

// solution starts here
int n = a.length(), m = b.length();
int[][] dp = new int[n + 1][m + 1];
for (int i = 0; i <= n; i++) dp[i][0] = i;
for (int j = 0; j <= m; j++) dp[0][j] = j;
for (int i = 1; i <= n; i++) {
    for (int j = 1; j <= m; j++) {
        int cost = a.charAt(i - 1) == b.charAt(j - 1) ? 0 : 1;
        dp[i][j] = Math.min(dp[i - 1][j - 1] + cost,
                   Math.min(dp[i - 1][j], dp[i][j - 1]) + 1);
    }
}
out.println(dp[n][m]);
```

### E. Top-down memoization using `UNCOMPUTED`

Declare the memo and function as `static` members of `Main`, outside `solution`:

```java
static long[] memo;

static long f(int n) {
    if (n == 0) return 1;
    if (n < 0) return 0;
    if (memo[n] != UNCOMPUTED) return memo[n];
    long res = 0;
    for (int d = 1; d <= 6; d++) res = (res + f(n - d)) % MOD;
    return memo[n] = res;
}
```

Then in `solution`:

```java
int n = in.nextInt();
memo = new long[n + 1];
java.util.Arrays.fill(memo, UNCOMPUTED);
out.println(f(n));
```

`UNCOMPUTED = -1` only works when valid answers are never negative. If `-1` can be a real answer, pick another marker.

## 6. Local testing

1. Create `input.txt` with the sample input.
2. In the terminal, run:
   ```
   javac Main.java && java Main < input.txt
   ```
3. Compare the output with the sample output on the problem page.

In VS Code the Run button won't feed `input.txt` automatically, so the terminal command is the easiest route.

## 7. Submitting to CSES

- Paste the entire file, with the class named `Main`, and choose **Java** as the language.
- Don't add a `package` line.
- Remove any debug prints. Extra output means a wrong answer.

## 8. Pitfalls and fixes

| Problem | Cause | Fix |
|---|---|---|
| Program hangs | Calling `nextInt`, `next` or `nextChar` after the input ended. At end of file the reader returns `-1`, and the whitespace-skipping loop never exits | Read exactly as many tokens as the problem gives |
| Wrong answer on large counts | `int` overflow in the DP | Use `long[]` for counting DPs and apply `% MOD` after every addition |
| Negative answer after `%` | Subtraction before the modulo | Use `((a - b) % MOD + MOD) % MOD` |
| Overflow with `INF` | Adding `INF` to `INF` in an `int` | `INF` is already halved, so keep to one or two additions; for `long` DPs define `long LINF = Long.MAX_VALUE / 2;` |
| `StackOverflowError` | Deep recursion in memoization (large `n`) | Convert to bottom-up, or run `solution` in a thread with a larger stack (below) |
| Time limit exceeded | Using `Scanner`, `System.out.println` in loops, or an O(n²) approach where O(n log n) is needed | Keep the provided I/O; check constraints against your complexity |
| Memory limit exceeded | Large 2D arrays | Use a rolling array (keep only the previous row) |

### Large-stack thread for deep recursion

Replace the body of `main` with:

```java
public static void main(String[] args) throws Exception {
    Thread t = new Thread(null, () -> {
        try {
            FastReader in = new FastReader(System.in);
            PrintWriter out = new PrintWriter(System.out);
            solution(in, out);
            out.flush();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }, "main", 1 << 28);
    t.start();
    t.join();
}
```

This uses a lambda, so it needs Java 8 or later.

## 9. Extending the reader

Add these inside `FastReader` when a problem needs them.

**Read a full line (may contain spaces):**

```java
String nextLine() throws IOException {
    StringBuilder sb = new StringBuilder();
    byte c = read();
    while (c != '\n' && c != -1) {
        if (c != '\r') sb.append((char) c);
        c = read();
    }
    return sb.toString();
}
```

Don't mix it carelessly with `nextInt()`: after `nextInt()` the newline is still unread, so the first `nextLine()` returns an empty string.

**Read a double:**

```java
double nextDouble() throws IOException {
    return Double.parseDouble(next());
}
```

When you add either to the VS Code snippet, remember each line must be a quoted string in the `body` array, and a literal `$` in code would need escaping as `\\$`.

## 10. Quick workflow checklist

1. Read the constraints and decide the DP state and transition.
2. Type `cses`, then `Tab`.
3. Fill in the `// reading inputs` section.
4. Pick the types: `long` for counts and sums, `int` with `INF` for minimizations.
5. Write the base cases, then the loops or recursion.
6. Print with `out.println`.
7. Test with the samples and with edge cases (`n = 1`, the maximum `n`).
8. Submit.
