class Solution {
    private final int TEMP = 0;
    private final int INDEX = 1;
    // stack values in form {TEMP,INDEX}
    public int[] dailyTemperatures(int[] temperatures) {
        int[] result = new int[temperatures.length];
        Stack<int[]> stack = new Stack<>();
        for(int i=0;i<temperatures.length;i++){
            // if(stack.empty()|| stack.peek()[TEMP]>= temperatures[i]){
                // stack.push(new int[] {temperatures[i],i});
            // }
            while(!stack.empty()&&stack.peek()[TEMP]<temperatures[i]){
                var popped = stack.pop();
                int resIndex = popped[INDEX];
                result[resIndex] = i-resIndex; 
            }
            stack.push(new int[] {temperatures[i],i});
        }
        return result;
    }
}
