/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        // if(n == 1 && isBadVersion(1)){
        //     return 1;
        // }
        // int[] arr = new int[n];
        // int idx = 0;
        // for(int i= 1;i<=n;i++){
        //     arr[idx++] = i;
        // }
        // boolean[] visited = new boolean[n];
        // int left = 0;
        // int right = n-1;
        // while(left<right){
        //     int mid = left + (right - left)/2;
        //     if(!isBadVersion(arr[mid])){
        //         left = mid + 1;
        //         visited[mid] = true;
        //     }
        //         // if(visited[mid - 1]) return arr[mid];
        //         else {
        //             if(mid > 0 && visited[mid -1] && !isBadVersion(arr[mid - 1])){
        //                 return arr[mid];
        //             }
        //             right = mid;
        //             visited[mid] = true;
        //         }
            
        // }
        // return arr[left];

        int left = 1;
        int right = n;
        while(left<right){
            int mid = left + (right - left)/2;
            if(isBadVersion(mid)) right = mid;
            else left = mid + 1;
        }
        return left;
    }
}