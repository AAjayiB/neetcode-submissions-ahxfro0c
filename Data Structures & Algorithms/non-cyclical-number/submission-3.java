class Solution {
    public boolean isHappy(int n) {
        int slow = n;
        int fast = getNext(n);

        
        while(fast!=1 && slow!=fast){
            slow=getNext(slow);
            fast=getNext(getNext(fast));
        }
        

        return fast==1;

    }

    private int getNext(int num){
        int total =0;
        while(num>0){
                int remainder = num%10;
                num/=10;
                total+= remainder*remainder;
            }
        return total;
    }


}
