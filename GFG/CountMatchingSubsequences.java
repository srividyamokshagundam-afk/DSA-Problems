class Solution {
    static final int MOD = 1000000007;

    public int countWays(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();

        long[][] dp = new long[m + 1][n + 1];

        for (int j = 0; j <= n; j++) {
            dp[0][j] = 1;
        }

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (s2.charAt(i - 1) == s1.charAt(j - 1)) {
                    dp[i][j] = (dp[i][j - 1] + dp[i - 1][j - 1]) % MOD;
                } else {
                    dp[i][j] = dp[i][j - 1];
                }
            }
        }

        return (int) dp[m][n];
    }
}
