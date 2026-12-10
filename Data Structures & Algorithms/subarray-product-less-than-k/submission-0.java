class Solution {

    public int numSubarrayProductLessThanK(int[] nums, int k) {
        int res = 0;

        long product = 1;
        int l = 0;
        int r = 0;
        while (r < nums.length) {
            if (product * nums[r] < k) {
                product *= nums[r];
                res += r - l + 1;
                r++;
            } else {
                product = Math.max(1, product / nums[l]);
                l++;
                if (l > r) r = l;
            }
        }

        return res;
    }

}