class Solution {
    public boolean checkValidString(String s) {
        Stack<Integer> open=new Stack<>();
        Stack<Integer> wildcard=new Stack<>();
        //Stack<Integer> closed=new Stack<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch=='('){
                open.push(i);
            }
            else if(ch=='*'){
                wildcard.push(i);
            }
            else {
                if(!open.isEmpty()){
                    open.pop();
                }
                else if(!wildcard.isEmpty()){
                    wildcard.pop();
                }
                else{
                    return false;
                }
            }
        }
        while(!open.isEmpty()&&!wildcard.isEmpty()){
            if(wildcard.peek()>open.peek()){
                wildcard.pop();
                open.pop();
            }
            else{
                return false;
            }
        }
        return open.isEmpty();
    }
}