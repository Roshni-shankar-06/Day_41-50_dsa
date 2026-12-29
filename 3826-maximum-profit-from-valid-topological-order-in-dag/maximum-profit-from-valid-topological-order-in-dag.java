import java.util.Arrays;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] need = new int[n];
        for (int[] e : edges) {
            need[e[1]] |= (1 << e[0]);
        }

        int totalMasks = 1 << n;
        int[] dp = new int[totalMasks];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < totalMasks; mask++) {
            if (dp[mask] == -1) continue;
            int pos = Integer.bitCount(mask) + 1;
            for (int v = 0; v < n; v++) {
                if ((mask & (1 << v)) != 0) continue;
                if ((mask & need[v]) != need[v]) continue;
                int newMask = mask | (1 << v);
                dp[newMask] = Math.max(dp[newMask], dp[mask] + score[v] * pos);
            }
        }

        return dp[totalMasks - 1];
    }
}
