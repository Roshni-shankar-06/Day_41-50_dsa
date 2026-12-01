class Solution:
    def construct(self, grid: list[list[int]]) -> 'Node':
        def dfs(r: int, c: int, size: int) -> 'Node':
            # Check if every cell in the current sub-grid has the same value
            first_val = grid[r][c]
            is_uniform = True
            
            for i in range(r, r + size):
                for j in range(c, c + size):
                    if grid[i][j] != first_val:
                        is_uniform = False
                        break
                if not is_uniform:
                    break
            
            # Base case: return a leaf node if all values match
            if is_uniform:
                return Node(bool(first_val), True, None, None, None, None)
            
            # Recursive case: split into 4 equal quadrants
            half = size // 2
            top_left = dfs(r, c, half)
            top_right = dfs(r, c + half, half)
            bottom_left = dfs(r + half, c, half)
            bottom_right = dfs(r + half, c + half, half)
            
            # Internal nodes can have any boolean value (True is standard)
            return Node(True, False, top_left, top_right, bottom_left, bottom_right)

        return dfs(0, 0, len(grid))
