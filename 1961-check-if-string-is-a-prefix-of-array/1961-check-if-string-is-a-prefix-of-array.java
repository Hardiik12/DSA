class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder();
        
        for (String word : words) {
            sb.append(word);
            if (sb.length() > s.length()) {
                return false;
            }
            if (sb.length() == s.length()) {
                return sb.toString().equals(s);
            }
            // Check if current prefix still matches s
            if (!s.startsWith(sb.toString())) {
                return false;
            }
        }
        
        return false;
    }
}