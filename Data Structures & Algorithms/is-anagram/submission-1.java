class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) return false;
        int n = s.length();
        int [] chars = new int[26];

        for(int i=0; i<n; i++){
            char cs = s.charAt(i);
            char ct = t.charAt(i);
            chars[cs-'a']++;
            chars[ct-'a']--;
        }
        
        for(int numCh : chars){
            if(numCh!=0) return false;
        }
        return true;
    }
}
