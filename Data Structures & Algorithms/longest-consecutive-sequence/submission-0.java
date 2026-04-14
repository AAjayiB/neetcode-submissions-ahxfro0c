class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for(int num: nums){
            set.add(num);
        }

        int res =0;
        for(int i=0;i<nums.length;i++){
            int num = nums[i];
            int consecutiveSeq = 0;
            if(!set.contains(num-1)){
                while(set.contains(num)){
                    num++;
                    consecutiveSeq++;
                }
            }
            res = res>consecutiveSeq? res:consecutiveSeq;
        }
        return res;
    }
}
