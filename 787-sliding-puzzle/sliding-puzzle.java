import java.util.*;

class Solution {
    public int slidingPuzzle(int[][] board) {
        String target = "123450";
        StringBuilder startSb = new StringBuilder();
        for (int[] row : board) {
            for (int num : row) {
                startSb.append(num);
            }
        }
        String start = startSb.toString();
        
        if (start.equals(target)) return 0;

        // Valid swap indices for '0' at each index 0..5 in the flattened 2x3 board
        int[][] neighbors = {
            {1, 3},       // index 0
            {0, 2, 4},    // index 1
            {1, 5},       // index 2
            {0, 4},       // index 3
            {1, 3, 5},    // index 4
            {2, 4}        // index 5
        };

        Queue<String> queue = new ArrayDeque<>();
        Set<String> visited = new HashSet<>();
        
        queue.offer(start);
        visited.add(start);
        
        int moves = 0;
        
        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                String curr = queue.poll();
                if (curr.equals(target)) {
                    return moves;
                }
                
                int zeroIdx = curr.indexOf('0');
                for (int nextIdx : neighbors[zeroIdx]) {
                    String nextState = swap(curr, zeroIdx, nextIdx);
                    if (visited.add(nextState)) {
                        queue.offer(nextState);
                    }
                }
            }
            moves++;
        }
        
        return -1;
    }

    private String swap(String s, int i, int j) {
        char[] chars = s.toCharArray();
        char temp = chars[i];
        chars[i] = chars[j];
        chars[j] = temp;
        return new String(chars);
    }
}
