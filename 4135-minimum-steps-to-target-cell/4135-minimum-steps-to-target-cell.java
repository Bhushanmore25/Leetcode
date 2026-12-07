
class Solution {
    public int minStepsToTarget(int[][] grid, int[] tar) {

        int m = grid.length;
        int n = grid[0].length;

        int[][] dirs = {
            {-1, 0},  
            {0, 1},   
            {1, 0},   
            {0, -1}   
        };

        Queue<int[]> q = new LinkedList<>();
        boolean[][] visited = new boolean[m][n];
        int[][] dist = new int[m][n];

        q.add(new int[]{tar[0], tar[1]});
        visited[tar[0]][tar[1]] = true;

        while (!q.isEmpty()) {

            int[] curr = q.poll();

            int x = curr[0];
            int y = curr[1];

            for (int i = 0; i < 4; i++) {

                if ((grid[x][y] & (1 << i)) == 0) {
                    continue;
                }

                int newX = x + dirs[i][0];
                int newY = y + dirs[i][1];
                if (newX < 0 || newY < 0 ||
                    newX >= m || newY >= n) {

                    return dist[x][y] + 1;
                }

                if (visited[newX][newY]) {
                    continue;
                }

                visited[newX][newY] = true;
                dist[newX][newY] = dist[x][y] + 1;

                q.add(new int[]{newX, newY});
            }
        }

        return -1;
    }
}
