import java.util.Arrays;
import java.util.Stack;

class Solution {
    public int oddEvenJumps(int[] arr) {
        int n = arr.length;
        Integer[] indices = new Integer[n];
        for (int i = 0; i < n; i++) {
            indices[i] = i;
        }

        // 1. Precompute nextHigher (odd jumps)
        Arrays.sort(indices, (a, b) -> arr[a] != arr[b] ? Integer.compare(arr[a], arr[b]) : Integer.compare(a, b));
        int[] nextHigher = makeNextJump(indices);

        // 2. Precompute nextLower (even jumps)
        Arrays.sort(indices, (a, b) -> arr[a] != arr[b] ? Integer.compare(arr[b], arr[a]) : Integer.compare(a, b));
        int[] nextLower = makeNextJump(indices);

        // 3. Backward DP
        boolean[] higher = new boolean[n];
        boolean[] lower = new boolean[n];
        higher[n - 1] = true;
        lower[n - 1] = true;

        int goodStarts = 1; // Index n - 1 is always good
        for (int i = n - 2; i >= 0; i--) {
            if (nextHigher[i] != -1) {
                higher[i] = lower[nextHigher[i]];
            }
            if (nextLower[i] != -1) {
                lower[i] = higher[nextLower[i]];
            }
            if (higher[i]) {
                goodStarts++;
            }
        }

        return goodStarts;
    }

    private int[] makeNextJump(Integer[] sortedIndices) {
        int n = sortedIndices.length;
        int[] next = new int[n];
        Arrays.fill(next, -1);
        Stack<Integer> stack = new Stack<>();

        for (int idx : sortedIndices) {
            while (!stack.isEmpty() && idx > stack.peek()) {
                next[stack.pop()] = idx;
            }
            stack.push(idx);
        }
        return next;
    }
}
