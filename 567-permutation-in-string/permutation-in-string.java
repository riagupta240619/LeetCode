class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if(s1.length() > s2.length()) return false;
        int left = 0;
        Map<Character, Integer> map1= new HashMap<>();
        Map<Character, Integer> map2= new HashMap<>();
        for(char ch : s1.toCharArray()){
            map1.put(ch, map1.getOrDefault(ch, 0) + 1);
        }
        for(int right =0;right<s2.length();right++){
            char ch = s2.charAt(right);
            map2.put(ch, map2.getOrDefault(ch, 0) + 1);
            while((right-left+1) > s1.length()){
                char leftChar = s2.charAt(left);
                int updated = map2.get(leftChar)-1;
                if(updated == 0) map2.remove(leftChar);
                else map2.put(leftChar,updated);
                left++;
            }
            if(map1.equals(map2)) return true;
        }
        return false;
    }
}