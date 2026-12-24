class Solution {
    public int numberOfSpecialChars(String word) {
        int[] hash1 = new int[26];
        int[] hash2 = new int[26];
        for (int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);
            if (ch >= 'a' && ch <= 'z') {
                hash1[ch - 'a'] = 1;
            } else {
                hash2[ch - 'A'] = 1;
            }
        }
        int x = 0;
        for (int i = 0; i < 26; i++) {
            if (hash1[i] == 1 && hash2[i] == 1) {
                x++;
            }
        }
        return x;
    }
}
