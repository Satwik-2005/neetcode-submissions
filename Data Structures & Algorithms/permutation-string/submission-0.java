class Solution {

    private boolean allZero(int[] hash) {
        for(int x : hash)
            if(x != 0)
                return false;
        return true;
    }

    public boolean checkInclusion(String s1, String s2) {
        int m = s1.length();
        int n = s2.length();

        if(m > n)
            return false;

        int[] hash = new int[26];   
        
        for(int i = 0; i < m; i++) {
            hash[s1.charAt(i) - 'a']++;
            hash[s2.charAt(i) - 'a']--;
        }

        if(allZero(hash))
            return true;

        for(int right = m; right < n; right++) {
            hash[s2.charAt(right) - 'a']--;        
            hash[s2.charAt(right - m) - 'a']++;    

            if(allZero(hash))
                return true;
        }

        return false;
    }
}