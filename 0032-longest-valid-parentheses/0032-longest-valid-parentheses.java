class Solution {
    public int longestValidParentheses(String s) {
        Stack<Integer> st=new Stack<>();
        st.push(-1);
        //for index starting..
        int max=0;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch=='('){
                st.push(i);
            }
            else{
                st.pop();
                if(st.isEmpty()){
                    st.push(i);//for early ) character coming, testcase )(())
                }
                else{
                    max=Math.max(i-st.peek(),max);
                }
            }
        }
        return max;
    }
}