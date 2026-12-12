class Solution {
    public int lengthOfLongestSubstring(String s) {
        int left = 0;
        int right = 0;
        int maxlen = 0;
        // HashMap<Character, Integer> map = new HashMap<>();
        // while(right < s.length()){
        //     char ch = s.charAt(right);
        //     map.put(ch, map.getOrDefault(ch, 0)+1);
        //     while(map.getOrDefault(ch, 0) > 1){
        //         char leftChar = s.charAt(left);
        //         map.put(leftChar, map.get(leftChar)-1);
        //         left++;
        //     }
        //     maxlen = Math.max(maxlen, right-left+1);
        //     right++;
        // }
        // return maxlen;
        HashSet<Character> set = new HashSet<>();
        for( char ch: s.toCharArray()){
            while(set.contains(ch)){
                set.remove(s.charAt(left));
                left++;
                // continue;
            }
            set.add(ch);
            right++;
            maxlen = Math.max(maxlen, right - left);
        }
        return maxlen;
    }
}