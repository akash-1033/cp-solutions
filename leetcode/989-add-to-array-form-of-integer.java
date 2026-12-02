class Solution {
    public List<Integer> addToArrayForm(int[] num, int k) {
        List<Integer> res = new ArrayList<>();
        int i = num.length - 1;
        int x = k;
        while (i >= 0 || x > 0) {
            if (i >= 0) {
                x += num[i];
                i--;
            }
            res.add(x % 10);
            x /= 10;
        }
        Collections.reverse(res);
        return res;
    }
}
