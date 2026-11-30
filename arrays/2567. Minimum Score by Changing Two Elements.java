import java.util.Arrays;

class Solution {
    public int minimizeSum(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);

        // Case 1: Change the two smallest elements to match nums[2]
        int option1 = nums[n - 1] - nums[2];

        // Case 2: Change the two largest elements to match nums[n - 3]
        int option2 = nums[n - 3] - nums[0];

        // Case 3: Change the smallest and largest elements to match nums[1]
        int option3 = nums[n - 2] - nums[1];

        return Math.min(option1, Math.min(option2, option3));
    }
}
