class Solution {
    private static final int[][] DIRS = new int[][] {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

    public int orangesRotting(int[][] grid) {
        int yLen = grid.length;
        int xLen = grid[0].length;

        Queue<int[]> queue = new ArrayDeque<>();

        int freshCnt = 0; // 新鮮橘子總數

        // 儲存所有爛橘子
        for (int y = 0; y < yLen; y++) {
            for (int x = 0; x < xLen; x++) {
                if (grid[y][x] == 2) {
                    queue.offer(new int[] {y, x});
                } else if (grid[y][x] == 1) {
                    freshCnt++;
                }
            }
        }

        int times = 0;

        // 從爛橘子每圈往外擴散
        while (!queue.isEmpty()) {
            boolean expand = false; // 這層是否有擴散

            int size = queue.size();
            while (size-- > 0) {
                int[] cur = queue.poll(); // 撈出來一定是爛橘子

                for (int[] dir : DIRS) { // 四個方向擴散
                    int nextY = cur[0] + dir[0];
                    int nextX = cur[1] + dir[1];

                    if (nextY >= 0 && nextY < yLen && nextX >= 0 && nextX < xLen
                        && grid[nextY][nextX] == 1) { // 只有新鮮橘子會被感染
                        expand = true;
                        freshCnt--;
                        grid[nextY][nextX] = 2;
                        queue.offer(new int[] {nextY, nextX});
                    }
                }
            }

            if (expand) {
                times++;
            }
        }

        return freshCnt > 0 ? -1: times;
    }
}
