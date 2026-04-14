class Solution {
    public int[] productExceptSelf(int[] nums) {
        int [] left = new int[nums.length];
        left[0]=1;
        
        
        for(int i=1;i<nums.length;i++){
            left[i]=left[i-1]*nums[i-1];
        }
        int multi = nums[nums.length-1];
        nums[nums.length-1]=1;
        for(int i=nums.length-2;i>=0;i--){
            int temp = nums[i];
            nums[i]=multi*nums[i+1];
            multi=temp;
        }
        for(int i=0;i<nums.length;i++){
            nums[i] *=left[i];
        }
        return nums;

    }
}  
