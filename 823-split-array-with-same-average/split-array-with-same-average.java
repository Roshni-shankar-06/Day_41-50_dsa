import java.util.*;

class Solution {
    public boolean splitArraySameAverage(int[] nums) {
        int n = nums.length;
        if (n == 1) return false;

        int totalSum = 0;
        for (int num : nums) {
            totalSum += num;
        }

        // Transform nums[i] -> nums[i] * n - totalSum so average(A) == average(B)
        // becomes finding a non-empty proper subset with sum == 0
        for (int i = 0; i < n; i++) {
            nums[i] = nums[i] * n - totalSum;
        }

        int m = n / 2;
        int rightLen = n - m;

        // 1. Compute all non-empty subset sums for the left half
        Set<Integer> leftSums = new HashSet<>();
        for (int mask = 1; mask < (1 << m); mask++) {
            int sum = 0;
            for (int i = 0; i < m; i++) {
                if ((mask & (1 << i)) != 0) {
                    sum += nums[i];
                }
            }
            if (sum == 0) return true;
            leftSums.add(sum);
        }

        // 2. Compute non-empty subset sums for the right half and match against leftSums
        int rightTotal = 0;
        for (int mask = 1; mask < (1 << rightLen); mask++) {
            int sum = 0;
            for (int i = 0; i < rightLen; i++) {
                if ((mask & (1 << i)) != 0) {
                    sum += nums[m + i];
                }
            }
            if (sum == 0) return true;

            // Avoid combining the full left half and full right half (all n elements)
            if (mask < (1 << rightLen) - 1 && leftSums.contains(-sum)) {
                return true;
            }
            if (mask == (1 << rightLen) - 1) {
                rightTotal = sum;
            }
        }

        // 3. Check if full right half + a proper non-empty left subset sums to 0
        for (int mask = 1; mask < (1 << m) - 1; mask++) {
            int sum = 0;
            for (int i = 0; i < m; i++) {
                if ((mask & (1 << i)) != 0) {
                    sum += nums[i];
                }
            }
            if (sum + rightTotal == 0) return true;
        }

        return false;
    }
}
