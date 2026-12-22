import java.util.*;

class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }

        List<Integer> counts = new ArrayList<>();
        for (int f : freq) {
            if (f > 0) {
                counts.add(f);
            }
        }

        // If distinct characters are already <= k, no deletions needed
        if (counts.size() <= k) {
            return 0;
        }

        Collections.sort(counts);

        int deletions = 0;
        int toRemove = counts.size() - k;

        // Delete the least frequent characters first
        for (int i = 0; i < toRemove; i++) {
            deletions += counts.get(i);
        }

        return deletions;
    }
}