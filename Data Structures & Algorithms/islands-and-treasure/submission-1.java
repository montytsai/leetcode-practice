class Solution {
    private static final int[][] DIRS = new int[][] {{0, -1}, {0, 1}, {-1, 0}, {1, 0}};
    private static final int INF = 2147483647;

    private record Coordinate(int y, int x) {}

    public void islandsAndTreasure(int[][] grid) {
        int yLen = grid.length;
        int xLen = grid[0].length;

        Queue<Coordinate> queue = new ArrayDeque<>();

        // 1. 把所有 treasure 收集起來
        for (int y = 0; y < yLen; y++) {
            for (int x = 0; x < xLen; x++) {
                if (grid[y][x] == 0) {
                    queue.offer(new Coordinate(y, x));
                }
            }
        }

        // 2. 從 treasure 擴散
        while (!queue.isEmpty()) {
            Coordinate curr = queue.poll();
            int distance = grid[curr.y][curr.x];

            for (int[] dir : DIRS) {
                int nextY = curr.y + dir[0];
                int nextX = curr.x + dir[1];
                if (nextY >= 0 && nextY < yLen && nextX >= 0 && nextX < xLen
                    && grid[nextY][nextX] == INF) {
                    grid[nextY][nextX] = distance + 1; // 入隊前就要標記
                    queue.offer(new Coordinate(nextY, nextX));
                }
            }
        }
    }
}
