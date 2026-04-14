class Solution {
    public boolean isHappy(int n) {
        HashSet<Integer> set = new HashSet<>();
        int sum =n;
        while(!set.contains(sum)){
            set.add(sum);
            int total = 0;
            while(sum>0){
                int remainder = sum%10;
                sum=sum/10;
                total+= Math.pow(remainder,2);
            }
            System.out.println(total);
            if(total ==1) return true;
            sum=total;
        }
        return false;

    }
}
