class Solution {
    public int uniqueMorseRepresentations(String[] words) {
        String[] arr = new String[] { ".-", "-...", "-.-.", "-..", ".", "..-.", "--.",
                "....", "..", ".---", "-.-", ".-..", "--", "-.", "---", ".--.", "--.-", ".-.", "...",
                "-", "..-", "...-", ".--", "-..-", "-.--", "--.." };
        Set<String> st = new HashSet<>();
        for (String str : words) {
            StringBuilder s = new StringBuilder();
            for (int i = 0; i < str.length(); i++) {
                s.append(arr[str.charAt(i) - 'a']);
            }
            st.add(s.toString());
        }
        return st.size();
    }
}
