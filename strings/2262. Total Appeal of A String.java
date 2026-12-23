class Solution {
    public long appealSum(String s) {
        int[] lastSeen = new int[26];
        for (int i = 0; i < 26; i++) {
            lastSeen[i] = -1;
        }

        long totalAppeal = 0;
        long currentSum = 0;

        for (int i = 0; i < s.length(); i++) {
            int ch = s.charAt(i) - 'a';
            // Number of substrings ending at i where s[i] is the first (rightmost) occurrence
            currentSum += (i - lastSeen[ch]);
            totalAppeal += currentSum;
            lastSeen[ch] = i;
        }

        return totalAppeal;
    }
}
