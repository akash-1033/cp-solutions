class Solution {
    public int[] getFinalState(int[] nums, int k, int multiplier) {
        while (k-- > 0) {
            int mn = Integer.MAX_VALUE, x = -1;
            for (int i = 0; i < nums.length; i++) {
                if (nums[i] < mn) {
                    mn = nums[i];
                    x = i;
                }
            }
            nums[x] = multiplier * nums[x];
        }
        return nums;
    }
}
