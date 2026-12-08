class Solution {

    private static final int[][] dirs = new int[][] {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    private final class Node {
        private final Node[] next = new Node[128];
        private String word;
    }

    public boolean exist(char[][] board, String word) {
        // generate trie
        Node root = new Node();
        Node curr = root;
        for (char ch: word.toCharArray()) {
            int index = ch;
            if (curr.next[index] == null) {
                curr.next[index] = new Node();
            }
            curr = curr.next[index];
        }
        curr.word = word;

        // dfs
        for (int y = 0; y < board.length; y++) {
            for (int x = 0; x < board[0].length; x++) {
                if (dfs(board, y, x, root)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean dfs(char[][] board, int y, int x, Node parent) {
        if (y < 0 || y >= board.length || x < 0 || x >= board[0].length) {
            return false;
        }

        char currCh = board[y][x];
        if (currCh == '#') {
            return false;
        }

        Node curr = parent.next[currCh];
        if (curr == null) return false;

        if (curr.word != null) {
            return true;
        }

        board[y][x] = '#';

        for (int[] dir : dirs) {
            if (dfs(board, y + dir[0], x + dir[1], curr)) {
                return true;
            }
        }

        board[y][x] = currCh;
        return false;
    }
}












