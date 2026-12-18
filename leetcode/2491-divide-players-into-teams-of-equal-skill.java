class Solution {
    public long dividePlayers(int[] skill) {
        Arrays.sort(skill);
        int n = skill.length;
        long s = (long) (skill[0]) + (long) (skill[n - 1]), m = 0;
        for (int i = 0; i < n / 2; i++) {
            if ((long) skill[i] + (long) skill[n - i - 1] != s) {
                return -1;
            }
            m += (long) skill[i] * (long) skill[n - i - 1];
        }
        return m;
    }
}
