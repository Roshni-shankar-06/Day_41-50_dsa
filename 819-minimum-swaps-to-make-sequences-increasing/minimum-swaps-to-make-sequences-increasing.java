class Solution {
    public int minSwap(int[] nums1, int[] nums2) {
        int n = nums1.length;
        
        // keep: min swaps up to i-1 without swapping at i-1
        // swap: min swaps up to i-1 with swapping at i-1
        int keep = 0;
        int swap = 1;

        for (int i = 1; i < n; i++) {
            int nextKeep = Integer.MAX_VALUE;
            int nextSwap = Integer.MAX_VALUE;

            // 1. Both arrays are already strictly increasing from i-1 to i
            if (nums1[i - 1] < nums1[i] && nums2[i - 1] < nums2[i]) {
                nextKeep = Math.min(nextKeep, keep);       // Keep both i-1 and i
                nextSwap = Math.min(nextSwap, swap + 1);   // Swap both i-1 and i
            }

            // 2. Strictly increasing if one of (i-1, i) is swapped and the other isn't
            if (nums1[i - 1] < nums2[i] && nums2[i - 1] < nums1[i]) {
                nextKeep = Math.min(nextKeep, swap);       // Swapped i-1, keep i
                nextSwap = Math.min(nextSwap, keep + 1);   // Kept i-1, swap i
            }

            keep = nextKeep;
            swap = nextSwap;
        }

        return Math.min(keep, swap);
    }
}
