class Solution {
    public int findMaxLength(int[] nums) {
        // prefix + hashmap;
        HashMap<Integer, Integer> map = new HashMap<>(); // stores the frequency
        int res = 0;
        int sum = 0;
        map.put(0,-1);
        for(int i = 0;i<nums.length;i++){
            if(nums[i] == 0) sum += -1;
            else sum += nums[i];
            if(map.containsKey(sum - 0)) res = Math.max(res, i-map.get(sum -0));
            map.putIfAbsent(sum, i);
        }
        return res;
    }
}