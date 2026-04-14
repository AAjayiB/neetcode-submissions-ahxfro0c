class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> chars = new HashSet<>();
        int res = 0;
        int left =0;
        int right =0;

        while(right<s.length()){
            while(chars.contains(s.charAt(right))){
                
                    chars.remove(s.charAt(left++));
                
            }
            chars.add(s.charAt(right));
            right++;
            res = Math.max(res,right-left);

            
        }
        return res;
        
    }
}
