import java.util.Arrays;

class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        long bound = 100_000L;

        // Candidate pairs of distinct elements:
        // 1. Two largest elements: nums[n - 1] * nums[n - 2]
        // 2. Two smallest elements: nums[0] * nums[1]
        // 3. Smallest and largest elements: nums[0] * nums[n - 1]
        long p1 = (long) nums[n - 1] * nums[n - 2];
        long p2 = (long) nums[0] * nums[1];
        long p3 = (long) nums[0] * nums[n - 1];

        long maxAbsPairProduct = Math.max(Math.abs(p1), Math.max(Math.abs(p2), Math.abs(p3)));

        return bound * maxAbsPairProduct;
    }
}
