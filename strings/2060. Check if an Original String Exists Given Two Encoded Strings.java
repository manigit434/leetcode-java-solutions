class Solution {
    private Boolean[][][] memo;

    public boolean possiblyEquals(String s1, String s2) {
        int m = s1.length();
        int n = s2.length();
        // diff can range roughly within [-1000, 1000]; offset by 1000 for indexing
        memo = new Boolean[m + 1][n + 1][2001];
        return dfs(s1, s2, 0, 0, 0);
    }

    private boolean dfs(String s1, String s2, int i, int j, int diff) {
        int m = s1.length();
        int n = s2.length();

        if (i == m && j == n) {
            return diff == 0;
        }

        int offset = diff + 1000;
        if (offset < 0 || offset >= memo[0][0].length) {
            return false;
        }
        if (memo[i][j][offset] != null) {
            return memo[i][j][offset];
        }

        boolean ans = false;

        // 1. Expand numeric token in s1
        if (i < m && Character.isDigit(s1.charAt(i))) {
            int val = 0;
            for (int k = i; k < m && k < i + 3 && Character.isDigit(s1.charAt(k)); k++) {
                val = val * 10 + (s1.charAt(k) - '0');
                if (dfs(s1, s2, k + 1, j, diff + val)) {
                    ans = true;
                    break;
                }
            }
        }
        // 2. Expand numeric token in s2
        else if (j < n && Character.isDigit(s2.charAt(j))) {
            int val = 0;
            for (int k = j; k < n && k < j + 3 && Character.isDigit(s2.charAt(k)); k++) {
                val = val * 10 + (s2.charAt(k) - '0');
                if (dfs(s1, s2, i, k + 1, diff - val)) {
                    ans = true;
                    break;
                }
            }
        }
        // 3. Aligned letters must match
        else if (diff == 0) {
            if (i < m && j < n && s1.charAt(i) == s2.charAt(j)) {
                ans = dfs(s1, s2, i + 1, j + 1, 0);
            }
        }
        // 4. s1 has extra wildcard length; match against s2's letter
        else if (diff > 0) {
            if (j < n) {
                ans = dfs(s1, s2, i, j + 1, diff - 1);
            }
        }
        // 5. s2 has extra wildcard length; match against s1's letter
        else {
            if (i < m) {
                ans = dfs(s1, s2, i + 1, j, diff + 1);
            }
        }

        memo[i][j][offset] = ans;
        return ans;
    }
}
