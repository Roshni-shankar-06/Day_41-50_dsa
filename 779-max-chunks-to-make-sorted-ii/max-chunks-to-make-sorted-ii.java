class Solution {
    public int maxChunksToSorted(int[] arr) {
        int n = arr.length;
        int[] rightMin = new int[n];
        
        // 1. Precompute the minimum value from index i to the end
        rightMin[n - 1] = arr[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            rightMin[i] = Math.min(arr[i], rightMin[i + 1]);
        }
        
        int chunks = 1; // At least 1 chunk is always possible (the whole array)
        int leftMax = arr[0];
        
        // 2. Check every possible split point between i and i + 1
        for (int i = 0; i < n - 1; i++) {
            leftMax = Math.max(leftMax, arr[i]);
            
            // If max on left <= min on right, we can safely cut here
            if (leftMax <= rightMin[i + 1]) {
                chunks++;
            }
        }
        
        return chunks;
    }
}
