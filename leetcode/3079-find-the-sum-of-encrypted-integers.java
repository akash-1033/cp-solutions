class Solution {
    public int sumOfEncryptedInt(int[] nums) {
        int s = 0;
        for (int i : nums) {
            s += encrypt(i);
        }
        return s;
    }

    public int encrypt(int n) {
        int k = n, mx = Integer.MIN_VALUE, c = 0;
        while (k > 0) {
            mx = Math.max(mx, k % 10);
            k /= 10;
            c++;
        }
        int q = 0;
        while (c > 0) {
            q = q * 10 + mx;
            c--;
        }
        return q;
    }
}
