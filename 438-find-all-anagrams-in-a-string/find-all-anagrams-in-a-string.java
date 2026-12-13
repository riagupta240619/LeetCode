class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> res = new ArrayList<>();
        if(p.length() > s.length()) return res;
        //store the indexes of the starting of anagrams
        int left = 0;
        HashMap<Character, Integer> map1 = new HashMap<>();
        HashMap<Character, Integer> map2 = new HashMap<>();
        for(char ch : p.toCharArray()){
            map1.put(ch, map1.getOrDefault(ch, 0) + 1);
        }
        for(int right = 0;right<s.length();right++){
            char ch = s.charAt(right);
            int temp = left;
            map2.put(ch, map2.getOrDefault(ch, 0) + 1);
            while((right-left + 1)>p.length()){
                char leftChar = s.charAt(left);
                int updated = map2.get(leftChar) - 1;
                if(updated == 0) map2.remove(leftChar);
                else map2.put(leftChar, updated);
                left++;
            }
            if(map1.equals(map2)){
                res.add(left);
            }
        }
        return res;
    }
}