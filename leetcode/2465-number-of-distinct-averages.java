class Solution {
    public int distinctAverages(int[] nums) {
        HashSet<Double> st = new HashSet<>();
        Arrays.sort(nums);
        int n = nums.length;
        for (int i = 0; i < n / 2; i++) {
            st.add((nums[i] + nums[n - i - 1] + 0.0D) / 2);
        }
        return st.size();
    }
}
