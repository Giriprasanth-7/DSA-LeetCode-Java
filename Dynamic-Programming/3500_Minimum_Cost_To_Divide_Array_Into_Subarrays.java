class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] sumNums = new long[n + 1];
        long[] sumCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            sumNums[i + 1] = sumNums[i] + nums[i];
            sumCost[i + 1] = sumCost[i] + cost[i];
        }

        long[] dp = new long[n + 1];
        dp[0] = 0;

        for (int i = 1; i <= n; i++) {
            dp[i] = Long.MAX_VALUE;

            for (int j = 0; j < i; j++) {
                long current = dp[j]
                    + sumNums[i] * (sumCost[i] - sumCost[j])
                    + (long) k * (sumCost[n] - sumCost[j]);

                dp[i] = Math.min(dp[i], current);
            }
        }

        return dp[n];
    }
}
