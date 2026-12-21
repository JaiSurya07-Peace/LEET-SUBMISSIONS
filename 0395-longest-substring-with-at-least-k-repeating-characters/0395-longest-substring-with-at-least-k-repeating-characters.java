class Solution {
    public int longestSubstring(String s, int k) {
       return longestSubStringAlgo(s, 0, s.length(), k);
    }

    int longestSubStringAlgo(String s, int start, int end, int k){
        if(end < k) return 0;
        int[] countMap = new int[26];
        for(int i = start;i < end;i++){
            countMap[s.charAt(i) - 'a']++;
        }
        for(int mid = start;mid < end;mid++){
            if(countMap[s.charAt(mid) - 'a'] >= k) continue;
            int midNext = mid + 1;
            while(midNext < end && countMap[s.charAt(midNext) - 'a'] < k) midNext++;
            return Math.max(longestSubStringAlgo(s, start, mid, k), longestSubStringAlgo(s, midNext, end, k));
        }
        return end-start; 
    }
}