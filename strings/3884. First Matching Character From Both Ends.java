// LeetCode 3884: First Matching Character From Both Ends
// Time Complexity: O(n)
// Space Complexity: O(1)

class Solution {
    public int firstMatchingIndex(String s) {
        int n = s.length();

        // We only need to check up to the middle of the string,
        // because indices past n / 2 mirror indices we have already checked.
        for (int i = 0; i <= n / 2; i++) {
            if (s.charAt(i) == s.charAt(n - i - 1)) {
                return i;
            }
        }

        return -1;
    }
}
