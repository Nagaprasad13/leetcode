class Solution {
    public int minLength(String s) {
        Stack<Character> st=new Stack<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(!st.isEmpty()){
                if(st.peek()=='A'&&ch=='B'){
                    st.pop();
                }
                else if(st.peek()=='C'&&ch=='D'){
                    st.pop();
                }
                else{
                    st.push(ch);
                }
                
            }
            else{
                st.push(ch);
            }
            System.out.println(st);
        }
        return st.size();
    }
}