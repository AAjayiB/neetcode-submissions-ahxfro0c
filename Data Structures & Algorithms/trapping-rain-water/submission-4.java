class Solution {
    public int trap(int[] height) {
        int left = 0;
        int right = height.length-1;

        int leftMax=0;
        int rightMax=0;
        int maxArea=0;
        
        

        while(left<=right){
            
            if(leftMax<=rightMax){
                int area = Math.min(leftMax,rightMax) - height[left];
                maxArea += area >0? area:0 ;
                leftMax = Math.max(leftMax, height[left]);
                left++;
                
            }
            else {
                int area = Math.min(leftMax,rightMax) - height[right];
                maxArea += area >0? area:0 ;
                rightMax = Math.max(rightMax, height[right]);
                right--;
                
            }


            
        }
        return maxArea;
        
    }
}
