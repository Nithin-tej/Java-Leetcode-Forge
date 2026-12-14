class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length, n = grid[0].length, ans = 0;
        int[][] dp = new int[m][n], inv = new int[m][n];

        for (int r = m - 1; r >= 0; r--) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    dp[r][c] = (r + 1 < m && c > 0 && c + 1 < n && grid[r + 1][c] == 1)
                        ? 1 + Math.min(dp[r + 1][c - 1], dp[r + 1][c + 1]) : 1;
                    ans += dp[r][c] - 1;
                }
            }
        }

        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    inv[r][c] = (r > 0 && c > 0 && c + 1 < n && grid[r - 1][c] == 1)
                        ? 1 + Math.min(inv[r - 1][c - 1], inv[r - 1][c + 1]) : 1;
                    ans += inv[r][c] - 1;
                }
            }
        }

        return ans;
    }
}