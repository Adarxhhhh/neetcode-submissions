class Solution {
    public void solve(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        Queue<int[]> queue = new LinkedList<>();
        int[][] dirs = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};

        for (int i = 0; i < m; i++) {
            if (grid[i][0] == 'O')
                markEdges(grid, i, 0, queue);
            if (grid[i][n - 1] == 'O')
                markEdges(grid, i, n - 1, queue);
        }

        for (int j = 1; j < n - 1; j++) {
            if (grid[0][j] == 'O')
                markEdges(grid, 0, j, queue);
            if (grid[m - 1][j] == 'O')
                markEdges(grid, m - 1, j, queue);
        }

        while (!queue.isEmpty()) {
            int[] curr = queue.poll();

            for (int[] dir : dirs) {
                int nr = curr[0] + dir[0];
                int nc = curr[1] + dir[1];

                if (nr < 0 || nc < 0 || nr >= m || nc >= n || grid[nr][nc] != 'O') {
                    continue;
                }

                markEdges(grid, nr, nc, queue);
            }
        }

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == '#') {
                    grid[i][j] = 'O';
                } else if (grid[i][j] == 'O') {
                    grid[i][j] = 'X';
                }
            }
        }
    }

    public void markEdges(char[][] board, int i, int j, Queue<int[]> queue) {
        board[i][j] = '#';
        queue.offer(new int[] {i, j});
    }
}
