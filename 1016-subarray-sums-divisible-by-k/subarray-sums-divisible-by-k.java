class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int res = 0;
        int sum = 0;
        map.put(0,1);
        for(int num : nums){
            sum += num;
            int rem = ((sum%k)+k)%k;
            if(map.containsKey(rem)){
                res+= map.get(rem);
            }
            map.put(rem, map.getOrDefault(rem, 0)+1);
        }
        return res;
    }
}