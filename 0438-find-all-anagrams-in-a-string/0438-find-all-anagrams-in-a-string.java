class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> res = new ArrayList<>();
        int n = s.length(), m = p.length();
        if(m > n) return res;
        HashMap<Character, Integer> hs = new HashMap<>();
        HashMap<Character, Integer> hs1 = new HashMap<>();
        for(int i = 0;i < m;i++){
            hs.put(p.charAt(i), hs.getOrDefault(p.charAt(i), 0)+1);
            hs1.put(s.charAt(i), hs1.getOrDefault(s.charAt(i), 0)+1);
        }
        if(hs.equals(hs1)) res.add(0);

        for(int i = m;i < n;i++){
            hs1.put(s.charAt(i), hs1.getOrDefault(s.charAt(i), 0)+1);
            hs1.put(s.charAt(i-m), hs1.get(s.charAt(i-m))-1);
            if(hs1.get(s.charAt(i-m)) == 0) hs1.remove(s.charAt(i-m));
            if(hs.equals(hs1)) res.add(i-m+1);
        }
        return res;
    }
}