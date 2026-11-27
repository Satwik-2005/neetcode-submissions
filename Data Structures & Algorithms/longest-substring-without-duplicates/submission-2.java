class Solution {
    public int lengthOfLongestSubstring(String s) {
        Map<Character, Integer> map = new HashMap<>();
        int n = s.length();

        int left = 0;
        int right = 0;
        int maxLength = 0;

        while(right < n) {
            char ch = s.charAt(right);

            if(map.containsKey(ch)) 
                left = Math.max(left, map.get(ch) + 1);

            maxLength = Math.max(maxLength, right - left + 1);
            map.put(ch, right);

            right += 1;
        }

        return maxLength;
    }
}
