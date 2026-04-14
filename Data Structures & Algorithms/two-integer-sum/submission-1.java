class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();
        
        int n =0;
        while(n < nums.length){
            if(map.containsKey(target-nums[n])) break;
            map.put(nums[n],n);
            n++;
        }

        int [] res = new int[] {map.get(target-nums[n]),n};

        return res;
    }
}
