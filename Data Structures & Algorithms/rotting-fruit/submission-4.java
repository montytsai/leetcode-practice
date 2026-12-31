class Solution {
    private static final int[][] DIRS = new int[][] {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

    public int orangesRotting(int[][] grid) {
        int yLen = grid.length;
        int xLen = grid[0].length;

        // 儲存爛橘子座標(y, x)、第幾圈擴散
        Queue<int[]> queue = new ArrayDeque<>();

        int freshCnt = 0; // 新鮮橘子總數

        // 儲存所有爛橘子
        for (int y = 0; y < yLen; y++) {
            for (int x = 0; x < xLen; x++) {
                if (grid[y][x] == 2) {
                    queue.offer(new int[] {y, x, 0});
                } else if (grid[y][x] == 1) {
                    freshCnt++;
                }
            }
        }

        if (freshCnt == 0) {
            return 0;
        }

        int times = 0;

        // 從爛橘子每圈往外擴散
        while (!queue.isEmpty()) {
            int[] cur = queue.poll(); // 撈出來一定是爛橘子

            int currTimes = cur[2];
            times = Math.max(times, currTimes);

            for (int[] dir : DIRS) { // 四個方向擴散
                int nextY = cur[0] + dir[0];
                int nextX = cur[1] + dir[1];

                if (nextY >= 0 && nextY < yLen && nextX >= 0 && nextX < xLen
                    && grid[nextY][nextX] == 1) { // 只有新鮮橘子會被感染
                    freshCnt--;
                    grid[nextY][nextX] = 2;
                    queue.offer(new int[] {nextY, nextX, currTimes + 1});
                }
            }
        }

        return freshCnt > 0 ? -1 : times;
    }
}
