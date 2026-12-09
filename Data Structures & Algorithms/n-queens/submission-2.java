class Solution {

    /**
     * N 皇后：在 n x n 棋盤上放 n 顆皇后，且彼此不能互相攻擊
     * （同一列、同一欄、同一條斜線上都不能有兩顆皇后）。
     *
     * 解法：回溯（backtracking）。一列一列放，每一列恰好放一顆皇后，
     * 放不下就退回上一列換位置。
     */
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> result = new ArrayList<>();
        dfs(n, 0, new boolean[n][n], new boolean[n], new boolean[2 * n - 1], new boolean[2 * n - 1], result);
        return result;
    }

    /**
     * 在第 r 列挑一個欄位放皇后，再遞迴處理第 r + 1 列。
     *
     * @param n            棋盤大小
     * @param r            目前要放的列（row），從 0 開始
     * @param board        棋盤，true 代表該格有皇后（只用來輸出答案）
     * @param usedCols     usedCols[c]：第 c 欄是否已有皇后
     * @param usedDiag     usedDiag[...]：「\」方向（↘）的斜線是否已有皇后
     * @param usedAntiDiag usedAntiDiag[...]：「/」方向（↙）的斜線是否已有皇后
     * @param result       收集所有解
     */
    private void dfs(int n, int r, boolean[][] board, boolean[] usedCols, boolean[] usedDiag, boolean[] usedAntiDiag, List<List<String>> result) {
        if (r == n) {
            buildResult(board, result);
            return;
        }

        for (int c = 0; c < n; c++) {
            int diag = r - c + n - 1;   // ↘ 方向的斜線編號
            int antiDiag = r + c;       // ↙ 方向的斜線編號

            // 同欄、同 ↘ 斜線、同 ↙ 斜線，只要任何一個已有皇后，這格就不能放
            if (usedCols[c] || usedDiag[diag] || usedAntiDiag[antiDiag]) continue;

            board[r][c] = usedCols[c] = usedDiag[diag] = usedAntiDiag[antiDiag] = true;
            dfs(n, r + 1, board, usedCols, usedDiag, usedAntiDiag, result);
            board[r][c] = usedCols[c] = usedDiag[diag] = usedAntiDiag[antiDiag] = false;
        }
    }

    private void buildResult(boolean[][] board, List<List<String>> result) {
        List<String> res = new ArrayList<>();
        StringBuilder sb = new StringBuilder();

        for (boolean[] row : board) {
            for (boolean cell : row) {
                sb.append(cell ? 'Q' : '.');
            }
            res.add(sb.toString());
            sb.setLength(0);
        }
        result.add(res);
    }

}