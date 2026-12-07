class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List result = new ArrayList<>();
        backtracking(nums, 0, result, new ArrayList<>());
        return result;
    }

    private void backtracking(int[] nums, int start, List<List<Integer>> result, List<Integer> path) {
        result.add(new ArrayList<>(path));

        for (int i = start; i < nums.length; i++) {
            path.add(nums[i]);
            backtracking(nums, i + 1, result, path);
            path.remove(path.size() - 1);
        }
    }
}
