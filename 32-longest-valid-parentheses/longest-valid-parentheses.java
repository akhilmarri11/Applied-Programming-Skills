class Solution {
    public int longestValidParentheses(String s) {
        Stack<Integer> stack = new Stack<>();
        stack.push(-1);
        int result = Integer.MIN_VALUE;
        for(int i = 0;i<s.length();i++){
        char ch = s.charAt(i);
        if(ch == '('){
            stack.push(i);
        }else{
            stack.pop();
            if(stack.isEmpty()){
                stack.push(i);
            }else{
                result = Math.max(result, i - stack.peek());
            }
        }
        }
        if(result == Integer.MIN_VALUE) return 0;
        return result;
    }
} 