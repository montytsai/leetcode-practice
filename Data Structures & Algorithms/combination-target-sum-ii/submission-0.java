class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(candidates); // may contain duplicates
        backtracking(candidates, 0, target, result, new ArrayList<>());
        return result;
    }

    private void backtracking(int[] nums, int start, int target, 
                              List<List<Integer>> result, List<Integer> path) {
        if (target < 0) return;
        if (target == 0) {
            result.add(new ArrayList<>(path));
            return;
        }

        for (int i = start; i < nums.length; i++) {
            if (i > start && nums[i] == nums[i - 1]) continue; // 去重

            int val = nums[i];
            if (val > target) continue; // 剪枝

            path.add(val);
            backtracking(nums, i + 1, target - val, result, path); // at most once
            path.remove(path.size() - 1);
        }
    }
}
