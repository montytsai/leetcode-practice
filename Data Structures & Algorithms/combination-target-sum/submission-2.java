class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> result = new ArrayList<>();
        backtracking(nums, 0, target, result, new ArrayList<>());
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
            int val = nums[i];
            if (val > target) continue;

            path.add(val);
            backtracking(nums, i, target - val, result, path);
            path.remove(path.size() - 1);
        }
    }
}
