class Solution {
    public int numDistinct(String s, String t) {
    int m = s.length();
    int n = t.length();

    int[][] dp = new int[m + 1][n + 1];

    // Target string is completely matched
    for (int i = 0; i <= m; i++) {
        dp[i][n] = 1;
    }

    for (int i = m - 1; i >= 0; i--) {
        for (int j = n - 1; j >= 0; j--) {

            int skip = dp[i + 1][j];
            int include = 0;

            if (s.charAt(i) == t.charAt(j)) {
                include = dp[i + 1][j + 1];
            }

            dp[i][j] = skip + include;
        }
    }

    return dp[0][0];
}
}
