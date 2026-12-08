class Solution {

    private static final String left = "(";
    private static final String right = ")";

    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        backtracking(n, 0, 0, result, new StringBuilder());
        return result;
    }

    private void backtracking(int n, int lCnt, int rCnt, List<String> result, StringBuilder path) {
        if (path.length() == n * 2) {
            result.add(path.toString());
            return;
        }

        if (lCnt < n) {
            path.append(left);
            backtracking(n, lCnt + 1, rCnt, result, path);
            path.deleteCharAt(path.length() - 1);
        }
        if (rCnt < n && rCnt < lCnt) {
            path.append(right);
            backtracking(n, lCnt, rCnt + 1, result, path);
            path.deleteCharAt(path.length() - 1);
        }
    }

}
