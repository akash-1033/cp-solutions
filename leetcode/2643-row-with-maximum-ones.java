class Solution {
    public int[] rowAndMaximumOnes(int[][] mat) {
        int a = Integer.MIN_VALUE, b = 0;
        for (int i = 0; i < mat.length; i++) {
            int s = 0;
            for (int j = 0; j < mat[i].length; j++) {
                s += mat[i][j];
            }
            if (s > a) {
                a = s;
                b = i;
            }
        }
        return new int[] { b, a };
    }
}
