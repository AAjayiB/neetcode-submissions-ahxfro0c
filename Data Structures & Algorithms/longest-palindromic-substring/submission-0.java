class Solution {
    public String longestPalindrome(String s) {
        int n = s.length();
        String res ="";
        int resLen = 0;
        int start =0;
        int end =0;

        for(int i=0;i<n;i++){

            int oddPal = expandFromCenter(s,i,i);
            int evenPal = expandFromCenter(s,i,i+1);
            int maxLen = Math.max(oddPal,evenPal);

            if(maxLen > end-start){
                start = i - (maxLen-1 )/2;
                end = i+ maxLen/2;
            }

        }
        return s.substring(start,end+1);
        
    }

    private int expandFromCenter(String s, int left, int right){
        int res =0;
        int n = s.length();
        while(left>=0 && right <n){
            if(s.charAt(left)!=s.charAt(right)) break;
            res= right-left;
            left--;
            right++;
        }
        return res+1;

    }
}
