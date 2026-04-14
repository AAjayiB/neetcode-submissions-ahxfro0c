class Solution {
    public int countSubstrings(String s) {
        HashMap<String,Integer> freq = new HashMap<>();

        for(int left=0;left<s.length();left++){
            for(int right=s.length();right>left;right--){
                String sub =  s.substring(left,right);
                if(freq.containsKey(sub)){
                    System.out.println(sub + " exists");
                    freq.compute(sub, (key,val) -> ++val);
                    System.out.println(freq.get(sub));
                }
                else if(checkSubstring(sub)) {
                    // System.out.println(sub);
                    freq.put(sub,1);}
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
