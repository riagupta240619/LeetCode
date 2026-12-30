class Solution {
    public void rotate(int[] nums, int k) {
        if(k == 0) return;
        int len = nums.length;
        // if(k == n) return;
        // // Step 1: reverse entire array
        // k = k%n;
        // reverse(nums, 0, n - 1);

        // // Step 2: reverse first k elements
        // reverse(nums, 0, k - 1);

        // // Step 3: reverse remaining elements
        // reverse(nums, k, n - 1); 
        List<Integer> ls = new ArrayList<>();
        for(int n : nums){
            ls.add(n);
        }     
        Collections.rotate(ls,k);
        for(int i = 0;i<len;i++){
            nums[i] = ls.get(i);
        }
    }
    private void reverse(int[] nums, int left, int right) {
        while (left < right) {
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;
            left++;
            right--;
        }
    }
}