class Solution {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        HashMap<Character,Character> map = new HashMap<>();

        map.put('}','{');
        map.put(']','[');
        map.put(')','(');

        for(char c : s.toCharArray()){
            if(map.containsValue(c)){
                stack.push(c);
            } else if(map.containsKey(c)){
                if(stack.empty() || map.get(c)!=stack.peek()) return false;
                stack.pop();
            }
        }

        return stack.empty();
        

        
    }
}
