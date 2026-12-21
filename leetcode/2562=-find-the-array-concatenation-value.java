class Solution {
    public long findTheArrayConcVal(int[] nums) {
        long s = 0;
        int n = nums.length;
        for (int i = 0; i < n / 2; i++) {
            String r = Integer.toString(nums[i]);
            String t = r + Integer.toString(nums[n - i - 1]);
            long q = Long.parseLong(t);
            s += q;
        }
        if (n % 2 == 1) {
            s += (long) (nums[n / 2]);
        }
        return s;
    }
}
