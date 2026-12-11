class Solution {
    public int maxProduct(int[] nums) {
        int curr_min = 1; 
        int curr_max = 1;
        int max_sum = Integer.MIN_VALUE;
        for(int val: nums){
            if(val == 0){
                curr_min = 1;
                curr_max = 1;
                max_sum = Math.max(max_sum,0);
                continue;
            }
            int temp_max = Math.max(val, Math.max(curr_max*val, curr_min*val));
            curr_min = Math.min(val, Math.min(curr_max*val, curr_min*val));
            curr_max = temp_max;
            max_sum = Math.max(max_sum, curr_max);
        }
        return max_sum;
    }
}