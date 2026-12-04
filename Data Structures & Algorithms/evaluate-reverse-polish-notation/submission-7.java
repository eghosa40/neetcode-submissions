class Solution {
    public int evalRPN(String[] tokens) {
        Deque<Integer> stack = new ArrayDeque<>();

        for(int i = 0; i < tokens.length; i++){
            if(tokens[i].equals("+")){
                int second = stack.pop();
                int first = stack.pop();
                int product = first + second;
                stack.push(product);
            }else if(tokens[i].equals("-")){
                int second = stack.pop();
                int first = stack.pop();
                int product = first - second;
                stack.push(product);
            }else if(tokens[i].equals("/")){
                int second = stack.pop();
                int first = stack.pop();
                int product = first / second;
                stack.push(product);
            }else if(tokens[i].equals("*")){
                int second = stack.pop();
                int first = stack.pop();
                int product = first * second;
                stack.push(product);
            }else{
                stack.push(Integer.parseInt(tokens[i]));
            }
        }
        return stack.pop();
    }
}
