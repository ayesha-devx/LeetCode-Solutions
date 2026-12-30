import java.util.*;

class Solution {
    public List<Integer> findAnagrams(String s, String p) {

        List<Integer> result = new ArrayList<>();

        if (p.length() > s.length()) {
            return result;
        }

        int[] pFreq = new int[26];
        int[] windowFreq = new int[26];

        int k = p.length();

        // Store frequency of p and first window
        for (int i = 0; i < k; i++) {
            pFreq[p.charAt(i) - 'a']++;
            windowFreq[s.charAt(i) - 'a']++;
        }

        // Check first window
        if (Arrays.equals(pFreq, windowFreq)) {
            result.add(0);
        }

        // Slide the window
        for (int right = k; right < s.length(); right++) {

            // Add new character
            windowFreq[s.charAt(right) - 'a']++;

            // Remove outgoing character
            windowFreq[s.charAt(right - k) - 'a']--;

            if (Arrays.equals(pFreq, windowFreq)) {
                result.add(right - k + 1);
            }
        }

        return result;
    }
}