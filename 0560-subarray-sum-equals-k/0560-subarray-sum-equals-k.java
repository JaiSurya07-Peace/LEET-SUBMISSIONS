class Solution {
    public int subarraySum(int[] nums, int k) {
        int csum = 0, n = nums.length, count = 0;
        HashMap<Integer, Integer> hm = new HashMap<>();
        hm.put(0, 1);
        for(int i = 0;i < n;i++){
            csum += nums[i];

            count += hm.getOrDefault(csum - k, 0);
            hm.put(csum, hm.getOrDefault(csum, 0)+1);
        }
        return count;
    }
}