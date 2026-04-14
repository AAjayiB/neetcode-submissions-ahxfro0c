class Solution {
    public int characterReplacement(String s, int k) {
        int res =0;
        HashSet<Character> charSet = new HashSet<>();

        for(char c: s.toCharArray()){
            charSet.add(c);
        }

        for(char c: charSet){
            int left = 0;
            int right = 0;
            int changes = 0;
            while(right<s.length()){
                if(s.charAt(right)!=c) changes++;

                while(changes>k){
                    if(c!=s.charAt(left)) changes--;
                    left++;
                }
                res = Math.max(res, right-left+1);
                right++;
            }
        }
        return res;
        
    }
}
