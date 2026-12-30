class Solution {
    public boolean isValid(String s) {
        Stack<Character> stk = new Stack<>();
        for(int i =0; i<s.length(); i++){
            char ele = s.charAt(i);
            if(ele=='(' || ele=='[' || ele=='{'){
                stk.push(ele);
            }else{
                if (stk.isEmpty()) {
                    return false;
                }
                char lastele = stk.pop();
                if((lastele == '(' && ele != ')')
                || (lastele == '{' && ele != '}')
                || (lastele == '[' && ele != ']')
                ){
                    return false;
                }
            }
        }
        return stk.isEmpty();
    }
}
