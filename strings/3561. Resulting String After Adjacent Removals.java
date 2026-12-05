// LeetCode 3561: Resulting String After Adjacent Removals
// Time Complexity: O(n)
// Space Complexity: O(n)

class Solution {
    public String resultingString(String s) {
        // Use StringBuilder as a stack to efficiently track remaining characters
        StringBuilder stack = new StringBuilder();

        for (char current : s.toCharArray()) {
            int len = stack.length();

            // Check if the current character forms a consecutive pair with the last kept character
            if (len > 0 && areConsecutive(stack.charAt(len - 1), current)) {
                stack.deleteCharAt(len - 1); // Remove the pair
            } else {
                stack.append(current);
            }
        }

        return stack.toString();
    }

    // Helper method to check if two characters are adjacent in a circular alphabet
    private boolean areConsecutive(char a, char b) {
        int diff = Math.abs(a - b);
        return diff == 1 || diff == 25; // 25 handles the wrap-around between 'a' and 'z'
    }
}
