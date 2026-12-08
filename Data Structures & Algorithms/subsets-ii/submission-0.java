class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums); // may contain duplicates

        List<List<Integer>> result = new ArrayList<>();
        backtracking(nums, 0, result, new ArrayList<>());
        return result;
    }

    private void backtracking(int[] nums, int start, List<List<Integer>> result, List<Integer> path) {
        result.add(new ArrayList<>(path));

        for (int i = start; i < nums.length; i++) {
            if (i > start && nums[i - 1] == nums[i]) continue;

            path.add(nums[i]);
            backtracking(nums, i + 1, result, path);
            path.remove(path.size() - 1);
        }
    }
}
