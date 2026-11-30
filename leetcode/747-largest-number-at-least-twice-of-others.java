class Solution {
    public int dominantIndex(int[] nums) {
        int mx = Integer.MIN_VALUE;
        for (int i : nums) {
            mx = Math.max(mx, i);
        }
        int c = 0, x = -1;
        for (int i = 0; i < nums.length; i++) {
            if (2 * nums[i] > mx) {
                c++;
                x = i;
            }
        }
        return c == 1 ? x : -1;
    }
}
