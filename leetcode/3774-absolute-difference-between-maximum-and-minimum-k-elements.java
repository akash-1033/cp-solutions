class Solution {
    public int absDifference(int[] nums, int k) {
        Arrays.sort(nums);
        int s = 0, n = k;
        for (int i = nums.length - 1; n > 0; i--) {
            s += nums[i];
            n--;
        }
        for (int i = 0; i < k; i++) {
            s -= nums[i];
        }
        return s;
    }
}
