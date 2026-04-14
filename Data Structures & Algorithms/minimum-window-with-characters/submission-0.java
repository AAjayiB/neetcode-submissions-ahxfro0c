class Solution {
    public String minWindow(String s, String t) {
        int ts=t.length();
        int ss=s.length();

        HashMap<Character,Integer> tFreq = new HashMap<>();

        for(char c: t.toCharArray()){
            tFreq.put(c,tFreq.getOrDefault(c,0)+1);
        }

        int left =0;
        int right =0;
        int start=0;
        int resLen=Integer.MAX_VALUE;
        while(right<ss){

            tFreq.computeIfPresent(s.charAt(right), (key, val) -> val-1);

            while(ts<= right - left +1){
                boolean containsAll=true;
                for(int val: tFreq.values()){
                    if(val>0) {
                        containsAll=false;
                        break;
                        }
                }

                if(!containsAll) break;
                if(containsAll && resLen>right-left+1){
                    start = left;
                    resLen=right-left+1;
                }
            

                tFreq.computeIfPresent(s.charAt(left), (key, val) -> val+1);
                left++;

            }
            right++;
            
        }

        return resLen==Integer.MAX_VALUE? "":s.substring(start,start+resLen);
        
    }
}
