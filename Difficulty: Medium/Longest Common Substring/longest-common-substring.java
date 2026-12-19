class Solution {
    int[][] dp;
    int maxLen;

    public int check(int i, int j, String s1, String s2) {
        if (i >= s1.length() || j >= s2.length()) return 0;
        if (dp[i][j] != 0) return dp[i][j] - 1;

        check(i + 1, j, s1, s2);
        check(i, j + 1, s1, s2);

        int matchLen = 0;
        if (s1.charAt(i) == s2.charAt(j)) {
            matchLen = 1 + check(i + 1, j + 1, s1, s2);
            if (matchLen > maxLen) {
                maxLen = matchLen;
            }
        }

        dp[i][j] = matchLen + 1;
        return matchLen;
    }

    public int longCommSubstr(String s1, String s2) {
        dp = new int[s1.length()][s2.length()];
        maxLen = 0;

        check(0, 0, s1, s2);
        return maxLen;
    }
}
