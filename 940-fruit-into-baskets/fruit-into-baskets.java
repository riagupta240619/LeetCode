class Solution {
    public int totalFruit(int[] fruits) {
        int left = 0;
        int max = 0;
        Map<Integer, Integer> map = new HashMap<>();
        for(int right = 0;right<fruits.length;right++){
            int val = fruits[right];
            map.put(val, map.getOrDefault(val, 0) + 1);
            while(map.size()>2){
                int leftfruit = fruits[left];
                int updated = map.get(leftfruit) - 1;
                if(updated == 0) map.remove(leftfruit);
                else map.put(leftfruit, updated);
                left++;
            }
            max = Math.max(max, right-left+1);
        }
        return max;
    }
}