class Solution {
    public int lengthOfLongestSubstring(String s) {
        int l = 0, r = 0, maxLen = 0;
        boolean[] visited = new boolean[128];
        
        while (r < s.length()) {
            char ch = s.charAt(r);
            
            while (visited[ch]) {
                visited[s.charAt(l)] = false;
                l++;
            }
            
            visited[ch] = true;
            maxLen = Math.max(maxLen, r - l + 1);
            r++;
        }
        return maxLen;
    }
}
