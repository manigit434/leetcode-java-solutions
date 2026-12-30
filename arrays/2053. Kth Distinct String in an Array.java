import java.util.HashMap;
import java.util.Map;

class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> count = new HashMap<>();

        // First pass: count occurrences of each string
        for (String s : arr) {
            count.put(s, count.getOrDefault(s, 0) + 1);
        }

        // Second pass: find the kth string with count == 1 in original order
        for (String s : arr) {
            if (count.get(s) == 1) {
                k--;
                if (k == 0) {
                    return s;
                }
            }
        }

        return "";
    }
}
