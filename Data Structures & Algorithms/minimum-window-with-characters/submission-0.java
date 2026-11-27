class Solution {
    public String minWindow(String s, String t) {
        int n = s.length();
        int m = t.length();

        int[] hash = new int[256];
        int count = 0;
        int minLength = Integer.MAX_VALUE;
        int startIndex = -1;

        for(int i = 0; i < m; i++)
            hash[t.charAt(i)]++;

        int left = 0;

        for(int right = 0; right < n; right++) {
            char ch = s.charAt(right);

            if(hash[ch] > 0)
                count++;           // this char was still needed

            hash[ch]--;

            // shrink while the window still covers all of t
            while(count == m) {
                if(right - left + 1 < minLength) {
                    minLength = right - left + 1;
                    startIndex = left;
                }

                char leftCh = s.charAt(left);
                hash[leftCh]++;

                if(hash[leftCh] > 0)
                    count--;       // we just removed a needed char

                left++;
            }
        }

        return startIndex == -1 ? "" : s.substring(startIndex, startIndex + minLength);
    }
}