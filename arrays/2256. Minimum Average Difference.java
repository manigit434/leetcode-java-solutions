// LeetCode 2256: Minimum Average Difference
// Time Complexity: O(n)
// Space Complexity: O(1)

class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long totalSum = 0;

        // Use long for sums to prevent integer overflow (10^5 * 10^5 = 10^10)
        for (int num : nums) {
            totalSum += num;
        }

        long leftSum = 0;
        long minDiff = Long.MAX_VALUE;
        int bestIndex = 0;

        for (int i = 0; i < n; i++) {
            leftSum += nums[i];
            long rightSum = totalSum - leftSum;

            long leftAvg = leftSum / (i + 1);
            // Avoid division by zero at the last index (where 0 elements remain on the right)
            long rightAvg = (i == n - 1) ? 0 : rightSum / (n - i - 1);

            long diff = Math.abs(leftAvg - rightAvg);

            // Strictly '<' ensures we keep the smallest index in case of a tie
            if (diff < minDiff) {
                minDiff = diff;
                bestIndex = i;
            }
        }

        return bestIndex;
    }
}
