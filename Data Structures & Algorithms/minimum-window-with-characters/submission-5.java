class Solution {
    public String minWindow(String s, String t) {
        // create frequency maps 
        HashMap<Character,Integer> req = new HashMap<>();
        HashMap<Character,Integer> acq = new HashMap<>();
    
        // initialise maps
        for(char c: t.toCharArray()){
            req.put(c,req.getOrDefault(c,0)+1);
        }

        int left=0;
        int right=0;
        int charsMatched = 0;
        int uniqueChars = req.size();

        int start = 0;
        int resLen =Integer.MAX_VALUE;

        while(right< s.length()){
            char rightChar = s.charAt(right);
            if(req.containsKey(rightChar))
                acq.put(rightChar, acq.getOrDefault(rightChar, 0) + 1);
            if(equalFrequencies(rightChar, acq, req))charsMatched++;

            while(charsMatched==uniqueChars){
                if(resLen>right-left+1){
                    resLen=right-left+1;
                    start = left;
                }
                char leftChar = s.charAt(left);
                if(equalFrequencies(leftChar, acq, req))charsMatched--;
                acq.computeIfPresent(leftChar,(key,val) -> val-1);
                
                left++;
            }
            right++;
        }
        return resLen==Integer.MAX_VALUE? "": s.substring(start,start+resLen);
        
    }

    private boolean equalFrequencies(char ch, HashMap<Character, Integer> acq, HashMap<Character, Integer> req){
        return req.containsKey(ch) && acq.getOrDefault(ch,0)==req.get(ch);
    }
}
