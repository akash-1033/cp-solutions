class Solution {
    public String digitSum(String s, int k) {
        StringBuilder q = new StringBuilder(s);
        while (q.length() > k) {
            StringBuilder str = new StringBuilder();
            int i = 0;
            while (i < q.length()) {
                int n = k, x = 0;
                while (n-- > 0 && i < q.length()) {
                    x += q.charAt(i) - '0';
                    i++;
                }
                str.append(x);
            }
            q = str;
        }
        return q.toString();
    }
}
