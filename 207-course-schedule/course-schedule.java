class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj = new ArrayList<>();
        int[] arr = new int[numCourses];
        int completed = 0;
        for(int i = 0;i<numCourses;i++){
            adj.add(new ArrayList<>());
        }
        for(int[] pair : prerequisites){
            int a = pair[0];
            int b = pair[1];
            adj.get(b).add(a);
            arr[a]++;
        }
        Queue<Integer> q = new LinkedList<>();
        for(int i = 0;i<arr.length;i++){
            if(arr[i] == 0){
                 q.add(i);
                completed++;
            }
        }
        while(!q.isEmpty()){
            int idx = q.remove();
            List<Integer> temp = new ArrayList<>(adj.get(idx));
            for(int i = 0;i<temp.size();i++){
                arr[temp.get(i)]--;
                if(arr[temp.get(i)] == 0){
                    q.add(temp.get(i));
                    completed++;
                }
            }
        }
        return (completed == numCourses) ? true : false;
    }
}