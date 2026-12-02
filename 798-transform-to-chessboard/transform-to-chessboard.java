class Solution {
    public int movesToChessboard(int[][] board) {
        int n = board.length;
        
        // 1. Check board validity: Every 2x2 rectangle must have an even number of 1s (0, 2, or 4)
        // which is equivalent to checking board[0][0] ^ board[i][0] ^ board[0][j] ^ board[i][j] == 0
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if ((board[0][0] ^ board[i][0] ^ board[0][j] ^ board[i][j]) == 1) {
                    return -1;
                }
            }
        }
        
        int rowSum = 0, colSum = 0;
        int rowMisplaced = 0, colMisplaced = 0;
        
        // 2. Count 1s in the first row/column and count misplaced elements
        for (int i = 0; i < n; i++) {
            rowSum += board[0][i];
            colSum += board[i][0];
            
            // Compare against the alternating pattern starting with 0: [0, 1, 0, 1, ...]
            if (board[i][0] != i % 2) rowMisplaced++;
            if (board[0][i] != i % 2) colMisplaced++;
        }
        
        // 3. Validate the count of 1s in the first row and column
        if (rowSum < n / 2 || rowSum > (n + 1) / 2) return -1;
        if (colSum < n / 2 || colSum > (n + 1) / 2) return -1;
        
        // 4. Calculate minimum swaps needed
        if (n % 2 == 1) {
            // For odd n, there is only one valid alternating target pattern (odd number of misplaced items is impossible)
            if (rowMisplaced % 2 == 1) rowMisplaced = n - rowMisplaced;
            if (colMisplaced % 2 == 1) colMisplaced = n - colMisplaced;
        } else {
            // For even n, take the minimum swaps between starting with 0 vs starting with 1
            rowMisplaced = Math.min(rowMisplaced, n - rowMisplaced);
            colMisplaced = Math.min(colMisplaced, n - colMisplaced);
        }
        
        // Each swap fixes two misplaced rows/columns
        return (rowMisplaced + colMisplaced) / 2;
    }
}
