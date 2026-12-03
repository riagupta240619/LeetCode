class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj = new ArrayList<>();
        boolean[] state = new boolean[numCourses];
        for(int i = 0;i<numCourses;i++){
            adj.add(new ArrayList<>());
        }
        for(int[] pair : prerequisites){
            int a = pair[0];
            int b = pair[1];
            adj.get(b).add(a);
        }
        for(int i = 0;i<numCourses;i++){
            if(hasCycle(i, adj, state)) return false;
        }
        return true;
    }
    public boolean hasCycle(int idx, List<List<Integer>> arr, boolean[] state){
        // 1. Check if node is already visiting
        if(state[idx]) return true;
        // 2. Check if node is already finished
        if(arr.get(idx).isEmpty()) return false;
        // 3. Mark current node as visiting
        state[idx] = true;
        // 4. Recursively check all neighbours
        for(int i : arr.get(idx)){
            if(hasCycle(i, arr, state)) return true;
        }
        // 5. Mark current node as finished
        state[idx] = false;
        arr.get(idx).clear();
        // 6. Return false if no cycle exists
        return false;
    }
}