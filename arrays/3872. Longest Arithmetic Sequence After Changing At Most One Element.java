class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }

        // left[i]: length of longest arithmetic subarray ending at i without changes
        int[] left = new int[n];
        left[0] = 1;
        left[1] = 2;
        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 2;
            }
        }

        // right[i]: length of longest arithmetic subarray starting at i without changes
        int[] right = new int[n];
        right[n - 1] = 1;
        right[n - 2] = 2;
        for (int i = n - 3; i >= 0; i--) {
            if (nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 2;
            }
        }

        int ans = 2;
        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, left[i]);
            ans = Math.max(ans, right[i]);

            // Extend left subarray by changing nums[i]
            if (i > 0) {
                ans = Math.max(ans, left[i - 1] + 1);
            }

            // Extend right subarray by changing nums[i]
            if (i + 1 < n) {
                ans = Math.max(ans, right[i + 1] + 1);
            }

            // Bridge i - 1 and i + 1 by changing nums[i]
            if (i > 0 && i + 1 < n) {
                long diffSum = (long) nums[i + 1] - (long) nums[i - 1];
                if (diffSum % 2 == 0) {
                    long d = diffSum / 2;

                    long leftLen = 1;
                    if (i >= 2 && (long) nums[i - 1] - (long) nums[i - 2] == d) {
                        leftLen = left[i - 1];
                    }

                    long rightLen = 1;
                    if (i + 2 < n && (long) nums[i + 2] - (long) nums[i + 1] == d) {
                        rightLen = right[i + 1];
                    }

                    ans = Math.max(ans, (int) (leftLen + 1 + rightLen));
                }
            }
        }

        return ans;
    }
}
