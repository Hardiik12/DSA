class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }

        int distinct = 0;
        java.util.List<Integer> counts = new java.util.ArrayList<>();
        for (int f : freq) {
            if (f > 0) {
                distinct++;
                counts.add(f);
            }
        }

        if (distinct <= k) return 0;

        java.util.Collections.sort(counts);

        int deletions = 0;
        int toRemove = distinct - k;
        for (int i = 0; i < toRemove; i++) {
            deletions += counts.get(i);
        }

        return deletions;
    }
}