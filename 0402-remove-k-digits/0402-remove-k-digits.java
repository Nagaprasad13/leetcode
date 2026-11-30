class Solution {
    public String removeKdigits(String num, int k) {
        if(num.length()==1&&k==1){
            return "0";
        }
        Stack<Integer> st=new Stack<>();
        int rem=0;
        for(int i=0;i<num.length();i++){
            int val=num.charAt(i)-'0';
            if(st.isEmpty()){
                st.push(val);
            }
            else{
                    while(!st.isEmpty()&&val<st.peek()&&rem<k){
                        rem++;
                        st.pop();
                        //st.push(val);
                    }
                    st.push(val);
                }
                
            }
        //remove the last only when digits are not removed...
        while(!st.isEmpty()&&rem<k){
            st.pop();
            rem++;
        }
        StringBuilder sb=new StringBuilder();
        while(!st.isEmpty()){
            int val=st.pop();
            sb.append(val);

        }
        String str=sb.reverse().toString();
        String ans="";
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);//this is for removing the first zeros..
            if(ans.isEmpty()&&ch=='0'){
                continue;
            }
            ans+=ch;
        }
        return ans.isEmpty()?"0":ans;
    }
}