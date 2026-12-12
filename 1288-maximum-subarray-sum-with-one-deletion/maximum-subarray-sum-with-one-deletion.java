class Solution {
    public int maximumSum(int[] arr) {
        int noDeletion = arr[0];
        int oneDeletion = arr[0];
        int res = arr[0];
        for(int i = 1;i<arr.length;i++){
             int val = arr[i];

            // At most one deletion
            oneDeletion = Math.max(val,
                          Math.max(noDeletion,
                                   oneDeletion + val));

            // Normal Kadane's Algorithm
            noDeletion = Math.max(val, noDeletion + val);

            // Global maximum
            res = Math.max(res,
                           Math.max(noDeletion, oneDeletion));
        }
        return res;
    }
}