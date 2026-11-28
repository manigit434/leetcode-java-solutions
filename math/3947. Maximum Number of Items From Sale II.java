import java.util.Arrays;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int[] freq = new int[n + 1];
        long minPrice = Long.MAX_VALUE;

        for (int[] item : items) {
            freq[item[0]]++;
            minPrice = Math.min(minPrice, item[1]);
        }

        // multiples[f] = total number of items whose factor is divisible by f
        int[] multiples = new int[n + 1];
        for (int f = 1; f <= n; f++) {
            if (freq[f] == 0) {
                continue;
            }
            for (int m = f; m <= n; m += f) {
                multiples[f] += freq[m];
            }
        }

        // Sort items by price ascending to greedily pick the cheapest 2-item bundles
        Arrays.sort(items, (a, b) -> Integer.compare(a[1], b[1]));

        long remBudget = budget;
        long totalItems = 0;

        for (int[] item : items) {
            long price = item[1];
            // Buying two copies of minPrice gives 2 items for 2 * minPrice, so never pay more than that for a 2-item bundle
            if (price > 2 * minPrice || remBudget < price) {
                break;
            }

            long freeCap = multiples[item[0]] - 1; // Exclude item i itself
            if (freeCap <= 0) {
                continue;
            }

            long take = Math.min(freeCap, remBudget / price);
            totalItems += take * 2;
            remBudget -= take * price;
        }

        // Spend any leftover budget on single copies of the cheapest item
        totalItems += remBudget / minPrice;

        return (int) totalItems;
    }
}
