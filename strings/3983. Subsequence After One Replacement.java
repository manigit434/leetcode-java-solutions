class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        // pref[i]: smallest index in t such that s[0..i-1] is a subsequence of t[0..pref[i]]
        int[] pref = new int[n + 1];
        pref[0] = -1;
        int tIdx = 0;
        for (int i = 0; i < n; i++) {
            while (tIdx < m && t.charAt(tIdx) != s.charAt(i)) {
                tIdx++;
            }
            if (tIdx < m) {
                pref[i + 1] = tIdx;
                tIdx++;
            } else {
                // Mark remaining prefixes as impossible
                for (int k = i + 1; k <= n; k++) {
                    pref[k] = m;
                }
                break;
            }
        }

        // If the entire string s already matches as a subsequence, 0 replacements suffice
        if (pref[n] < m) {
            return true;
        }

        // suff[i]: largest index in t such that s[i..n-1] is a subsequence of t[suff[i]..m-1]
        int[] suff = new int[n + 1];
        suff[n] = m;
        int rIdx = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (rIdx >= 0 && t.charAt(rIdx) != s.charAt(i)) {
                rIdx--;
            }
            if (rIdx >= 0) {
                suff[i] = rIdx;
                rIdx--;
            } else {
                for (int k = i; k >= 0; k--) {
                    suff[k] = -1;
                }
                break;
            }
        }

        // Try replacing s[i] with a character from t
        for (int i = 0; i < n; i++) {
            int prevEnd = pref[i];
            if (prevEnd == m) {
                break; // s[0..i-1] itself cannot be matched
            }
            // We need at least one index (prevEnd + 1) to place the replaced s[i],
            // and the remaining suffix s[i+1..n-1] must start at index >= prevEnd + 2.
            int nextStart = suff[i + 1];
            if (nextStart >= prevEnd + 2) {
                return true;
            }
        }

        return false;
    }
}
