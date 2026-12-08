class Solution {
    public boolean isAnagram(String s, String t) {
        char[] chars_s = s.toCharArray();
        char[] chars_t = t.toCharArray();
        
        Arrays.sort(chars_s);
        Arrays.sort(chars_t);
        
        if(chars_s.length != chars_t.length)
            return false;

        for(int i=0; i<chars_s.length; i++){
            if(chars_s[i] != chars_t[i])
                return false;
        }

        return true;
    }
}
