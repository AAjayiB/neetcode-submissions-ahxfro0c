class Solution {
    public int countSubstrings(String s) {
        HashMap<String,Integer> freq = new HashMap<>();

        for(int left=0;left<s.length();left++){
            for(int right=left+1;right<=s.length();right++){
                String sub= s.substring(left,right);
                if(checkSubstring(sub)){
                    freq.compute(sub, (key, val) -> val == null ? 1 : val + 1);
                }
            }
        }


        int res =0;
        for(var entry: freq.entrySet()){
            res+=entry.getValue();
        }
        return res;

    }

    boolean checkSubstring(String sub){
        int l=0;
        int r=sub.length()-1;
        while(l<r){
            if(sub.charAt(l)!=sub.charAt(r)) break;
            l++; r--;
        }
        return r<=l;
    }
}
