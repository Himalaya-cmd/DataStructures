class Solution {
    class pair {
        int i, j, dist;
        pair(int i, int j, int dist) {
            this.i = i;
            this.j = j;
            this.dist = dist;
        }
    }

    public int minStepsToTarget(int[][] grid, int[] target) {
        int n = grid.length;
        int m = grid[0].length;

        ArrayList<pair> list = new ArrayList<>();

        int up = 1, right = 2, down = 4, left = 8;

        // All corners
        if ((grid[0][0] & up) != 0 || (grid[0][0] & left) != 0)
            list.add(new pair(0, 0, 1));

        if ((grid[0][m-1] & up) != 0 || (grid[0][m-1] & right) != 0)
            list.add(new pair(0, m-1, 1));

        if ((grid[n-1][0] & down) != 0 || (grid[n-1][0] & left) != 0)
            list.add(new pair(n-1, 0, 1));

        if ((grid[n-1][m-1] & down) != 0 || (grid[n-1][m-1] & right) != 0)
            list.add(new pair(n-1, m-1, 1));

        // Between corners
        for (int j = 1; j < m-1; j++) {
            if ((grid[0][j] & up) != 0)
                list.add(new pair(0, j, 1));

            if ((grid[n-1][j] & down) != 0)
                list.add(new pair(n-1, j, 1));
        }

        for (int i = 1; i < n-1; i++) {
            if ((grid[i][0] & left) != 0)
                list.add(new pair(i, 0, 1));

            if ((grid[i][m-1] & right) != 0)
                list.add(new pair(i, m-1, 1));
        }

        Queue<pair> q = new LinkedList<>();
        boolean[][] visited = new boolean[n][m];

        for (pair p : list) {
            if (!visited[p.i][p.j]) {
                q.add(p);
                visited[p.i][p.j] = true;
            }
        }

        int[] dr = {-1, 0, 1, 0};
        int[] dc = {0, 1, 0, -1};

        int[] mask = {up, right, down, left};
        int[] opposite = {down, left, up, right};

        while (!q.isEmpty()) {
            pair p = q.poll();

            int r = p.i;
            int c = p.j;
            int dist = p.dist;

            if (r == target[0] && c == target[1])
                return dist;

            for (int d = 0; d < 4; d++) {
                int nr = r + dr[d];
                int nc = c + dc[d];

                if(nr < 0 || nc < 0 || nr >= n || nc >= m)continue;
                if(visited[nr][nc])continue;

                if ((grid[r][c] & mask[d]) != 0 && (grid[nr][nc] & opposite[d]) != 0) {
                    visited[nr][nc] = true;
                    q.add(new pair(nr, nc, dist + 1));
                }
            }
        }
        return -1;
    }
}
