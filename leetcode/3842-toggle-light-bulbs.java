class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] hash = new int[101];
        TreeSet<Integer> st = new TreeSet<>();
        for (int i : bulbs) {
            hash[i] = (hash[i] ^ 1);
            st.add(i);
        }
        List<Integer> res = new ArrayList<>();
        for (int i : st) {
            if (hash[i] == 1) {
                res.add(i);
            }
        }
        return res;
    }
}
