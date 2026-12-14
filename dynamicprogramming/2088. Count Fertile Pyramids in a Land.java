class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        return countNormalPyramids(grid, m, n) + countInversePyramids(grid, m, n);
    }

    // dp[r][c] = max height of a normal pyramid with apex at (r, c)
    private int countNormalPyramids(int[][] grid, int m, int n) {
        int[][] dp = new int[m][n];
        int total = 0;

        for (int r = m - 1; r >= 0; r--) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    if (r + 1 < m && c - 1 >= 0 && c + 1 < n) {
                        dp[r][c] = 1 + Math.min(
                            dp[r + 1][c - 1],
                            Math.min(dp[r + 1][c], dp[r + 1][c + 1])
                        );
                    } else {
                        dp[r][c] = 1;
                    }
                    if (dp[r][c] > 1) {
                        total += dp[r][c] - 1;
                    }
                }
            }
        }
        return total;
    }

    // dp[r][c] = max height of an inverse pyramid with apex at (r, c)
    private int countInversePyramids(int[][] grid, int m, int n) {
        int[][] dp = new int[m][n];
        int total = 0;

        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    if (r - 1 >= 0 && c - 1 >= 0 && c + 1 < n) {
                        dp[r][c] = 1 + Math.min(
                            dp[r - 1][c - 1],
                            Math.min(dp[r - 1][c], dp[r - 1][c + 1])
                        );
                    } else {
                        dp[r][c] = 1;
                    }
                    if (dp[r][c] > 1) {
                        total += dp[r][c] - 1;
                    }
                }
            }
        }
        return total;
    }
}
