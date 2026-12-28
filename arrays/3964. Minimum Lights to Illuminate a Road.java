class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] maxReach = new int[n];
        for (int i = 0; i < n; i++) {
            maxReach[i] = i;
        }
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);
                if (maxReach[left] < right) {
                    maxReach[left] = right;
                }
            }
        }
        int curMax = 0;
        int nextMax = 0;
        int covered = 0;
        int added = 0;
        while (covered < n) {
            while (curMax <= covered && curMax < n) {
                if (maxReach[curMax] > nextMax) {
                    nextMax = maxReach[curMax];
                }
                curMax++;
            }
            if (nextMax >= covered) {
                covered = nextMax + 1;
            } else {
                int pos = Math.min(n - 1, covered + 1);
                added++;
                covered = Math.min(n - 1, pos + 1) + 1;
                while (curMax < covered && curMax < n) {
                    if (maxReach[curMax] > nextMax) {
                        nextMax = maxReach[curMax];
                    }
                    curMax++;
                }
                if (nextMax >= covered) {
                    covered = nextMax + 1;
                }
            }
        }
        return added;
    }
}
