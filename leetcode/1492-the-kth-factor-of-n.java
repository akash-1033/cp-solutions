class Solution {
    public int kthFactor(int n, int k) {
        int i = 1;
        while (k > 0) {
            if (n % i == 0) {
                k--;
            }
            if (n < i) {
                return -1;
            }
            i++;
        }
        return i - 1;
    }
}
