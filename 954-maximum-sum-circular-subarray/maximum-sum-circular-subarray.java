class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int curr_max = 0;
        int curr_min = 0;
        int max_sum = Integer.MIN_VALUE;
        int min_sum = Integer.MAX_VALUE;
        int total = 0;
        for(int i : nums){
            curr_max = Math.max(i, curr_max + i);
            max_sum = Math.max(max_sum, curr_max);
            curr_min = Math.min(i, curr_min + i);
            min_sum = Math.min(min_sum, curr_min);
            total+= i;
        }
        if(max_sum<0) return max_sum;
        return Math.max(max_sum, total - min_sum);
    }
}