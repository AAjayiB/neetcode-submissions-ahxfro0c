class Solution {
    public String minWindow(String s, String t) {
        // create frequency maps 
        HashMap<Character,Integer> req = new HashMap<>();
        HashMap<Character,Integer> acq = new HashMap<>();
    
        // initialise maps
        for(char c: t.toCharArray()){
            req.put(c,req.getOrDefault(c,0)+1);
            acq.put(c,0);
        }

        int left=0;
        int right=0;
        int charsNeeded = 0;
        int uniqueChars = acq.size();

        boolean containsAll = false;
        int start = 0;
        int resLen =Integer.MAX_VALUE;

        while(right< s.length()){
            char rightChar = s.charAt(right);
            acq.computeIfPresent(rightChar, (key, val) -> val+1);
            if(acq.containsKey(rightChar) && acq.get(rightChar)==req.get(rightChar))charsNeeded++;

            while(charsNeeded==uniqueChars){
                if(resLen>right-left+1){
                    resLen=right-left+1;
                    start = left;
                }
                char leftChar = s.charAt(left);
                if(acq.containsKey(leftChar) && acq.get(leftChar)==req.get(leftChar))charsNeeded--;
                acq.computeIfPresent(leftChar, (key, val) -> val-1);
                
                left++;
            }
            right++;
        }
        String res = resLen==Integer.MAX_VALUE? "": s.substring(start,start+resLen);
        return res;
    }
}
