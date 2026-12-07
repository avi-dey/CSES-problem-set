// private final int INF = Integer.MAX_VALUE/4;
// private final int UNCOMPUTED = -1;

// LC 322 Coin Change problem
// the problem is same as leetcode, w/ caveat that n <= 10^6 which can make the call stack overflow(StackOverflow) so in CSES you are forced to submit tabulation solution

import java.util.Arrays;

class Solution {
    private final int INF = Integer.MAX_VALUE/4;
    private final int UNCOMPUTED = -1;

    private int solve(int[] coins, int target, int[] dp) {
        if (target == 0) {
            return 0;
        }
        if (target < 0) {
            return INF;
        }
        if (dp[target] != UNCOMPUTED)
            return dp[target];

        int minCount = INF; // the +1s can overflow it
        for (int coin : coins) {
            minCount = Math.min(minCount, 1 + solve(coins, target - coin, dp));
        }
        return dp[target] = minCount;
    }
    public int coinChange(int[] coins, int target) {
        // dp index refers to different target sizes from 0 to target
        int[] dp = new int[target + 1];
        Arrays.fill(dp, UNCOMPUTED);
        int res = solve(coins, target, dp);
        return res == INF ? - 1 : res;
    }
}