class Solution {
    public int characterReplacement(String s, int k) {
        int[] count = new int[26];
        int n = s.length();

        int left = 0;
        int maxFreq = 0;     // highest count of one letter seen in a window so far
        int maxLength = 0;

        for(int right = 0; right < n; right++) {
            count[s.charAt(right) - 'A']++;
            maxFreq = Math.max(maxFreq, count[s.charAt(right) - 'A']);

            // letters to change = window size - most frequent letter
            if((right - left + 1) - maxFreq > k) {
                count[s.charAt(left) - 'A']--;   // remove the LEFT character
                left++;
            }

            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;
    }
}