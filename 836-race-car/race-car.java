import java.util.Arrays;

class Solution {
    public int racecar(int target) {
        int[] dp = new int[target + 1];
        Arrays.fill(dp, Integer.MAX_VALUE);

        for (int t = 1; t <= target; t++) {
            // Find smallest k such that 2^k - 1 >= t
            int k = 1;
            int pos = 1;
            while (pos < t) {
                k++;
                pos = (1 << k) - 1;
            }

            // Case 1: Exact hit with k consecutive 'A' instructions
            if (pos == t) {
                dp[t] = k;
                continue;
            }

            // Case 2: Overshoot target to 2^k - 1, reverse ('R'), and solve remaining (pos - t)
            dp[t] = k + 1 + dp[pos - t];

            // Case 3: Stop just before target at 2^(k-1) - 1, reverse ('R'),
            // back up for j steps (0 <= j < k - 1), reverse ('R'), and solve remaining distance
            int prevPos = (1 << (k - 1)) - 1;
            for (int j = 0; j < k - 1; j++) {
                int backDist = (1 << j) - 1;
                int remaining = t - (prevPos - backDist);
                dp[t] = Math.min(dp[t], (k - 1) + 1 + j + 1 + dp[remaining]);
            }
        }

        return dp[target];
    }
}
