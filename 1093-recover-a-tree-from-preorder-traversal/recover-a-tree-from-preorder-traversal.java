import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public TreeNode recoverFromPreorder(String traversal) {
        Deque<TreeNode> stack = new ArrayDeque<>();
        int i = 0;
        int n = traversal.length();

        while (i < n) {
            // 1. Count dashes to determine the current node's depth
            int depth = 0;
            while (i < n && traversal.charAt(i) == '-') {
                depth++;
                i++;
            }

            // 2. Parse the multi-digit integer value
            int val = 0;
            while (i < n && Character.isDigit(traversal.charAt(i))) {
                val = val * 10 + (traversal.charAt(i) - '0');
                i++;
            }

            TreeNode node = new TreeNode(val);

            // 3. Pop ancestors until the stack top is at (depth - 1)
            while (stack.size() > depth) {
                stack.pop();
            }

            // 4. Attach as left child first, or right child if left is occupied
            if (!stack.isEmpty()) {
                TreeNode parent = stack.peek();
                if (parent.left == null) {
                    parent.left = node;
                } else {
                    parent.right = node;
                }
            }

            stack.push(node);
        }

        // The bottom of the stack is the root (depth 0)
        while (stack.size() > 1) {
            stack.pop();
        }

        return stack.peek();
    }
}
