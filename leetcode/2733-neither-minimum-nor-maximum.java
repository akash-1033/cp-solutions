class Solution {
    public int findNonMinOrMax(int[] nums) {
        int mn = Integer.MAX_VALUE, mx = Integer.MIN_VALUE;
        for (int i : nums) {
            mn = Math.min(mn, i);
            mx = Math.max(mx, i);
        }
        for (int i : nums) {
            if (i != mn && i != mx) {
                return i;
            }
        }
        return -1;
    }
}
