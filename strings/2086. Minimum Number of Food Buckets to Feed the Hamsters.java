// LeetCode 2086: Minimum Number of Food Buckets to Feed the Hamsters
// Time Complexity: O(n)
// Space Complexity: O(1)

class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int buckets = 0;

        for (int i = 0; i < n; i++) {
            // Skip empty spots; we only make decisions when we see a hamster
            if (hamsters.charAt(i) == '.') {
                continue;
            }

            // 1. Best case (Greedy): Place a bucket to the right (i + 1).
            // This feeds the current hamster AND potentially feeds a hamster at i + 2.
            if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                buckets++;
                i += 2; // Jump past i + 1 (the bucket) and i + 2 (already fed if it's a hamster)
            } 
            // 2. Fallback: Right side is blocked, so we must place a bucket to the left (i - 1).
            else if (i - 1 >= 0 && hamsters.charAt(i - 1) == '.') {
                buckets++;
            } 
            // 3. Impossible: Both left and right are blocked or out of bounds.
            else {
                return -1;
            }
        }

        return buckets;
    }
}
