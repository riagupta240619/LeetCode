class Solution {
    public int longestOnes(int[] nums, int k) {
        int left = 0;
        int max = 0;
        Map<Integer, Integer> map = new HashMap<>();

        for(int right = 0; right < nums.length; right++){
            int val = nums[right];
            map.put(val, map.getOrDefault(val, 0) + 1);

            while(map.getOrDefault(0, 0) > k){
                int leftval = nums[left];
                int updated = map.get(leftval) - 1;

                if(updated == 0) map.remove(leftval);
                else map.put(leftval, updated);

                left++;
            }

            max = Math.max(max, right - left + 1);
        }
        return max;
    }
}