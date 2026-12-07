class Solution {
    public int countLargestGroup(int n) {
        int[] hash = new int[1001];
        int mx = Integer.MIN_VALUE;
        for (int i = 1; i <= n; i++) {
            int s = 0, x = i;
            while (x > 0) {
                s += x % 10;
                x /= 10;
            }
            hash[s]++;
            mx = Math.max(hash[s], mx);
        }
        int c = 0;
        for (int i : hash) {
            if (i == mx) {
                c++;
            }
        }
        return c;
    }
}
