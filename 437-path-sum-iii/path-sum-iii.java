import java.util.HashMap;
import java.util.Map;

class Solution {
    private int count = 0;

    public int pathSum(TreeNode root, int targetSum) {
        // Stores <PrefixSum, Frequency>
        Map<Long, Integer> prefixSumMap = new HashMap<>();
        
        // Base case: a prefix sum of 0 occurs once before starting
        prefixSumMap.put(0L, 1);
        
        dfs(root, 0L, targetSum, prefixSumMap);
        return count;
    }

    private void dfs(TreeNode node, long currentSum, int targetSum, Map<Long, Integer> prefixSumMap) {
        if (node == null) {
            return;
        }

        // Update the running prefix sum
        currentSum += node.val;

        // Check if there is a subpath ending at the current node that sums to targetSum
        count += prefixSumMap.getOrDefault(currentSum - targetSum, 0);

        // Add the current prefix sum to the map for child nodes to use
        prefixSumMap.put(currentSum, prefixSumMap.getOrDefault(currentSum, 0) + 1);

        // Traverse left and right subtrees
        dfs(node.left, currentSum, targetSum, prefixSumMap);
        dfs(node.right, currentSum, targetSum, prefixSumMap);

        // Backtrack: remove the current sum before returning to parent
        // so parallel branches don't use this node's prefix sum
        prefixSumMap.put(currentSum, prefixSumMap.get(currentSum) - 1);
    }
}
