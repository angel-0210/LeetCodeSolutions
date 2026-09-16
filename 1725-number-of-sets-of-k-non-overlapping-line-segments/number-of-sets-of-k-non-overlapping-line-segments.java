class Solution {
    static final int MOD = 1000000007;

    public int numberOfSets(int n, int k) {
        int total = n + k - 1;
        int choose = 2 * k;

        long[][] dp = new long[total + 1][choose + 1];

        for (int i = 0; i <= total; i++) {
            dp[i][0] = 1;

            for (int j = 1; j <= Math.min(i, choose); j++) {
                dp[i][j] = (dp[i - 1][j - 1] + dp[i - 1][j]) % MOD;
            }
        }

        return (int) dp[total][choose];
    }
}