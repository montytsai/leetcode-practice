class Solution {

    private int n;

    public List<List<String>> solveNQueens(int n) {
        this.n = n;
        boolean[][] board = new boolean[n][n];

        List<List<String>> result = new ArrayList<>();
        dfs(board, 0, 0, n, result);
        return result;
    }

    private void dfs(boolean[][] board, int y, int x, int r, List<List<String>> result) {
        if (y < 0 || y >= n || x < 0 || x >= n) return;

        if (r == 0) {
            List<String> res = new ArrayList<>();
            StringBuilder sb = new StringBuilder();
            for (boolean[] row: board) {
                for (boolean col: row) {
                    sb.append(col ? 'Q' : '.');
                }
                res.add(sb.toString());
                sb.setLength(0);
            }
            result.add(res);
            return;
        }

        for (int ny = y; ny < n; ny++) {
            int startX = (ny == y) ? x : 0;
            for (int nx = startX; nx < n; nx++) {
                if (!canPlaceQ(board, ny, nx)) continue;

                board[ny][nx] = true;
                dfs(board, ny, nx, r - 1, result);
                board[ny][nx] = false;
            }
        }
        
    }

    private boolean canPlaceQ(boolean[][] board, int y, int x) {
        // top
        for (int r = 0; r <= y; r++) {
            if (board[r][x]) return false;
        }

        // left
        for (int c = 0; c <= x; c++) {
            if (board[y][c]) return false;
        }

        // top-left diagonal
        for (int r = y - 1, c = x - 1; r >= 0 && c >= 0; r--, c--) {
            if (board[r][c]) return false;
        }

        // top-right diagonal
        for (int r = y - 1, c = x + 1; r >= 0 && c < n; r--, c++) {
            if (board[r][c]) return false;
        }

        return true;
    }

}
