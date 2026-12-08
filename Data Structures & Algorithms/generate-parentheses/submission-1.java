class Solution {

    private static final String LEFT = "(";
    private static final String RIGHT = ")";

    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        backtracking(n, n, result, new StringBuilder());
        return result;
    }

    private void backtracking(int lCnt, int rCnt, List<String> result, StringBuilder path) {
        if (lCnt == 0 && rCnt == 0) {
            result.add(path.toString());
            return;
        }

        if (lCnt > 0) {
            path.append(LEFT);
            backtracking(lCnt - 1, rCnt, result, path);
            path.deleteCharAt(path.length() - 1);
        }
        if (rCnt > lCnt) {
            path.append(RIGHT);
            backtracking(lCnt, rCnt - 1, result, path);
            path.deleteCharAt(path.length() - 1);
        }
    }

}
