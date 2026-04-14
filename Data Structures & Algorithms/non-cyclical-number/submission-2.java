class Solution {
    public boolean isHappy(int n) {
        HashSet<Integer> set = new HashSet<>();
        
        while(!set.contains(n)){
            set.add(n);
            int total = 0;
            int current =n;
            while(current>0){
                int remainder = current%10;
                current/=10;
                total+= remainder*remainder;
            }
            if(total ==1) return true;
            n=total;
        }
        return false;

    }
}
