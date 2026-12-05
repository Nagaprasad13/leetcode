class Solution {
    public String resultingString(String s) {
        Stack<Integer> st=new Stack<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            int idx=ch-'a';
            if(!st.isEmpty()&&st.peek()<idx){
                int nxt=st.peek()+1;
                int z=st.peek()+25;
                if(idx!=nxt&&z!=idx){
                    st.push(idx);
                }
                else if(!st.isEmpty()){
                    st.pop();   
                }
            }
            else if(!st.isEmpty()&&st.peek()>idx){
                int prev=st.peek()-1;
                int z=st.peek()-25;
                if(idx!=prev&&z!=idx){
                    st.push(idx);
                }
                else if(!st.isEmpty()){
                    st.pop();   
                }
            }
            
            else{
                st.push(idx);
            }
            
        }
        StringBuilder sb=new StringBuilder();
        while(!st.isEmpty()){
            sb.append((char)(st.pop()+'a'));
        }

        String ans=sb.reverse().toString();
        return ans;
    }
}