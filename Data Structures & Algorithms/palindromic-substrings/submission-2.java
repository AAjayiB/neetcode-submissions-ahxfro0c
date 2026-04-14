class Solution {
    public int countSubstrings(String s) {
        
        int res =0;

        for(int i=0;i<s.length();i++){
            int oddPal = expandOut(s,i,i);
            int evenPal = expandOut(s,i,i+1);
            res+= oddPal+evenPal;
        }
        return res;
    }

    private int expandOut(String s, int left, int right){
        int res =0;
        while(left>=0 && right <s.length() && s.charAt(left)==s.charAt(right)){
            left--;
            right++;
            res++;
        }
        return res;
    }
}
