class Solution {

    public List<List<String>> solveNQueens(int n) {
        boolean[][] board = new boolean[n][n];

        List<List<String>> result = new ArrayList<>();
        dfs(board, 0, n, result);
        return result;
    }

    private void dfs(boolean[][] board, int r, int n, List<List<String>> result) {
        if (r < 0 || r > n) return;

        if (r == n) {
            buildResult(board, result);
            return;
        }

        for (int c = 0; c < n; c++) {
            if (!canPlaceQ(board, r, c)) continue;

            board[r][c] = true;
            dfs(board, r + 1, n, result);
            board[r][c] = false;
        }
    }

    private boolean canPlaceQ(boolean[][] board, int row, int col) {
        // top
        for (int r = 0; r <= row; r++) {
            if (board[r][col]) return false;
        }

        // left
        for (int c = 0; c <= col; c++) {
            if (board[row][c]) return false;
        }

        // top-left
        for (int r = row - 1, c = col - 1; r >= 0 && c >= 0; r--, c--) {
            if (board[r][c]) return false;
        }

        // top-right
        for (int r = row - 1, c = col + 1; r >= 0 && c < board.length; r--, c++) {
            if (board[r][c]) return false;
        }

        return true;
    }

    private void buildResult(boolean[][] board, List<List<String>> result) {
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
    }

}
