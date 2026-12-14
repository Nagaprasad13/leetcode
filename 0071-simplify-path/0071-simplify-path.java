class Solution {
    public String simplifyPath(String path) {
        String[] str=path.split("/");
        for(int i=0;i<str.length;i++){
            System.out.println(str[i]);
        }
        Stack<String> st=new Stack<>();
        for(int i=1;i<str.length;i++){
            String ch=str[i];
            if(ch.isEmpty()){
                continue;
            }
            else if(ch.equals("..")){
                if(!st.isEmpty()){
                    st.pop();
                }
            }
            else if(ch.equals(".")){
                continue;
            }
            else {
                st.push(ch);
            }
        }
        System.out.println(st);
        StringBuilder ans=new StringBuilder();
        while(!st.isEmpty()){
            String ch=st.pop();
            if(ch.equals(" ")){
                continue;
            }
            else{
                ans.append(ch);
                ans.append(" ");
            }
        }
        String v=ans.toString();
        String[] spl=v.split(" ");
        StringBuilder a=new StringBuilder();
        for(int i=spl.length-1;i>=0;i--){
            a.append("/");
            a.append(spl[i]);
        }
        return a.toString();
    }
}