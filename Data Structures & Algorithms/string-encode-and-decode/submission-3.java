class Solution {

    public String encode(List<String> strs) {
        StringBuilder encoded = new StringBuilder();
        for(String str: strs){
            
            encoded.append(str);
            encoded.append('#');
            encoded.append(str.length());
            encoded.append('#');
            
        }
        return encoded.toString();
    }

    public List<String> decode(String str) {
        List<String> res = new ArrayList<>();
        StringBuilder word = new StringBuilder();
        for(int i=0;i<str.length();i++){
            if(str.charAt(i) =='#' && Character.isDigit(str.charAt(i+1))){
                int right=i+1;
                while( right < str.length() && Character.isDigit(str.charAt(right))){
                    right++;
                }
                if(right-i > 1){
                    int size = Integer.parseInt(str.substring(i+1,right));
                    if(size==word.length()){
                        res.add(word.toString());
                        word = new StringBuilder();
                        i=right;
                    }
                }
            }
            else{
                word.append(str.charAt(i));
            }
        }
        return res;
    }
}
