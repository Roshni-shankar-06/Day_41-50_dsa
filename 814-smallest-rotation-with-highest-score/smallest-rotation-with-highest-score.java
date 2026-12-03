class Solution {
    public int bestRotation(int[] nums) {
        int n = nums.length;
        int[] diff = new int[n];

        // Each element nums[i] earns 1 point for rotations k in [left, right) (mod n)
        for (int i = 0; i < n; i++) {
            int left = (i + 1) % n;
            int right = (n + i + 1 - nums[i]) % n;
            diff[left]++;
            diff[right]--;
        }

        int maxScore = -1;
        int currentScore = 0;
        int bestK = 0;

        // Prefix sum over diff gives the relative score for each rotation k
        for (int k = 0; k < n; k++) {
            currentScore += diff[k];
            if (currentScore > maxScore) {
                maxScore = currentScore;
                bestK = k;
            }
        }

        return bestK;
    }
}
