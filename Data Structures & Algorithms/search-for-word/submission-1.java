class Solution {

    private int[][] dirs = new int[][] {{1,0},{-1,0},{0,1},{0,-1}};

    private final class Node {
        private Node[] next = new Node[128];
        private boolean isEnd;
    }

    public boolean exist(char[][] board, String word) {
        // generate trie
        Node root = new Node();
        Node curr = root;
        for (char ch: word.toCharArray()) {
            if (curr.next[ch] == null) {
                curr.next[ch] = new Node();
            }
            curr = curr.next[ch];
        }
        curr.isEnd = true;

        // dfs
        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board[0].length; c++) {
                if (dfs(board, r, c, root)) {
                    return true;
                }
            }
        }

        return false;
    }

    private boolean dfs(char[][] board, int r, int c, Node parent) {
        if (r < 0 || r >= board.length || c < 0 || c >= board[0].length) return false;

        char ch = board[r][c];
        if (ch == '#') return false;

        Node curr = parent.next[ch];
        if (curr == null) return false;

        if (curr.isEnd) {
            return true;
        }

        board[r][c] = '#';

        for (int[] dir: dirs) {
            if (dfs(board, r + dir[0], c + dir[1], curr)) return true;
        }

        board[r][c] = ch;

        return false;
    }
}
