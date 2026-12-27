class Solution {
    public int minRotations(String s) {
        int x = 0, c = 0;
        for (int i = 0; i < s.length(); i++) {
            int q = s.charAt(i) - '0';
            int w = Math.abs(q - c);
            x += Math.min(w, 10 - w);
            c = q;
        }
        return x;
    }
}
