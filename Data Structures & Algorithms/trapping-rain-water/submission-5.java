class Solution {
    public int trap(int[] height) {
        int left = 0;
        int right = height.length-1;

        int leftMax=0;
        int rightMax=0;
        int totalWater=0;
        
        

        while(left<=right){
            
            if(leftMax<rightMax){
                totalWater += Math.max(0,leftMax - height[left]);
                leftMax = Math.max(leftMax, height[left]);
                left++;
                
            }
            else {
                totalWater += Math.max(0,rightMax - height[right]);
                rightMax = Math.max(rightMax, height[right]);
                right--;
                
            }
            
        }
        return totalWater;
        
    }
}
