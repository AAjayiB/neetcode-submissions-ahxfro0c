class Solution {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        HashSet<Character> set = new HashSet<>(List.of('{','(','['));

        for(char c: s.toCharArray()){
            if(set.contains(c)) stack.push(c);
            else if(!stack.empty() && (stack.peek()==c-1 || stack.peek()==c-2)) stack.pop();
            else return false;
        }
        return stack.empty();

        
    }
}
