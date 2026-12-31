class Solution {
    public int maximumUnits(int[][] bT, int s) {
        Arrays.sort(bT, (a, b) -> Integer.compare(b[1], a[1]));
        int c = 0;
        for (int[] arr : bT) {
            if (arr[0] <= s) {
                s -= arr[0];
                c += arr[1] * arr[0];
            } else {
                c += s * arr[1];
                s = 0;
            }
            if (s == 0) {
                return c;
            }
        }
        return c;
    }
}
