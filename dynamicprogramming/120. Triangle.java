import java.util.List;

class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {
        int n = triangle.size();
        int[] dp = new int[n];

        // Initialize dp with the bottom row of the triangle
        List<Integer> lastRow = triangle.get(n - 1);
        for (int i = 0; i < n; i++) {
            dp[i] = lastRow.get(i);
        }

        // Move bottom-up from the second-to-last row to the top
        for (int row = n - 2; row >= 0; row--) {
            List<Integer> currentRow = triangle.get(row);
            for (int col = 0; col <= row; col++) {
                dp[col] = currentRow.get(col) + Math.min(dp[col], dp[col + 1]);
            }
        }

        return dp[0];
    }
}
