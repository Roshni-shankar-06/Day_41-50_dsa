class Solution {
    private static final int[][] DIRS = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

    public int[] hitBricks(int[][] grid, int[][] hits) {
        int m = grid.length;
        int n = grid[0].length;
        int roof = m * n;

        // 1. Copy the grid and remove all bricks targeted by hits upfront
        int[][] copy = new int[m][n];
        for (int r = 0; r < m; r++) {
            copy[r] = grid[r].clone();
        }
        for (int[] hit : hits) {
            copy[hit[0]][hit[1]] = 0;
        }

        // 2. Build initial DSU components from the remaining bricks
        DSU dsu = new DSU(m * n + 1);
        for (int c = 0; c < n; c++) {
            if (copy[0][c] == 1) {
                dsu.union(c, roof);
            }
        }
        for (int r = 1; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (copy[r][c] == 1) {
                    if (copy[r - 1][c] == 1) {
                        dsu.union(r * n + c, (r - 1) * n + c);
                    }
                    if (c > 0 && copy[r][c - 1] == 1) {
                        dsu.union(r * n + c, r * n + (c - 1));
                    }
                }
            }
        }

        // 3. Add bricks back in reverse order and count newly stabilized bricks
        int[] result = new int[hits.length];
        for (int i = hits.length - 1; i >= 0; i--) {
            int r = hits[i][0];
            int c = hits[i][1];

            // If there was no brick at this cell originally, nothing falls
            if (grid[r][c] == 0) {
                continue;
            }

            int prevRoofSize = dsu.getSize(roof);
            int idx = r * n + c;

            if (r == 0) {
                dsu.union(idx, roof);
            }
            for (int[] d : DIRS) {
                int nr = r + d[0];
                int nc = c + d[1];
                if (nr >= 0 && nr < m && nc >= 0 && nc < n && copy[nr][nc] == 1) {
                    dsu.union(idx, nr * n + nc);
                }
            }

            copy[r][c] = 1;
            int newRoofSize = dsu.getSize(roof);
            // Subtract 1 to exclude the restored brick itself; clamp at 0 if still disconnected
            result[i] = Math.max(0, newRoofSize - prevRoofSize - 1);
        }

        return result;
    }

    private static class DSU {
        int[] parent;
        int[] size;

        DSU(int n) {
            parent = new int[n];
            size = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
                size[i] = 1;
            }
        }

        int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]);
            }
            return parent[x];
        }

        void union(int x, int y) {
            int rootX = find(x);
            int rootY = find(y);
            if (rootX == rootY) return;

            if (size[rootX] < size[rootY]) {
                parent[rootX] = rootY;
                size[rootY] += size[rootX];
            } else {
                parent[rootY] = rootX;
                size[rootX] += size[rootY];
            }
        }

        int getSize(int x) {
            return size[find(x)];
        }
    }
}
